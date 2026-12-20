# Greenfield Product Search

A full-stack product search application built using Java Spring Boot, MongoDB and React.

## Project Overview

Greenfield Product Search provides a simple interface to search and filter products from a MongoDB catalog.

Users can:
- Search products by name using prefix matching.
- Filter products by category.
- View paginated search results.
- View the total number of matching products.

## Technology Stack

**Backend**
- Java 17
- Spring Boot
- Spring Data MongoDB
- Maven
- JUnit 5 and Mockito

**Frontend**
- React
- JavaScript
- Bootstrap 5
- Parcel
- Native Fetch API
- Jest and React Testing Library

**Database**
- MongoDB

## Project Structure

```text
greenfield-product-search/
├── backend/
│   ├── src/
│   └── pom.xml
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   └── services/
│   ├── index.html
│   └── package.json
├── .gitignore
└── README.md
```

## Prerequisites

Install the following before running the application:

- Java 17 or above
- Maven
- Node.js and npm
- MongoDB Community Server

## MongoDB Configuration

Make sure MongoDB is running locally on port `27017`.

The backend connects using:

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/searchhub
```

The database and product collection are populated by the application's data initializer when the collection is empty.

Expected sample data: 50,007 products, including seven predefined test fixtures.

## Running the Backend

Navigate to the backend directory:

```bash
cd backend
```

Run the application:

```bash
mvn spring-boot:run
```

Backend runs at:

```text
http://localhost:8080
```

## Running the Frontend

Open another terminal and navigate to the frontend directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the React application:

```bash
npm start
```

Frontend runs at:

```text
http://localhost:1234
```

## Search API

**Endpoint**

```http
GET /api/products/search
```

**Query Parameters**

| Parameter | Description | Default |
|---|---|---|
| q | Product name prefix | Empty |
| category | Product category | All |
| page | Page number (zero-based) | 0 |
| size | Number of results per page | 20 |

**Example Request**

```http
GET http://localhost:8080/api/products/search?q=alpha&category=TOOLS&page=0&size=2
```

**Supported Categories**

- TOOLS
- OFFICE
- ELECTRONICS

**Response Structure**

```json
{
  "items": [],
  "page": 0,
  "size": 2,
  "total": 3,
  "totalPages": 2
}
```

## Testing

Backend tests:

```bash
cd backend
mvn test
```

Frontend tests:

```bash
cd frontend
npm test -- --runInBand
```

## Implementation Notes

- Search and filtering are performed at the backend.
- MongoDB handles filtering, sorting and pagination.
- Search input is normalized before matching.
- Special regex characters in search input are treated literally.
- Only active products are returned.
- Results are sorted by normalized product name and product ID.

## AI Assistance

AI assistance was used during development for implementation guidance, debugging and code review.

The implementation can be checked by running the backend and frontend locally, executing the test suites and verifying the search API responses.

## Author

Manshi Raj
