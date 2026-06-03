package com.kwefati.model;

public record Word(
    String value,
    int length
) implements TextElement {}
