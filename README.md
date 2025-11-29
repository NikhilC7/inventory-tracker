# My Personal Project

For my personal project I am going to create an **Inventory Tracker**

## What Will It Do?
This application will **simulate a businesses inventory and supplies**. It will keep track track of these variables:
- Item name (ex. Laptop)
- Categories (ex. Electronics)
- Units left in stock (ex. 500)
- Selling price/unit (ex. $200)
- Last quarter's sales (ex. 5000 units)
- Profit Margins
- Projected Orders/Current Order

Some possible **graphical components** of the project are:
- Creating a pie chart showing the current inventory distribution based on items and categories.
- Creating a graph showing past profits/sales and projected profits/sales.
- Creating a list showing the entire catalog. This would show the category of the item, name, and how much is left in stock. If there is less than a specified amount or at 0, it will light up in red. Any item over a certain amount will light up in green.


## Who Will Use It?
The target audience for this application are business owners and managers. These include: warehouse managers, operation/logistic managers, and supply chain managers. This is because all of these jobs deal directly with inventory and require a way to keep track of it all. This application is not only meant for large businesses, but can also be utilized for smaller companies. For example, a young entrepreneur selling products on Etsy could use this to be organized. 

## Why this project?
At UBC I am pursuing a double major is CS and Business *BUCS*. So, I am eager to combine these interests in projects like this. Creating an inventory tracker lets me combine my knowledge about business with coding. I am able to find a creative solution to known business problems using an analytical mindset. Also, this interests me because I have always wondered how big corporations keep track of everything they sell. There are millions of products being sold every day/year. So, coding it all will give me a better understanding of what is going on behind the scenes.

## User Stories
- As a user, I want to be able to add an arbitrary amount of items into a catalog.
- As a user, I want to be able to view the list of all items in my catalog.
- As a user, I want to be able to edit the amount left in stock of each item and delete the whole item if necessary.
- As a user, I want to be able to select a specific item and see the amount left in stock, how much it cost, sales last quarter, projected sales this quarter, and if I should order more.
- As a user, I want to be able to filter the catalog by specific category.
- As a user, I want to be able to order the list from items least in stock to most in stock.

## Additional User Stories
- As a user, I want to be able to save my Catalog before exiting the application (if I choose so).
- As a user, I want to be prompted to load in my past catalog list when opening the application (if I choose so).

## Instructions for End User
- You can view the panel that displays Xs (Items) that haev already been added to the Y (catalog) by looking that the table in the center of the screen.
- You can generate the first required action related to the user story 'adding multiple Xs to a Y' by clicking the 'Add Item' button on the top of the screen.
- You can generate the second required action by searching for a all the items in a given catagorey by clicking the 'View All Item in a Category' button.
- You can remove an item from the catalog and table by clicking the 'Remove Item' button.
- You and update the amount of stock an item has by clicking the 'Update Amount In Stock' button.
- You can clear the entire catalog by clicking the 'Clear the Catalog' button.
- As a user, I want to be able to load and save the state of the application with the 'save' button.
- As a user I want to be able to re-load the previously saved state of the application with the 'load' button.
- A user can view the visual componenet of the application by adding an item to the catalog, once this actions in done an image will appear.

## Phase 4: Task 2
- Thu Nov 27 17:14:13 PST 2025
- An Item has been added to the Catalog!

- Thu Nov 27 17:14:17 PST 2025
- An Item has been added to the Catalog!

- Thu Nov 27 17:14:19 PST 2025
- An Item has been specific searched for!

- Thu Nov 27 17:14:19 PST 2025
- An Item has been removed from the Catalog!

- Thu Nov 27 17:14:24 PST 2025
- An Item has been added to the Catalog!

- Thu Nov 27 17:14:28 PST 2025
- An Item has been specific searched for!

- Thu Nov 27 17:14:28 PST 2025
- An Item's Stock has been decreased!

- Thu Nov 27 17:14:33 PST 2025
- An Item has been specific searched for!

- Thu Nov 27 17:14:33 PST 2025
- An Item's Stock has been increased!

- Thu Nov 27 17:14:37 PST 2025
- An Item has been specific searched for!

- Thu Nov 27 17:14:44 PST 2025
- Catalag has been cleared!

## Phase 4: Task 3

- In my UML diagram I noticed a lot of overlapping arrows from the Inventory Class, InventoryScreen Class, and the Inventory Panel Class. This does make sense in theory because they all need the Catalog to work. In the final version of my application I would delete the Inventory Class to make the project smaller, as all the functionality is in the GUI now. Additionally, in the GUI classes there is a lot of overlapping functionality. In both classes there are Button creations and event actions. To improve readability I would create a new interface called 'ItemFunctionality.' This would allow me to add methods like "makeItem" and "removeItem" in the interface and then implement them in the classes themselves. This interface could be used in Item, InventoryPannel, and InventoryScreen class. This would greatly improve readability provide a better structure for the code, and avoid constant duplication.