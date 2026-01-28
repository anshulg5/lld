# Tips

## Packaging

In most professional environments and LLD interviews, plural is the standard for package names (e.g., models, strategies). It signifies a container for multiple related classes.
Here is a universal packaging template you can apply to almost any LLD problem (Tic-Tac-Toe, Parking Lot, Splitwise, etc.) to demonstrate a professional, modular approach.

1. com.system.models (The Entities)
   Role: The "What." Classes that hold state and represent core domain objects.
   Examples: Board, Cell, Player, User, Vehicle, Ticket.
   Tip: These should be "POJOs" (Plain Old Java Objects) with minimal logic.
2. com.system.services (The Managers/Logic)
   Role: The "How." Orchestrates the workflow. This is where your GameManager, BookingService, or TransactionManager lives.
   Logic: Contains the core business rules and calls DAOs or Strategies.
3. com.system.strategies (The Algorithms)
   Role: Encapsulates "interchangeable" logic.
   Examples: WinningStrategy, PricingStrategy, SeatAssignmentStrategy.
   Tip: Always use an Interface here to follow the Strategy Pattern.
4. com.system.repositories (The DAOs/Data Access)
   Role: Persistence layer.
   Examples: UserRepository, GameRepository.
   Tip: Even if you use an In-Memory HashMap for an interview, wrap it in a Repository class to show you understand Data Decoupling.
5. com.system.controllers (The Entry Point)
   Role: Handles external input. It validates the request and passes it to the Service layer.
   Examples: GameController, UserController.
6. com.system.enums or com.system.constants
   Role: Fixed values.
   Examples: GameState, VehicleType, CellType.
7. com.system.exceptions
   Role: Custom error handling.
   Examples: InvalidMoveException, InsufficientFundsException.
8. com.system.factories (Optional)
   Role: Creation logic.
   Examples: PlayerFactory, VehicleFactory. Use this if object creation is complex or involves multiple subtypes.
9. com.system.dtos (Data Transfer Objects)
   Role: Simple objects used to pass data between layers (e.g., from Controller to Service) without exposing your internal Models.
10. com.system.views (Optional)
    Role: It acts as a Boundary Object. It is responsible for taking the current state of your entities (like a Grid) and rendering it for the user.
    Tip: Pattern: Use the Strategy Pattern or Adapter Pattern if you have multiple ways to display (e.g., ConsoleDisplay, GuiDisplay, FileDisplay)
