package com.returngis.pulse.exception;

public class DuplicateResourceException extends RuntimeException {

    private final String resourceName;
    private final String fieldValue;

    public DuplicateResourceException(String resourceName, String fieldValue) {
        super(String.format("%s already exists with value: %s", resourceName, fieldValue));
        this.resourceName = resourceName;
        this.fieldValue = fieldValue;
    }

    public String getResourceName() {
        return resourceName;
    }

    public String getFieldValue() {
        return fieldValue;
    }
}
