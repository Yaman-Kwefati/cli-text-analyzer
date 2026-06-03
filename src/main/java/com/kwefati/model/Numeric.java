package com.kwefati.model;

public record Numeric(
        String value,
        double numericValue
) implements TextElement {
}
