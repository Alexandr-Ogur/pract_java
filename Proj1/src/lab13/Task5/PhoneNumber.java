package lab13.Task5;

class PhoneNumber {
    private String original;
    private String formatted;

    public PhoneNumber(String number) {
        this.original = number;
        this.formatted = formatNumber(number);
    }

    private String formatNumber(String number) {
        String digits = number.replaceAll("[^+\\d]", "");

        if (digits.startsWith("8") && digits.length() == 11) {
            digits = "+7" + digits.substring(1);
        }

        if (digits.length() >= 11) {
            String countryCode = digits.substring(0, digits.length() - 10);
            String mainNumber = digits.substring(digits.length() - 10);

            return String.format("%s %s %s %s",
                    countryCode,
                    mainNumber.substring(0, 3),
                    mainNumber.substring(3, 6),
                    mainNumber.substring(6));
        }

        return number;
    }

    public String getFormatted() {
        return formatted;
    }

    @Override
    public String toString() {
        return String.format("Исходный: %s  Форматированный: %s", original, formatted);
    }
}
