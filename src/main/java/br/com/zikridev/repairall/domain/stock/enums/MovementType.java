package br.com.zikridev.repairall.domain.stock.enums;

import java.util.Arrays;

public enum MovementType {

    PURCHASE_ENTRY("purchase_entry"),
    RETURN_ENTRY("return_entry"),

    SERVICE_ORDER_OUTPUT("service_order_output"),
    DAMAGE_ISSUE("damage_issue"),
    LOSS_ISSUE("loss_issue"),
    
    INVENTORY_ADJUSTMENT("inventory_adjustment");

    private String label;

    MovementType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static MovementType from(String value) {
        return Arrays.stream(values())
                .filter(r -> r.name().equalsIgnoreCase(value)
                        || r.label.equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid movement type: " + value));
    }
}
