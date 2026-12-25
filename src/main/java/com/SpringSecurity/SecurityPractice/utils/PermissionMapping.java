package com.SpringSecurity.SecurityPractice.utils;

import com.SpringSecurity.SecurityPractice.entities.enums.Permission;
import com.SpringSecurity.SecurityPractice.entities.enums.Role;
import org.hibernate.query.sql.internal.ParameterRecognizerImpl;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static com.SpringSecurity.SecurityPractice.entities.enums.Permission.*;
import static com.SpringSecurity.SecurityPractice.entities.enums.Role.*;

public class PermissionMapping {

    private static final Map<Role, Set<Permission>> map = Map.of(
            USER,Set.of(USER_VIEW,POST_VIEW),
            CREATOR,Set.of(USER_VIEW,POST_VIEW,USER_UPDATE,POST_UPDATE),
            ADMIN,Set.of(USER_DELETE,USER_CREATE,POST_DELETE,USER_UPDATE,POST_CREATE)
    );

    public static Set<SimpleGrantedAuthority> grantedAuthoritiesFprRole(Role role){
        return map.get(role).stream()
                .map(permission -> new SimpleGrantedAuthority(permission.name()))
                .collect(Collectors.toSet());
    }
}
