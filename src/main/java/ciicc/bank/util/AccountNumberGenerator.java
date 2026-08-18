package ciicc.bank.util;

public class AccountNumberGenerator {

    private static final String PREFIX = "ACC";

    public static String generate() {

        long timestamp = System.currentTimeMillis();
        return String.format("%s%04d", PREFIX, timestamp);
    }

}
