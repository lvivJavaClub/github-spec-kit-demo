# Group API Contracts

Base Path: `/api/v1/groups`

## GET /api/v1/groups
List all groups.
- **Response**: `200 OK`
- **Body**: Array of Group objects.

## POST /api/v1/groups
Create a new group.
- **Request Body**:
  ```json
  {
    "name": "Admin Group"
  }
  ```
- **Response**: `201 Created`
- **Body**: Created Group object with ID.

## GET /api/v1/groups/{id}
Get group by ID.
- **Response**: `200 OK` or `404 Not Found`.

## PUT /api/v1/groups/{id}
Update group.
- **Request Body**:
  ```json
  {
    "name": "Updated Admin Group"
  }
  ```
- **Response**: `200 OK`.

## DELETE /api/v1/groups/{id}
Delete group.
- **Response**: `204 No Content`.
