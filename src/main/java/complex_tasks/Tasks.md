# Java Homework — Complex Tasks for the Express Java Module

## Task 1 — Universal Entity Manager

### Description

Develop a generic class `EntityManager<T>` that manages a collection of objects of any type `T`, providing thread-safe methods for adding, removing, and retrieving elements. The class should also provide specialized filtering methods that allow users to retrieve elements based on specific criteria.

### Functional Requirements

1. **Adding Elements**: A method for adding an object to the collection. The operation must be thread-safe.
2. **Removing Elements**: A method for removing an object from the collection. It returns `true` if the object was removed and `false` if the object was not found in the collection. The operation must be thread-safe.
3. **Getting All Elements**: A method that returns a copy of the list containing all elements, ensuring that the original collection cannot be modified through the returned list.
4. **Specialized Filtering Methods**:

    - **Filter by Age**: Returns a list of users within a specified age range.
    - **Filter by Name**: Returns a list of users whose names match the specified string.
    - **Filter by Activity Status**: Returns a list of users with the specified activity status.

---

## Task 2 — User Data Validator

### Description

Develop a validation system for a user data model that checks whether the name, age, and email are valid. Validation must be controlled by a global flag called `validationEnabled`, which can be enabled or disabled. If the data does not pass validation, a custom exception called `InvalidUserException` must be thrown.

### Data Model

- **User**: A class representing a user with attributes for name, age, and email.

### Validator Class

- **UserValidator**: A service that provides methods for validating `User` objects against specific rules.

### Functional Requirements

1. **Name Validation**: The name must not be empty and must start with an uppercase letter.
2. **Age Validation**: The age must be between 18 and 100.
3. **Email Validation**: The email must match a standard email format.
4. **Validation Control**: Data validation should only be performed if the `validationEnabled` flag is set to `true`.
5. **Exceptions**: If invalid data is detected, an `InvalidUserException` must be thrown.

---

## Task 3 — Student Grade Management

### Description

Create a system for managing and analyzing student grades using a generic approach. The system should support different numeric grade types, validate input data, and provide functionality for calculating statistical values.

### Functional Requirements

**Class `StudentGrade<T>`:**

- Fields for the student's name, subject, and grade.
- The grade must be of type `T`, which extends the `Number` class.
- A constructor for initializing all fields.
- Getters for accessing the fields.

**Service `GradeService<T>`:**

- A `List<StudentGrade<T>>` for storing grades.
- A method for adding a grade (`addGrade`), which also validates that the grade is not negative.
- A method for calculating the average grade for a specific subject.
- Exception handling using `InvalidGradeException` if a grade is invalid.

**Multithreading:**

- Ensure thread safety when adding grades by using `synchronized`.

---

## Task 4 — Movie Rating System

### Description

Develop a system that allows users to rate movies and manage those ratings. The system should support different rating types, such as integers and decimal values, and provide functionality for calculating the average rating of a movie and sorting movies by popularity.

### Functional Requirements

**Classes and Interfaces:**

- **Movie**: A class representing a movie, with fields for its title and other characteristics.
- **Rating<T extends Number>**: A class for storing a movie rating. `T` can be `Integer`, `Double`, etc.
- **MovieService**: A service for managing movies and their ratings.

**Rating Management:**

- Store ratings in a `Map<Movie, List<Rating>>`.
- A method for adding a rating to a movie. The method must be thread-safe and validate that the rating is within the allowed range (for example, between 1 and 10).
- The ability to calculate the average rating for each movie.

**Data Processing:**

- Use Stream API to calculate the average rating.
- Use Stream API and lambda expressions to sort movies by their average rating.

---

## Task 5 — Warehouse Inventory Management

### Description

Develop a warehouse management system that allows adding and retrieving products of different types. The system should control access to the inventory using a variable called `isInventoryOpen` and handle situations when products run out of stock by throwing an `OutOfStockException`.

### Functional Requirements

**Classes and Interfaces:**

- **Product**: A product with basic attributes such as name, price, and category.
- **InventoryService**: A service for managing warehouse inventory. It must support operations for adding products and retrieving products by category.

**Inventory Management:**

- Store products in a `Map<String, List<Product>>`, where the key represents the product category.
- A method for adding a product to the inventory. If the `isInventoryOpen` flag is `false`, the product must not be added.
- A method for retrieving a product by category. If there are no products in the specified category, an `OutOfStockException` must be thrown.

**Data Processing:**

- Use Stream API to search and filter products by category.
- Filter products by price using lambda expressions.

---

## Task 6 — Task Manager

### Description

Develop a task management service that allows users to add, delete, and search for tasks based on different criteria. Each task must have a unique identifier of a generic type, a status, a priority, and a date.

### Functional Requirements

**Classes and Interfaces:**

- **Task<T>**: A class representing a task. It must contain fields for ID, status, priority, and date.
- **TaskService<T>**: A service for managing tasks, including methods for adding, deleting, and searching for tasks.

**Task Management:**

- **Adding Tasks**: A method for adding a new task to the list.
- **Deleting Tasks**: A method for deleting a task by its ID. The method must be synchronized to prevent concurrent access.
- **Searching Tasks**: Methods for filtering tasks by status and priority, as well as sorting tasks by date.

**Data Processing:**

- Use Stream API to filter and sort tasks.
- Use lambda expressions to sort tasks by date.