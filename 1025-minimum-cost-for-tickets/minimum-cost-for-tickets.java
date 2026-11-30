class Solution {

    public int mincostTickets(int[] days, int[] costs) {
        int totalDays = days.length;
        int[] totalCostFrom = new int[totalDays + 1];

        int nextDayAfterWeek = totalDays;
        int nextDayAfterMonth = totalDays;

        for (int index = totalDays - 1; index >= 0; index--) {
            int weekEnd = days[index] + 7;
            while (nextDayAfterWeek > index && days[nextDayAfterWeek - 1] >= weekEnd) {
                nextDayAfterWeek--;
            }

            int monthEnd = days[index] + 30;
            while (nextDayAfterMonth > index && days[nextDayAfterMonth - 1] >= monthEnd) {
                nextDayAfterMonth--;
            }

            int dayCost = costs[0] + totalCostFrom[index + 1];
            int weekCost = costs[1] + totalCostFrom[nextDayAfterWeek];
            int monthCost = costs[2] + totalCostFrom[nextDayAfterMonth];

            totalCostFrom[index] = Math.min(dayCost, Math.min(weekCost, monthCost));
        }

        return totalCostFrom[0];
    }
}