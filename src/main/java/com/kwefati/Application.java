package com.kwefati;

import com.kwefati.engine.TextAnalyzer;
import com.kwefati.model.TextElement;
import com.kwefati.model.TokenMetrics;

import java.util.List;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Type something:\n");

        String textToAnalyze = scanner.nextLine();
        TextAnalyzer analyser = new TextAnalyzer();

        List<TextElement> tokens = analyser.tokenize(textToAnalyze);
        TokenMetrics metrics = analyser.analyze(tokens);

        System.out.println("=== Analysis Results ===");
        System.out.printf("Total Words:        %d%n", metrics.totalWords());
        System.out.printf("Unique Words:       %d%n", metrics.uniqueWords());
        System.out.printf("Numeric Tokens:     %d%n", metrics.numericTokens());
        System.out.printf("Avg Word Length:    %.2f%n", metrics.averageWordLength());
    }
}
