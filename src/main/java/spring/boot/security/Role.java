        package spring.boot.security;

        import java.util.Set;

        import static spring.boot.security.Permission.*;

        public enum Role {

            ADMIN(Set.of(READ, WRITE, DELETE)),
            STUDENT(Set.of(READ));

            Role(Set<Permission> permissions) {
                this.permissions = permissions;
            }

            private final Set<Permission> permissions;



            public Set<Permission> getPermissions() {
                return permissions;
            }
        }
