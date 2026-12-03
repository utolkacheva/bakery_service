package ru.vsu.cs.tolkacheva_u_a.task1.ui;

import java.math.BigDecimal;
import java.util.Scanner;
import java.util.UUID;

public class ConsoleInput {
    private final Scanner scanner = new Scanner(System.in);

    public String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public BigDecimal readDecimal(String prompt) {
        String value = readText(prompt).trim().replace(',', '.');

        try {
            return new BigDecimal(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Введите корректное число.");
        }
    }

    public int readInt(String prompt) {
        try {
            return Integer.parseInt(readText(prompt).trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Введите целое число.");
        }
    }

    public UUID readUuid(String prompt) {
        try {
            return UUID.fromString(readText(prompt).trim());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Введите полный корректный UUID из списка.");
        }
    }
}