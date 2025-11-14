cmake_minimum_required(VERSION 4.1.2)

project("app")


add_library(${CMAKE_PROJECT_NAME} SHARED
    # List C/C++ source files with relative paths to this CMakeLists.txt.
    app.cpp)

find_package(game-activity REQUIRED CONFIG)
find_package(shadowhook REQUIRED CONFIG)

target_link_libraries(${CMAKE_PROJECT_NAME}
        android
        game-activity::game-activity_static
        shadowhook::shadowhook
        log
)
