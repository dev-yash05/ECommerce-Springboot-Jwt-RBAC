package com.yash.ecommerce.config;

import com.yash.ecommerce.entity.Permission;
import com.yash.ecommerce.entity.Role;
import com.yash.ecommerce.repository.PermissionRepository;
import com.yash.ecommerce.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    @Override
    public void run(String @NonNull ... args) {

        if (roleRepository.count() > 0) {
            return; // Already initialized
        }

        // ---- Create Permissions ----
        Permission productCreate = createPermission("PRODUCT_CREATE");
        Permission productUpdate = createPermission("PRODUCT_UPDATE");
        Permission productDelete = createPermission("PRODUCT_DELETE");
        Permission productView = createPermission("PRODUCT_VIEW");

        Permission orderCreate = createPermission("ORDER_CREATE");
        Permission orderViewOwn = createPermission("ORDER_VIEW_OWN");
        Permission orderViewAll = createPermission("ORDER_VIEW_ALL");

        Permission userViewAll = createPermission("USER_VIEW_ALL");

        // ---- Create Roles ----
        Role admin = Role.builder()
                .name("ROLE_ADMIN")
                .permissions(Set.of(
                        productCreate, productUpdate, productDelete, productView,
                        orderCreate, orderViewOwn, orderViewAll,
                        userViewAll
                ))
                .build();

        Role seller = Role.builder()
                .name("ROLE_SELLER")
                .permissions(Set.of(
                        productCreate, productUpdate, productDelete, productView
                ))
                .build();

        Role buyer = Role.builder()
                .name("ROLE_BUYER")
                .permissions(Set.of(
                        productView,
                        orderCreate,
                        orderViewOwn
                ))
                .build();

        roleRepository.save(admin);
        roleRepository.save(seller);
        roleRepository.save(buyer);

        System.out.println("=== RBAC Initialized Successfully ===");
    }

    private Permission createPermission(String name) {
        return permissionRepository.save(
                Permission.builder().name(name).build()
        );
    }
}
