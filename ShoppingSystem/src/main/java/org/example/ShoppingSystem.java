package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.time.Instant;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertThrows;

@AllArgsConstructor
@Getter
class CartItem {
    String id;
    String productId;
    int quantity;
    long priceInCents;
}

@Getter
class Cart {
    String id;
    String userId;
    Map<String, CartItem> cartItems;

    public Cart(String id, String userId) {
        this.id = id;
        this.userId = userId;
        this.cartItems = new HashMap<>();
    }

    public void updateItem(CartItem cartItem) {
        cartItems.put(cartItem.getId(), cartItem);
    }

    public CartItem removeItem(String cartItemId) {
        return cartItems.remove(cartItemId);
    }

    public boolean isEmpty() {
        return cartItems.isEmpty();
    }

    public List<CartItem> getAllCartItems() {
        return cartItems.values().stream().toList();
    }
}

enum OrderStatus {
    CREATED,
    PAYMENT_DONE,
    PAYMENT_FAILED,
    CANCELLED
}

@AllArgsConstructor
@Getter
class Order {
    String id;
    String userId;
    long totalPriceInCents;
    Map<String, OrderItem> orderItems;
    @Setter
    OrderStatus status;
    Instant createdAt;

    // TODO: field for last updated?
}


@AllArgsConstructor
@Getter
class OrderItem {
    String orderId;
    String productId;
    long priceInCentsAtPurchase;
    int quantity;

    public static OrderItem createFromCartItem(String orderId, CartItem cartItem) {
        return new OrderItem(orderId, cartItem.getProductId(), cartItem.getPriceInCents(), cartItem.getQuantity());
    }
}

@AllArgsConstructor
@Getter
class Product {
    String id;
    @Setter
    long priceInCents;
    @Setter
    long availableQuantities;
    String title;
    String description;

    public void decrementQuantity(int quantity) {
        availableQuantities -= quantity;
    }

    public void incrementQuantity(int quantity) {
        availableQuantities += quantity;
    }
}

/**
 * TODO:
 * We are reserving products the moment they are added to cart.
 * This approach is suitable for popular or on-sale products, but creates contention
 * for all the products.
 * A user may add an item to their cart and not act, which can prevent
 * genuine buyers from buying the product, if there are not enough unreserved items of that product.
 *
 * For second version, we should consider reserving items the moment user creates an order.
 * For further verions, we can opt for a hybrid approach.
 */
@AllArgsConstructor
class CartService {
    @NonNull
    private final Map<String, Cart> repo;
    @NonNull
    private final InventoryService inventoryService;

    public void updateItem(String userId, CartItem cartItem) {
        inventoryService.reserveProductItems(cartItem.getProductId(), cartItem.getQuantity());
        Cart cart = repo.computeIfAbsent(userId, key -> new Cart(UUID.randomUUID().toString(), key));
        cart.updateItem(cartItem);
    }

    public void removeItem(String userId, String cartItemId) {
        Cart cart = repo.get(userId);
        if (cart == null)
            return;
        CartItem cartItem = cart.removeItem(cartItemId);
        if (cart.isEmpty())
            repo.remove(cartItemId);
        unreserveProducts(cartItem);
    }

    public Cart getUserCart(String userId) {
        return repo.get(userId);
    }

    public void clear(String userId) {
        Cart cart = repo.remove(userId);
        List<CartItem> cartItems = cart.getAllCartItems();
        for (CartItem cartItem: cartItems) {
            cart.removeItem(cartItem.getId());
            unreserveProducts(cartItem);
        }
    }

    private void unreserveProducts(CartItem cartItem) {
        if (cartItem != null)
            inventoryService.unreserveProductItems(cartItem.getProductId(), cartItem.getQuantity());
    }
}

/**
 * TODO:
 * We should check Inventory for the updated price before creating order.
 * Flow on change of price? cancel order generation,
 * or pause and notify user first (but how to resume?)
 */
@AllArgsConstructor
class OrderService {
    @NonNull
    private final Map<String, Order> repo;

    public void createOrder(Cart cart) {
        String orderId = UUID.randomUUID().toString();
        List<CartItem> cartItems = cart.getAllCartItems(); // what if cartItem is updated concurrently
        Map<String, OrderItem> orderItems = cartItems.stream()
                .map(cartItem -> OrderItem.createFromCartItem(orderId, cartItem))
                .collect(Collectors.toMap(OrderItem::getProductId, Function.identity()));
        long totalPriceInCents = 0;
        Order order = new Order(orderId, cart.userId, totalPriceInCents, orderItems, OrderStatus.CREATED, Instant.now());
        repo.put(orderId,order);
    }
}

@AllArgsConstructor
class InventoryService {
    @NonNull
    private final Map<String, Product> repo;

    public void updateProduct(@NonNull Product product) {
        repo.put(product.getId(), product);
    }

    public void removeProduct(@NonNull String productId) {
        repo.remove(productId);
    }

    public void reserveProductItems(String productId, int quantity) {
        Product product = repo.get(productId);
        if (product == null)
            throw new StockNotAvailableException("No product with productId: " + productId);
        if (product.getAvailableQuantities() < quantity) {
            throw new StockNotAvailableException("Not enough items for product with productId: " + productId +
                    " available: " + product.getAvailableQuantities());
        }
        product.decrementQuantity(quantity);
    }

    public void unreserveProductItems(String productId, int quantity) {
        Product product = repo.get(productId);
//        if (product == null)
//            throw new StockNotAvailableException("No product with productId: " + productId);
        if (product != null)
            product.incrementQuantity(quantity);
    }
}

@AllArgsConstructor
class SearchService {
    @NonNull
    private final Map<String, Product> repo;

    //TODO: incomplete functionality
    List<Product> getProducts(String userId, String query) {
        throw new UnsupportedOperationException("Method not implemented yet.");
    }
}


@AllArgsConstructor
public class ShoppingSystem {
    @NonNull
    private final CartService cartService;
    @NonNull
    private final OrderService orderService;
    @NonNull
    private final SearchService searchService;


    public void updateCartItem(String userId, @NonNull CartItem cartItem) {
        cartService.updateItem(userId, cartItem);
    }

    public void removeCartItem(String userId, String cartItemId) {
        cartService.removeItem(userId, cartItemId);
    }

    public void createOrder(String userId) {
        Cart cart = cartService.getUserCart(userId);
        if (cart == null || cart.isEmpty())
            throw new EmptyCartException();
        orderService.createOrder(cart);
        //resetCart (but needs to be atomic, if other items added afterward, they should not be removed)
    }

    public List<Product> getProducts(String userId, String query) {
        return searchService.getProducts(userId, query);
    }

    public void resetCart(String userId) {
        cartService.clear(userId);
    }
}

class EmptyCartException extends RuntimeException {

}

class StockNotAvailableException extends RuntimeException {
    public StockNotAvailableException(String msg) {
        super(msg);
    }
}

class ShoppingSystemTest {
    static ShoppingSystem shoppingSystem;

    static CartService cartService;
    static OrderService orderService;
    static InventoryService inventoryService;
    static SearchService searchService;

    static Map<String, Cart> cartRepo;
    static Map<String, Order> orderRepo;
    static Map<String, Product> productRepo;

    @BeforeAll
    static void setup () {
        cartRepo = new HashMap<>();
        orderRepo = new HashMap<>();
        productRepo = new HashMap<>();

        inventoryService = new InventoryService(productRepo);
        cartService = new CartService(cartRepo, inventoryService);
        orderService = new OrderService(orderRepo);
        searchService = new SearchService(productRepo);

        shoppingSystem = new ShoppingSystem(cartService, orderService, searchService);
    }

    @BeforeEach
    public void setupInventory() {
        Product product1 = new Product("1", 10000, 2, "watch", "");
        Product product2 = new Product("2", 20000, 2, "charger", "");
        Product product3 = new Product("3", 500, 22, "battery", "");

        inventoryService.updateProduct(product1);
        inventoryService.updateProduct(product2);
        inventoryService.updateProduct(product3);
    }

    @AfterEach
    public void clearRepo() {
        cartRepo.clear();
        orderRepo.clear();
        productRepo.clear();
    }

    @Test
    public void testSuccessfulOrderCreation() {
        String user1 = "user-1";
        shoppingSystem.updateCartItem(user1, new CartItem(UUID.randomUUID().toString(), "1", 2, 10000 ));
        shoppingSystem.createOrder(user1);
    }

    @Test
    public void testThrowWhenNotEnoughStock() {
        String user1 = "user-1";
        Executable addCartItem = () ->
                shoppingSystem.updateCartItem(user1, new CartItem(UUID.randomUUID().toString(), "1", 10, 10000 ));
        assertThrows(StockNotAvailableException.class, addCartItem);
    }




}
