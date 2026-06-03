package com.kwefati.model;

public record TokenMetrics(
        int totalWords,
        int uniqueWords,
        int numericTokens,
        double averageWordLength
) {}