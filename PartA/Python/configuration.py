class Configuration:
    __instance = None

    def __new__(cls):
        if Configuration.__instance is None:
            Configuration.__instance = super().__new__(cls)
            Configuration.__instance.app_name = "ECS160-HW1"
            Configuration.__instance.log_level = "INFO"
            Configuration.__instance.max_connections = 32
            Configuration.__instance.debug_mode = True
        return Configuration.__instance

    @classmethod
    def get_instance(cls):
        if cls.__instance is None:
            Configuration()
        return cls.__instance
