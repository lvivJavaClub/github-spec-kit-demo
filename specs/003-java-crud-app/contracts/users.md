# User API Contracts

Base Path: `/api/v1/users`

## GET /api/v1/users
List all users.
- **Response**: `200 OK`
- **Body**: Array of User objects.

## POST /api/v1/users
Create a new user.
- **Request Body**:
  ```json
  {
    "username": "jdoe",
    "email": "jdoe@example.com"
  }
  ```
- **Response**: `201 Created`
- **Body**: Created User object with ID.

## GET /api/v1/users/{id}
Get user by ID.
- **Response**: `200 OK` or `404 Not Found`.

## PUT /api/v1/users/{id}
Update user.
- **Request Body**: Partial or full user object.
- **Response**: `200 OK`.

## DELETE /api/v1/users/{id}
Delete user.
- **Response**: `204 No Content`.

## POST /api/v1/users/{id}/groups/{groupId}
Add user to a group.
- **Response**: `200 OK`.

## DELETE /api/v1/users/{id}/groups/{groupId}
Remove user from a group.
- **Response**: `200 OK`.
