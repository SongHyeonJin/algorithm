import java.util.*;

class Solution {
    public String solution(int n, int t, int m, String[] timetable) {
        int[] crewTimes = new int[timetable.length];
        for (int i = 0; i < timetable.length; i++) {
            crewTimes[i] = toMinutes(timetable[i]);
        }
        Arrays.sort(crewTimes);

        int idx = 0;
        int startTime = 9 * 60;
        int answerMinutes = 0;

        for (int i = 0; i < n; i++) {
            int busTime = startTime + i * t;
            int boarded = 0;
            int lastBoardedTime = 0;

            while (idx < crewTimes.length && crewTimes[idx] <= busTime && boarded < m) {
                lastBoardedTime = crewTimes[idx];
                idx++;
                boarded++;
            }
            
            if (i == n - 1) {
                if (boarded < m) {
                    answerMinutes = busTime;
                } else {
                    answerMinutes = lastBoardedTime - 1;
                }
            }
        }

        return toTimeString(answerMinutes);
    }

    private int toMinutes(String hhmm) {
        int hour = Integer.parseInt(hhmm.substring(0, 2));
        int minute = Integer.parseInt(hhmm.substring(3, 5));
        return hour * 60 + minute;
    }

    private String toTimeString(int totalMinutes) {
        int hour = totalMinutes / 60;
        int minute = totalMinutes % 60;
        return String.format("%02d:%02d", hour, minute);
    }
}