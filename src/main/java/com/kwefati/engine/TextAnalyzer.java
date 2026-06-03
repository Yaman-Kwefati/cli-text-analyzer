package com.kwefati.engine;

import com.kwefati.model.*;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class TextAnalyzer {
    public TextElement classify(String token) {
        String cleanToken = token.replaceAll("[^a-zA-Z0-9.]", "");

        if (cleanToken.isBlank()) {
            return new Punctuation(token);
        }

        return switch (cleanToken) {
            case String s when s.matches("\\d+(\\.\\d+)?") -> new Numeric(s, Double.parseDouble(s));
            case String s when s.matches("[a-zA-Z]+") -> new Word(s, s.length());
            default -> new Punctuation(token);
        };
    }

    public List<TextElement> tokenize(String input) {
        if (input == null || input.isBlank()) {
            return List.of();
        }

        return Arrays.stream(input.split("\\s+"))
                .map(this::classify)
                .toList();
    }

    public TokenMetrics analyze(List<TextElement> elements) {
        List<Word> words = elements.stream()
                .filter(element -> element instanceof Word)
                .map(element -> (Word) element)
                .toList();

        long numericCount = elements.stream()
                .filter(element -> element instanceof Numeric)
                .count();

        Set<String> uniqueWords = words.stream()
                .map(Word::value)
                .map(String::toLowerCase)
                .collect(Collectors.toSet());

        double averageLength = words.stream()
                .mapToInt(Word::length)
                .average()
                .orElse(0.0);

        return new TokenMetrics(words.size(), uniqueWords.size(), (int) numericCount, averageLength);
    }
}
