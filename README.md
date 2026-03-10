# Queens Farming

**Queens Farming** is a text-based, turn-based multiplayer economic simulation game. Developed as part of a university project at the Karlsruhe Institute of Technology (KIT) in March 2023, this Java application focuses on strict object-oriented modeling, robust command-line parsing, and state management without the use of external game engines or extensive libraries.

## Overview

In Queens Farming, players take on the role of Queen Josephine's children, tasked with learning how to manage an agricultural economy. Each player starts with a given amount of gold and a small plot of land consisting of a barn, a field, and two gardens. The objective is to be the first to accumulate a predefined target amount of gold.

Players achieve this by:
* **Farming:** Planting and harvesting vegetables (Carrots, Salads, Tomatoes, Mushrooms). Each vegetable type has a specific growth duration.
* **Storage Management:** Harvested items are stored in a barn, where they spoil after exactly 6 turns.
* **Trading:** Selling vegetables on a dynamic market where prices fluctuate based on supply and demand.
* **Expansion:** Purchasing new procedural land tiles (Forests, Large Fields, etc.) whose prices are calculated using the Manhattan distance from the player's central barn.

## Technical Stack & Constraints
* **Language:** Java SE 22
* **Libraries:** Strictly limited to the Java Standard Library (e.g., `java.util`, `java.io`, `java.util.regex`).
* **Quality Assurance:** Developed under strict Checkstyle requirements enforcing clean code principles, meaningful naming conventions, and a hard 120-character line limit.
* **Structured Control Flow:** Program termination had to be handled gracefully without the use of `System.exit()`. The program is designed with exactly one entry point and one natural exit point.

## Software Architecture & Design Patterns

The project was designed with maintainability and extensibility in mind, utilizing several established object-oriented design principles:

* **Command Pattern:** The user interface interacts with the game logic exclusively through the `Command` interface. Every user action (`Buy`, `Harvest`, `Plant`, `Sell`, `Show`, `End`, `Quit`) is encapsulated in its own class. This isolates the logic for parsing, validating (via Regex), and executing commands, making the system highly extensible.
* **Model-View-Controller (MVC) Separation:**
    * **Model:** Classes like `QueensFarming`, `Player`, `Market`, and `GameBoard` (implementing the `Board` interface) handle pure domain logic, free from any I/O operations.
    * **Controller/View:** The `Session` class acts as the central orchestrator, managing the initialization state machine and the main game loop, while the `Evaluate` class handles the generation of dynamic UI feedback strings (e.g., turn announcements, crop spoilage).
* **Rich Enums:** The `Crop` enum is heavily utilized not just for type safety, but as a rich data structure containing growth periods, pricing arrays, pluralized string representations, and even dynamically generating its own validation Regex (`getValidCropRegex()`).
* **Robust Input Validation:** Every user input is strictly sanitized and validated using Regular Expressions directly within the specific `Command` classes before any domain logic is touched, ensuring the game state remains valid.

## Execution

The game is strictly text-based and is executed via the command line. It does not accept any command-line arguments.

Upon startup, the game initializes by interactively prompting for:
1.  Number of players
2.  Player names (must match `[A-Za-z]+`)
3.  Starting gold amount
4.  Winning gold condition
5.  A numerical seed for randomized tile shuffling

## Gameplay & Commands

Players take turns sequentially. Each turn, a player can perform up to two actions. The turn ends automatically after the second action or can be ended manually. Invalid commands yield standardized error messages starting with `Error:`.

### State Inspection Commands
* `show board`: Renders a 2D ASCII representation of the current player's farm, displaying tile types, active growth countdowns, capacity, and current crops.
* `show barn`: Lists the current inventory of the player's barn, sorted by quantity, alongside the remaining spoil countdown and total gold.
* `show market`: Displays the current trading prices for all vegetables.

### Action Commands (Consume actions)
* `plant [x] [y] [vegetable]`: Plants a specified vegetable (e.g., `carrot`, `tomato`) on a valid, empty tile at the given coordinates, initiating its growth countdown.
* `harvest [x] [y] [amount]`: Harvests the specified amount of grown vegetables from a tile and moves them to the barn.
* `sell all` | `sell [veg1] [veg2] ...`: Sells inventory to the market, adding gold to the player's balance. The market prices adjust at the end of the turn based on the sold quantities.
* `buy vegetable [vegetable]`: Purchases a single unit of a vegetable for direct storage in the barn.
* `buy land [x] [y]`: Purchases a new, randomly drawn tile and places it at the specified coordinates, expanding the farm.

### Game Control
* `end turn`: Manually finishes the current player's turn.
* `quit`: Immediately terminates the application from any state.
