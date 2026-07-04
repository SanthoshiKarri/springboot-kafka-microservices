package com.santhoshikarri.identity_service.enums;

public enum ERole {
    CUSTOMER("CUSTOMER"),
    EMPLOYEE("EMPLOYEE"),
    ADMINISTRATOR("ADMINISTRATOR");

    private final String label;

    ERole(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
