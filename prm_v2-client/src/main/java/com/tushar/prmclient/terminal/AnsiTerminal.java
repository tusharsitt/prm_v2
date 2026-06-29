package com.tushar.prmclient.terminal;

import java.util.Scanner;

public class AnsiTerminal implements Terminal {

    private static final String RESET = "[0m";
    private static final String BOLD = "[1m";
    private static final String DIM = "[2m";
    private static final String RED = "[31m";
    private static final String GREEN = "[32m";
    private static final String YELLOW = "[33m";
    private static final String BLUE = "[34m";
    private static final String CYAN = "[36m";

    private static final int BOX_WIDTH = 46;
    private static final String DIVIDER_LINE = "──────────────────────────────────────────────";
    private static final String PASSWORD_MASKING_UNAVAILABLE_MESSAGE = "Password masking unavailable in this environment";

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    @Override
    public void boxHeader(String line1, String line2) {
        String horizontalBorder = "═".repeat(BOX_WIDTH);
        String top = "╔" + horizontalBorder + "╗";
        String bottom = "╚" + horizontalBorder + "╝";
        String firstLine = buildBoxContentLine(line1);

        System.out.println(BOLD + BLUE + top + RESET);
        System.out.println(BOLD + BLUE + firstLine + RESET);

        if (line2 != null && !line2.isBlank()) {
            String secondLine = buildBoxContentLine(line2);
            System.out.println(BOLD + BLUE + secondLine + RESET);
        }

        System.out.println(BOLD + BLUE + bottom + RESET);
        System.out.println();
    }

    @Override
    public void boxHeader(String line1) {
        boxHeader(line1, null);
    }

    private String buildBoxContentLine(String text) {
        return "║  " + text + " ".repeat(Math.max(0, BOX_WIDTH - text.length() - 2)) + "║";
    }

    @Override
    public void divider() {
        System.out.println(DIM + DIVIDER_LINE + RESET);
    }

    @Override
    public void blank() {
        System.out.println();
    }

    @Override
    public void println(String text) {
        System.out.println(text);
    }

    @Override
    public void success(String text) {
        System.out.println(GREEN + "✓ " + text + RESET);
    }

    @Override
    public void error(String text) {
        System.out.println(RED + "✗ " + text + RESET);
    }

    @Override
    public void warn(String text) {
        System.out.println(YELLOW + "⚠  " + text + RESET);
    }

    @Override
    public void info(String text) {
        System.out.println(CYAN + "ℹ  " + text + RESET);
    }

    @Override
    public void menuItem(int number, String label) {
        System.out.println(BOLD + "  [" + number + "]" + RESET + " " + label);
    }

    @Override
    public void menuItem(String key, String label) {
        System.out.println(BOLD + "  [" + key + "]" + RESET + " " + label);
    }

    @Override
    public String prompt(String label) {
        System.out.print(CYAN + label + ": " + RESET);
        return scanner.nextLine().trim();
    }

    @Override
    public String promptOptional(String label) {
        System.out.print(CYAN + label + " (optional): " + RESET);
        String value = scanner.nextLine().trim();
        return value.isBlank() ? null : value;
    }

    @Override
    public String promptPassword(String label) {
        System.out.print(CYAN + label + ": " + RESET);
        if (System.console() != null) {
            char[] passwordChars = System.console().readPassword();
            return new String(passwordChars);
        }
        warn(PASSWORD_MASKING_UNAVAILABLE_MESSAGE);
        return scanner.nextLine().trim();
    }

    @Override
    public int promptChoice(String label, int min, int max) {
        while (true) {
            System.out.print(CYAN + label + " [" + min + "-" + max + "]: " + RESET);
            String input = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                if (choice >= min && choice <= max) {
                    return choice;
                }
                error("Enter a number between " + min + " and " + max);
            } catch (NumberFormatException exception) {
                error("Enter a valid number");
            }
        }
    }

    @Override
    public boolean confirm(String label) {
        System.out.print(YELLOW + label + " (y/n): " + RESET);
        String input = scanner.nextLine().trim().toLowerCase();
        return input.equals("y") || input.equals("yes");
    }

    @Override
    public void pressEnterToContinue() {
        System.out.print(DIM + "\nPress Enter to continue..." + RESET);
        scanner.nextLine();
    }
}
