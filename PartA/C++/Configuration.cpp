#include "Configuration.h"

Configuration::Configuration()
    : appName("ECS160-HW1"), logLevel("INFO"), maxConnections(32), debugMode(true) {}

Configuration& Configuration::getInstance() {
    static Configuration instance;
    return instance;
}

const std::string& Configuration::getAppName() const {
    return appName;
}

void Configuration::setAppName(const std::string& value) {
    appName = value;
}

const std::string& Configuration::getLogLevel() const {
    return logLevel;
}

void Configuration::setLogLevel(const std::string& value) {
    logLevel = value;
}

int Configuration::getMaxConnections() const {
    return maxConnections;
}

void Configuration::setMaxConnections(int value) {
    maxConnections = value;
}

bool Configuration::isDebugMode() const {
    return debugMode;
}

void Configuration::setDebugMode(bool value) {
    debugMode = value;
}
