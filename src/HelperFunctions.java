import javax.swing.*;
import java.time.LocalDate;
import java.time.Year;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class HelperFunctions {

    public static Object chooseObjectFromList(List list) {

        if (list.isEmpty()) return null;

        return JOptionPane.showInputDialog(null,
                "choose", "Ursol",
                JOptionPane.QUESTION_MESSAGE, null, list.toArray(), 0);

    }

    public static int chooseIn(String[][] matrix) {

        String[] matrixElementsList = new String[matrix.length];
        for (int i = 0; i < matrix.length; i++) {
            matrixElementsList[i] = Arrays.toString(matrix[i]);
        }

        String selectedElement = (String) JOptionPane.showInputDialog(null,
                "Choose...", "Ursol",
                JOptionPane.QUESTION_MESSAGE, null, matrixElementsList, null);

        if (selectedElement != null) {
            int item = Arrays.asList(matrixElementsList).indexOf(selectedElement);
            return item;
        }

        return -1;

    }

    public static boolean isNumberFrom1To10000000(String str) {
        if (str.isEmpty()) {
            return false;
        } else {
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) < '0' || str.charAt(i) > '9') return false;
            }
            int num = Integer.parseInt(str);
            if (num < 1 || num > 1000000000) return false;
        }
        return true;
    }

    public static boolean isPositiveDouble(String str) {
        int commaCount = 0;
        if (str.isEmpty()) {
            return false;
        } else {
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) < '0' || str.charAt(i) > '9') {
                    if (str.charAt(i) != '.') {
                        return false;
                    } else {
                        commaCount++;
                    }
                    if (commaCount > 1) return false;
                }
            }
            double num = Double.parseDouble(str);
            if (num <= 0) return false;
        }
        return true;
    }

    public static int askPositiveNumber(String msg) {
        String str;
        do {
            str = JOptionPane.showInputDialog(null, msg);
            if (str == null) return -1;
        } while (str.isEmpty() || !isNumberFrom1To10000000(str));
        return Integer.parseInt(str);
    }

    public static double askPositiveDouble(String msg) {
        String str;
        do {
            str = JOptionPane.showInputDialog(null, msg);
            if (str == null) return -1;
        } while (str.isEmpty() || !isPositiveDouble(str));
        return Double.parseDouble(str);
    }

    public static String askNonEmptyString(String msg) {
        String str;
        do {
            str = JOptionPane.showInputDialog(null, msg);
            if (str == null) return null;
        } while (str.trim().isEmpty());
        return str;
    }

    public static LocalDate askDateGreaterOrEqualToday(String msg) {
        LocalDate inputDate = null;
        boolean isDateFormat;
        boolean isDateGreaterOrEqualNow;
        boolean isDateExists;

        do {
            String dateStr = JOptionPane.showInputDialog(null, msg + ". Format: yyyy-MM-dd");
            isDateFormat = true;
            isDateGreaterOrEqualNow = true;
            isDateExists =true;

            if (dateStr != null && !dateStr.trim().isEmpty()) {

                isDateFormat = isDateFormat(dateStr);

                if (isDateFormat) {
                    if (isDateExists(dateStr)) {
                        inputDate = LocalDate.parse(dateStr);
                        if (inputDate.isBefore(LocalDate.now())) {
                            JOptionPane.showMessageDialog(null, "date cannot be in the past");
                            isDateGreaterOrEqualNow = false;
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Date does not exist");
                        isDateExists = false;
                    }
                } else JOptionPane.showMessageDialog(null, "Format not correct");
            }

        } while (!isDateGreaterOrEqualNow || !isDateFormat || !isDateExists);

        return inputDate;
    }

    public static LocalDate askDateLessOrEqualNow(String msg) {

        LocalDate inputDate = null;
        boolean isDateFormat;
        boolean isDateLessOrEqualNow;
        boolean isDateExists;

        do {
            String dateStr = JOptionPane.showInputDialog(null, msg + ". Format: yyyy-MM-dd");
            isDateFormat = true;
            isDateLessOrEqualNow = true;
            isDateExists =true;

            if (dateStr != null && !dateStr.trim().isEmpty()) {

                isDateFormat = isDateFormat(dateStr);

                if (isDateFormat) {
                    if (isDateExists(dateStr)) {
                        inputDate = LocalDate.parse(dateStr);
                        if (inputDate.isAfter(LocalDate.now())) {
                            JOptionPane.showMessageDialog(null, "date cannot be in the future");
                            isDateLessOrEqualNow = false;
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Date does not exist");
                        isDateExists = false;
                    }
                } else JOptionPane.showMessageDialog(null, "Format not correct");
            }

        } while (!isDateLessOrEqualNow || !isDateFormat || !isDateExists);

        return inputDate;

    }

    public static boolean isDateFormat(String dateStr) {
        boolean isDateFormat = true;
        if (dateStr.length() == 10) {
            for (int i = 0; i < dateStr.length(); i++) {
                boolean isUnDigit = (dateStr.charAt(i) >= '0' && dateStr.charAt(i) <= '9');
                if (i < 4 && !isUnDigit) isDateFormat = false;
                if (i == 4 && dateStr.charAt(i) != '-') isDateFormat = false;
                if (i > 4 && i < 7 && !isUnDigit) isDateFormat = false;
                if (i == 7 && dateStr.charAt(i) != '-') isDateFormat = false;
                if (i > 7 && i < 10 && !isUnDigit) isDateFormat = false;
            }
        }else isDateFormat = false;
        return isDateFormat;
    }

    public static LocalDate askDateGreaterOrEqualOtherDate(LocalDate otherDate, String msg) {
        LocalDate date;
        do {
            date = askDateLessOrEqualNow(msg);
            if (date==null) return null;
            if (date.isBefore(otherDate)) {
                JOptionPane.showMessageDialog(null, "date To cannot be before date From");
            }
        } while (date.isBefore(otherDate));
        return date;
    }

    private static int getDaysInMonth(int year, int month) {
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            case 2:
                if (Year.of(year).length() == 366) {
                    return 29;
                } else {
                    return 28;
                }
            default:
                return 0;
        }
    }

    public static boolean isDateExists(String dateStr) {
        String[] parts = dateStr.split("-");
        int year = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int day = Integer.parseInt(parts[2]);

        if (month < 1 || month > 12) {
            return false;
        }

        if (day < 1) {
            return false;
        }

        return day <= getDaysInMonth(year, month);
    }

    public static void showInterface(Runnable[] ac, String[] options, Supplier<String> report) {
        List<String> optionsList = new ArrayList<>(Arrays.asList(options));
        optionsList.add(0, "Exit");
        int select = 0;
        do {
            select = JOptionPane.showOptionDialog(
                    null,
                    report.get(),
                    "Ursol",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    optionsList.toArray(),
                    optionsList.get(0)
            );

            if (select > 0) ac[select - 1].run();

        } while (select > 0);
    }


}
