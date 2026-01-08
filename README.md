# Recipe Book 📖

A simple CLI-based application that allows users to view, add, and manage recipes in a personal Recipe Book.

## Features

- **View All Recipes** - Browse through your entire recipe collection
- **Search by Name** - Find recipes by their name
- **Search by Ingredient** - Discover recipes containing specific ingredients
- **Add New Recipes** - Create and save your own recipes

## Recipe Types

The application supports three types of recipes:

| Type | Description |
|------|-------------|
| 🥬 Vegetarian | Plant-based recipes |
| 🍖 Non-Vegetarian | Recipes containing meat |
| 🍰 Baking | Recipes that require oven baking (includes oven temperature and bake time) |

## Project Structure

```
src/main/kotlin/com/example/finalproject/
├── Main.kt                    # Application entry point
├── model/
│   ├── Recipe.kt              # Abstract base class for all recipes
│   ├── VegetarianRecipe.kt    # Vegetarian recipe implementation
│   ├── NonVegetarianRecipe.kt # Non-vegetarian recipe implementation
│   ├── BakingRecipe.kt        # Baking recipe with oven settings
│   └── CookingMethod.kt       # Interface for cooking time
├── service/
│   └── RecipeSearch.kt        # Recipe storage and search functionality
├── ui/
│   └── Menu.kt                # CLI menu interface
└── util/
    ├── Constants.kt           # Application constants
    └── SampleData.kt          # Sample recipe data
```

## Getting Started

### Prerequisites

- Kotlin 1.5+
- JDK 11 or higher

### Running the Application

1. Clone the repository:
   ```bash
   git clone https://github.com/Husewnberg87/recipe-book.git
   cd recipe-book
   ```

2. Build and run:
   ```bash
   ./gradlew run
   ```

## Usage

When you run the application, you'll see a menu with the following options:

```
=== Cooking App Menu ===
1. View all recipes
2. Search by name
3. Search by ingredient
4. Add new recipe
5. Exit
Select an option:
```

### Sample Recipes Included

The application comes pre-loaded with sample recipes:
- Vegetable Soup (Vegetarian)
- Lentil Soup (Vegetarian)
- Chicken Fry (Non-Vegetarian)
- Chocolate Cake (Baking)
- Vanilla Cake (Baking)

## License

This project is open source and available under the [MIT License](LICENSE).