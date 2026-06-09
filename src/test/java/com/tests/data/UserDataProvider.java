package com.tests.data;

import org.junit.jupiter.params.provider.Arguments;
import java.util.stream.Stream;

public class UserDataProvider {

    // password is the same for all users
    private static final String PASSWORD = "secret_sauce";

    // user types — matches exactly saucedemo.com credentials
    public static final String STANDARD_USER            = "standard_user";
    public static final String LOCKED_OUT_USER          = "locked_out_user";
    public static final String PROBLEM_USER             = "problem_user";
    public static final String PERFORMANCE_GLITCH_USER  = "performance_glitch_user";
    public static final String ERROR_USER               = "error_user";
    public static final String VISUAL_USER              = "visual_user";
 
    public static Stream<Arguments> allUsers() {
        return Stream.of(
            Arguments.of(STANDARD_USER,           PASSWORD, "SUCCESS"),
            Arguments.of(LOCKED_OUT_USER,          PASSWORD, "LOCKED"),
            Arguments.of(PROBLEM_USER,             PASSWORD, "SUCCESS"),
            Arguments.of(PERFORMANCE_GLITCH_USER,  PASSWORD, "SUCCESS"),
            Arguments.of(ERROR_USER,               PASSWORD, "SUCCESS"),
            Arguments.of(VISUAL_USER,              PASSWORD, "SUCCESS")
        );
    }

}