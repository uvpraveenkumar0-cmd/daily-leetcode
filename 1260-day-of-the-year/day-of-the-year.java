// class Solution {
//     public int dayOfYear(String date) {
//         int year = Integer.parseInt(date.substring(0, 4));
//         int month = Integer.parseInt(date.substring(5, 7));
//         int day = Integer.parseInt(date.substring(8, 10));

//         int daysBeforeMonth = switch (month) {
//             case 1  -> 0;
//             case 2  -> 31;
//             case 3  -> 59;
//             case 4  -> 90;
//             case 5  -> 120;
//             case 6  -> 151;
//             case 7  -> 181;
//             case 8  -> 212;
//             case 9  -> 243;
//             case 10 -> 273;
//             case 11 -> 304;
//             case 12 -> 334;
//             default -> 0;
//         };

//         int totalDays = daysBeforeMonth + day;
//         if (month > 2 && isLeapYear(year)) {
//             totalDays++;
//         }

//         return totalDays;
//     }

//     private boolean isLeapYear(int year) {
//         return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
//     }
// }


// class Solution {
//     private static final int[] DAYS = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

//     public int dayOfYear(String date) {
//         int year = Integer.parseInt(date.substring(0, 4));
//         int month = Integer.parseInt(date.substring(5, 7));
//         int day = Integer.parseInt(date.substring(8, 10));

//         return countDays(year, month, day);
//     }

//     private int countDays(int year, int month, int day) {
//         // Base case: January has no preceding months
//         if (month == 1) {
//             return day;
//         }

//         // Days in the previous month (month - 1 is 1-indexed, so index is month - 2)
//         int prevMonthDays = DAYS[month - 2];
//         if (month - 1 == 2 && isLeapYear(year)) {
//             prevMonthDays = 29;
//         }

//         return prevMonthDays + countDays(year, month - 1, day);
//     }

//     private boolean isLeapYear(int year) {
//         return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
//     }
// }


 class Solution {
    public int dayOfYear(String date) {
        int year = Integer.parseInt(date.substring(0, 4));
        int month = Integer.parseInt(date.substring(5, 7));
        int day = Integer.parseInt(date.substring(8, 10));
        
        int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        
        if (month > 2 && ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)) {
            days[1] = 29;
        }
        
        int result = 0;
        for (int i = 0; i < month - 1; i++) {
            result += days[i];
        }
        
        return result + day;
    }
}

