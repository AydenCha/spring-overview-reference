package com.codeit.reference.soc;

import java.util.Set;

public class User {

    private final String name;
    private final Set<String> permissions;

    public User(String name, Set<String> permissions) {
        this.name = name;
        this.permissions = permissions;
    }

    public String getName() {
        return name;
    }

    public boolean hasPermission(String permission) {
        return permissions.contains(permission);
    }
}
