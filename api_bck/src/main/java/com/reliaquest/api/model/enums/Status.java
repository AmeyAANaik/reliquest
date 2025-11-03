package com.reliaquest.api.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Status {
    SUCCESS(0, "Successfully processed request."),
    ERROR(1, "Error"),
    NOT_FOUND(2, "Not Found"),
    VALIDATION_ERROR(3, "Validation Error");

    private final int code;
    private final String description;

    Status(int code, String description) {
        this.code = code;
        this.description = description;
    }

    Status(String value)
    {
       this.code =  switch (value)
        {  case "Successfully processed request." -> 0;
           default -> 1;
        };
      this.description = value;
    }

    @JsonValue
    public String getDescription() {
        return description;
    }

    @JsonCreator
    public static Status fromJson(String value) {
        return fromString(value);
    }


    public int code() {
        return code;
    }

    public String description() {
        return description;
    }

    public static Status fromString(String value) {
        if (value == null) {
            return null;
        }
        return switch (value) {
            case "Successfully processed request." -> SUCCESS;
            case "Error" -> ERROR;
            case "Not Found" -> NOT_FOUND;
            case "Validation Error" -> VALIDATION_ERROR;
            default -> throw new IllegalArgumentException("Unknown status: " + value);
        };
    }


    public static Status fromCode(int code) {
        for (Status s : values()) {
            if (s.code == code) {
                return s;
            }
        }
        throw new IllegalArgumentException("Unknown Status code: " + code);
    }
}
