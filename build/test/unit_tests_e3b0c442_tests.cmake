add_test([=[ServerTest.Init]=]  /Users/kerbear/Desktop/SonarQube/cpp-demo-main/build/unit_tests [==[--gtest_filter=ServerTest.Init]==] --gtest_also_run_disabled_tests)
set_tests_properties([=[ServerTest.Init]=]
  PROPERTIES
    
    DEF_SOURCE_LINE [==[/Users/kerbear/Desktop/SonarQube/cpp-demo-main/test/ServerTest.cpp:10]==]
    WORKING_DIRECTORY [==[/Users/kerbear/Desktop/SonarQube/cpp-demo-main/build/test]==]
    SKIP_REGULAR_EXPRESSION [==[\[  SKIPPED \]]==]
    
)
set(unit_tests_TESTS [==[ServerTest.Init]==])
