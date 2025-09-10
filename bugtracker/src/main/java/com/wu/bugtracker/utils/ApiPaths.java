package com.wu.bugtracker.utils;

public final class ApiPaths {
    private ApiPaths() {}

    public static final String BASE_API = "/api";

    // User APIs
    public static final String USERS = BASE_API + "/users";

    // Project APIs
    public static final String PROJECTS = BASE_API + "/projects";

    // Bug APIs
    public static final String BUGS = BASE_API + "/bugs";

    // Comment APIs
    public static final String COMMENTS = BASE_API + "/comments";
}
