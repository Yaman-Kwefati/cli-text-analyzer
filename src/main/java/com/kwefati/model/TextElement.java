package com.kwefati.model;

public sealed interface TextElement permits Word, Numeric, Punctuation{
    String value();
}
