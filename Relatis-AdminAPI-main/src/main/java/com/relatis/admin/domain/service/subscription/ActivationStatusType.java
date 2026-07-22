package com.relatis.admin.domain.service.subscription;

public enum ActivationStatusType {

    NEW(1),
    ACTIVE(2),
    SUSPENDED(3);
    private final int type;

    ActivationStatusType(int type) {
        this.type = type;
    }

    public int getTypeAsCode() {
        return type;
    }

    public static String convertActivationCodeToType(int activationTypeCode) {
        for (ActivationStatusType activationtype : ActivationStatusType.values()) {
            if (activationtype.getTypeAsCode() == activationTypeCode) {
                return activationtype.name();
            }
        }
        return null;
    }

    public static int convertActivationTypeToCode(String activationStatus) {
        ActivationStatusType activationStatusType = ActivationStatusType.valueOf(activationStatus);
        for (ActivationStatusType color : ActivationStatusType.values()) {
            if (color.getTypeAsCode() == activationStatusType.getTypeAsCode()) {
                return color.getTypeAsCode();
            }
        }
        return -1;
    }
}


