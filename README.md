# ECS160 HW1

## Part A: Configuration (Singleton)

There is only ever one `Configuration` object, and you get it with `getInstance()` / `get_instance()`.

- **Java:** the constructor is private, so `getInstance()` is the only way to get the object.
- **C++:** `getInstance()` returns a static object. Copying and assigning are deleted, so no one can make a second copy.
- **Python:** the object is stored in `__instance`, and `Configuration()` always returns that same object.

Python can't fully enforce a singleton because it has no private constructors or fields. Someone could still reset `_Configuration__instance` and make a new object.

## Part B: Logging (Decorator)

Every call to a `User` method prints a `[LOG]` line first.

- **Java:** `LoggingUser` wraps any `User` and prints the log line before calling the real method. `AdminUser` is unchanged.
- **Python:** the `@log` decorator is added to each `AdminUser` method.

The downside of Python's `@log` syntax: it's fixed when the class is written. It logs every `AdminUser`, you have to edit the class to add it, and you can't turn it on for just one object the way a wrapper class can.

## Part C: Evaluator (Visitor)

`Evaluator` walks the tree and computes the answer.

- **Java:** each node has `accept()`, which calls the matching `visit()` method in `Evaluator`. New operations are new visitor classes, so the node classes don't change. If a new node like `Mod` is added, the code won't compile until `Evaluator` handles it.
- **Rust (extra credit):** `eval()` uses a `match` on every kind of node. If a new node like `Mod` is added, the code won't compile until `eval()` handles it.
