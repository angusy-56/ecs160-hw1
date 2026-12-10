#ifndef CONFIGURATION_H
#define CONFIGURATION_H

#include <string>

class Configuration {
public:
    static Configuration& getInstance();

    // otherwise you can copy it and get a second Configuration
    Configuration(const Configuration&) = delete;
    Configuration& operator=(const Configuration&) = delete;
    Configuration(Configuration&&) = delete;
    Configuration& operator=(Configuration&&) = delete;

    const std::string& getAppName() const;
    void setAppName(const std::string& appName);

    const std::string& getLogLevel() const;
    void setLogLevel(const std::string& logLevel);

    int getMaxConnections() const;
    void setMaxConnections(int maxConnections);

    bool isDebugMode() const;
    void setDebugMode(bool debugMode);

private:
    Configuration();
    ~Configuration() = default;

    std::string appName;
    std::string logLevel;
    int maxConnections;
    bool debugMode;
};

#endif
