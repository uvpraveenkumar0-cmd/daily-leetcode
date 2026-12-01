class Solution {
    public int dayOfYear(String date) {
        int year = Integer.parseInt(date.substring(0, 4));
        int month = Integer.parseInt(date.substring(5, 7));
        int day = Integer.parseInt(date.substring(8, 10));

        int daysBeforeMonth = switch (month) {
            case 1  -> 0;
            case 2  -> 31;
            case 3  -> 59;
            case 4  -> 90;
            case 5  -> 120;
            case 6  -> 151;
            case 7  -> 181;
            case 8  -> 212;
            case 9  -> 243;
            case 10 -> 273;
            case 11 -> 304;
            case 12 -> 334;
            default -> 0;
        };

        int totalDays = daysBeforeMonth + day;
        if (month > 2 && isLeapYear(year)) {
            totalDays++;
        }

        return totalDays;
    }

    private boolean isLeapYear(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }
}