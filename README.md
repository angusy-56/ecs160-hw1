# ECS160 HW1

## Part A

Java: private constructor, getInstance() creates the object the first time you call it.

C++: static local variable in getInstance() (Meyers singleton).

Python: keep the one instance in `__instance`. Double underscore so the name gets mangled.

### Copy constructor / assignment (C++)

Yeah they break it. If I leave them, I can do
Configuration c = Configuration::getInstance();
and now there are two. Assignment would also copy the data around. I deleted copy ctor, assignment, and the move ones too.

### Why python isn't a real singleton

There's no private in python.

You can still do Configuration._Configuration__instance = None and then make another one.
Configuration() still works, I just made __new__ hand back the same object. Defaults are in __initialize because if I put them in __init__ they get reset every time someone calls Configuration().
object.__new__(Configuration) bypasses my __new__.
copy and pickle can also clone it.

Java and C++ can actually enforce this. Python can't.

## Part B

Java LoggingUser wraps a User and logs before calling the real method. AdminUser is the same as before.

Python I just put @log on the AdminUser methods. functools.wraps so the name stays the same in the print.

### @decorator vs writing a wrapper class

They're not the same thing. @log happens when the class is defined.

You can't log only one instance.
You have to edit AdminUser.
You can't stack Logging(Caching(x)) at runtime.
If you add a method and forget @log it just won't log.
The wrapper makes stack traces a little weirder.

## Part C

Each node has accept() which calls visitor.visit(this). Evaluator implements the visitor and does the math.

New operations = new visitor class, don't have to touch Add/Sub/etc.

If I added Mod:
Mod needs accept
accept needs visit(Mod) on the interface
then Evaluator won't compile until I write visit(Mod)
