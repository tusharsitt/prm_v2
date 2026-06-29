package com.tushar.prmclient.terminal;

public interface Terminal {

    void clearScreen();

    void boxHeader(String line1, String line2);

    void boxHeader(String line1);

    void divider();

    void blank();

    void println(String text);

    void success(String text);

    void error(String text);

    void warn(String text);

    void info(String text);

    void menuItem(int number, String label);

    void menuItem(String key, String label);

    String prompt(String label);

    String promptOptional(String label);

    String promptPassword(String label);

    int promptChoice(String label, int min, int max);

    boolean confirm(String label);

    void pressEnterToContinue();
}
