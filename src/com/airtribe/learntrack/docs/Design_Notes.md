# Design Notes – LearnTrack

This document explains important design decisions used in the LearnTrack project.

---

## Why ArrayList Instead of Array?
ArrayList is used instead of arrays because:
- Arrays have fixed size
- ArrayList can grow dynamically
- It simplifies add, remove, and traversal operations
- The number of students, courses, and enrollments is not known in advance

Using ArrayList makes the application flexible and easier to maintain.

---

## Use of Static Members and Why
Static members are used in the `IdGenerator` utility class.

Reasons:
- To generate unique IDs for students, courses, and enrollments
- To maintain a single, shared ID counter across the application
- To avoid duplicating ID logic inside multiple services

Static methods allow ID generation without creating objects.

---

## Use of Inheritance and Its Benefits
Inheritance is used to represent real-world relationships.

Example:
- `Person` is a base class
- `Student` extends `Person`

Benefits:
- Reuse of common fields like name and email
- Cleaner and more maintainable code
- Clear demonstration of OOP principles
- Easy future extension (e.g., Trainer extending Person)

Method overriding is used where specialized behavior is required.

---

## Separation of Concerns
The project follows a layered design:
- UI layer handles user interaction
- Service layer handles business logic
- Entity layer represents data models
- Utility layer provides reusable helpers
- Exception layer handles error scenarios

This improves readability, maintainability, and scalability.
