package org.caja.ideal.MedicCRUDApplication.utils.enums;

import java.util.Arrays;
import java.util.List;

public enum Role {
    CUSTOMER(Arrays.asList()),
    ADMINISTRATOR(Arrays.asList());
    private List<Permission> permissions;

    Role(List<Permission> permissions) {
        this.permissions = permissions;
    }

    public List<Permission> getPermissions() {
        return permissions;
    }

    public void setPermissions(List<Permission> permissions) {
        this.permissions = permissions;
    }

}
