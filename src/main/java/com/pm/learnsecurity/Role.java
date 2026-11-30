package com.pm.learnsecurity;

import lombok.Getter;

import java.util.Set;

@Getter
public enum Role {
    ROLE_ADMIN(
            Set.of(Permission.ROOM_ADD,
                    Permission.ROOM_VIEW,
                    Permission.ROOM_VIEW_ALL)),

    ROLE_STAFF(
            Set.of(Permission.ROOM_VIEW,
                    Permission.ROOM_VIEW_ALL)),

    ROLE_GUEST(
            Set.of(Permission.ROOM_VIEW_ALL));

    private final Set<Permission> permissions;


    Role(Set<Permission> permissions) {
        this.permissions = permissions;
    }

}
