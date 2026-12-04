package Lab01;

import java.util.Scanner;

public class DaysOfMonth {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int month = -1;
        int year = -1;

        // Nhập và kiểm tra tháng hợp lệ
        while (month == -1) {
            System.out.print("Enter month (e.g., January, Jan., Jan, or 1): ");
            String monthInput = scanner.nextLine().trim();
            month = parseMonth(monthInput);
            if (month == -1) {
                System.out.println("Invalid month! Please try again.");
            }
        }

        // Nhập và kiểm tra năm hợp lệ (số nguyên không âm, đầy đủ chữ số)
        while (year == -1) {
            System.out.print("Enter year (non-negative integer, e.g., 1999): ");
            String yearInput = scanner.nextLine().trim();
            if (yearInput.matches("\\d+")) {
                year = Integer.parseInt(yearInput);
            } else {
                System.out.println("Invalid year! Please enter a non-negative integer.");
            }
        }

        int days = getDaysInMonth(month, year);
        System.out.println("Number of days: " + days);
        scanner.close();
    }

    private static int parseMonth(String input) {
        switch (input) {
            case "January":   case "Jan.": case "Jan": case "1":  return 1;
            case "February":  case "Feb.": case "Feb": case "2":  return 2;
            case "March":     case "Mar.": case "Mar": case "3":  return 3;
            case "April":     case "Apr.": case "Apr": case "4":  return 4;
            case "May":                                case "5":  return 5;
            case "June":                   case "Jun": case "6":  return 6;
            case "July":                   case "Jul": case "7":  return 7;
            case "August":    case "Aug.": case "Aug": case "8":  return 8;
            case "September": case "Sept.":case "Sep": case "9":  return 9;
            case "October":   case "Oct.": case "Oct": case "10": return 10;
            case "November":  case "Nov.": case "Nov": case "11": return 11;
            case "December":  case "Dec.": case "Dec": case "12": return 12;
            default: return -1;
        }
    }

    private static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    private static int getDaysInMonth(int month, int year) {
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return isLeapYear(year) ? 29 : 28;
            default:
                return -1;
        }
    }
}