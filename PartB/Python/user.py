import functools

def log(func):
    @functools.wraps(func)
    def wrapper(self, *args):
        printed = []
        for a in args:
            if isinstance(a, str):
                printed.append('"' + a + '"')
            else:
                printed.append(str(a))
        print("[LOG] " + type(self).__name__ + "." + func.__name__ + "(" + ", ".join(printed) + ")")
        return func(self, *args)
    return wrapper


class User:
    def get_name(self):
        pass
    def get_email(self):
        pass
    def set_email(self, email):
        pass


class AdminUser(User):
    def __init__(self, name, email):
        self.name = name
        self.email = email

    @log
    def get_name(self):
        return self.name

    @log
    def get_email(self):
        return self.email

    @log
    def set_email(self, email):
        self.email = email
