package com.returngis.pulse.exception;

public class ResourceNotFoundException extends RuntimeException {

    private final String resourceName;
    private final String fieldValue;

    public ResourceNotFoundException(String resourceName, String fieldValue) {
        super(String.format("%s not found with value: %s", resourceName, fieldValue));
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
