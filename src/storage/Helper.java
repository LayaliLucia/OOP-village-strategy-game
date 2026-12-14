package storage;

public class Helper {

    private Helper() {
    }

    public static int toInt(String text, int defaultValue) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    public static double toDouble(String text, double defaultValue) {
        try {
            return Double.parseDouble(text.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    public static boolean isValidText(String text, int minLength) {
        return text != null && text.trim().length() >= minLength
                && text.indexOf(",") < 0 && text.indexOf(";") < 0 && text.indexOf("|") < 0;
    }
}
