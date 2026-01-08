This project is a fully functional REST API built using the Java Spring Framework.
The goal of this task was to create a backend-only application (REST API) without a frontend,
focusing on the implementation of business logic, database integration with 
Spring Data JPA, and comprehensive exception handling.
The project integrates Swagger UI for easy testing and visualization of the API endpoints.
Swagger UI URL: http://localhost:8080/swagger-ui/index.html
API Docs (JSON): http://localhost:8080/v3/api-docs
Use Cases & HTTP Methods:
1. Create a Product (POST)
   Endpoint: POST /api/v1/products
Receives a JSON body with product details, maps it to a Product object, and saves it to the H2 database.

![img.png](img.png)

2. Get All Products (GET)
   Endpoint: GET /api/v1/products
Retrieves a list of all products currently stored in the database.


![img_1.png](img_1.png)
3. Find Product by ID (GET)
   Endpoint: GET /api/v1/products/2
Retrieves a specific product using its unique ID. 

![img_2.png](img_2.png)

4. Update Product (PUT)
Endpoint: PUT /api/v1/products/{id}
Updates the information of an existing product based on the provided ID.

![img_3.png](img_3.png)
5. Delete Product (DELETE)
   Endpoint: DELETE /api/v1/products/{id}
Removes a product from the database by its ID.

![img_4.png](img_4.png)

Database Management (H2 Console)
The application uses an H2 in-memory database. You can access the web console to execute SQL queries directly.
URL: http://localhost:8080/console
JDBC URL: jdbc:h2:mem:testdb

![img_5.png](img_5.png)

Exception Handling
A custom Global Exception Handler (@ControllerAdvice) is implemented to manage errors gracefully.
For example, if a user tries to find or delete a product that doesn't exist, 
the system returns a clear JSON error message instead of a generic 500 error.

![img_6.png](img_6.png)

How to Run:

Open the project in IntelliJ IDEA.
Ensure Maven dependencies are loaded (Reload Maven Project).
Run the FirstRestApiApplication class.
Open http://localhost:8080/swagger-ui/index.html to start testing. 

![img_7.png](img_7.png)