# Data Model: Java CRUD Application

## Entity: User
Represents an individual in the system.

- **Attributes**:
  - `id`: Long (PK, auto-increment)
  - `username`: String (Unique, Not null, 3-50 chars)
  - `email`: String (Unique, Not null, Email format)
  - `groups`: List<Group> (Many-to-Many)

- **Validation Rules**:
  - Username must be alphanumeric.
  - Email must be a valid email address.

## Entity: Group
Represents a collection of users.

- **Attributes**:
  - `id`: Long (PK, auto-increment)
  - `name`: String (Unique, Not null, 2-100 chars)
  - `users`: List<User> (Many-to-Many, mapped by `groups` in User)

- **Validation Rules**:
  - Name cannot be empty or blank.

## Relationships
- **User ↔ Group**: Many-to-Many relationship.
  - **Join Table**: `user_groups`
  - **Columns**: `user_id` (FK to User), `group_id` (FK to Group)

## State Transitions
- **User Creation**: Requires valid username and email. Initial group list is empty.
- **Group Assignment**: A user can be added to or removed from a group.
- **Entity Deletion**: Deleting a User should remove its entries from `user_groups` but NOT delete the Groups. Deleting a Group should remove its entries from `user_groups` but NOT delete the Users.
