cmake_minimum_required(VERSION 3.15)
project(JennyArchiveNative)

set(CMAKE_CXX_STANDARD 17)

add_library(JennyArchiveNative SHARED
    RenderHook.cpp
    MemoryScanner.cpp
)

target_include_directories(JennyArchiveNative PRIVATE ${CMAKE_CURRENT_SOURCE_DIR})
