class Solution {

    public int minimumTimeRequired(int[] jobs, int k) {
        Arrays.sort(jobs);
        reverse(jobs);

        int minTime = jobs[0];
        int maxTime = 0;
        for (int job : jobs) {
            maxTime += job;
        }

        while (minTime < maxTime) {
            int guess = minTime + (maxTime - minTime) / 2;
            if (canAssign(jobs, new int[k], 0, guess)) {
                maxTime = guess;
            } else {
                minTime = guess + 1;
            }
        }

        return minTime;
    }

    private boolean canAssign(int[] jobs, int[] loads, int index, int maxTime) {
        if (index == jobs.length) {
            return true;
        }

        int job = jobs[index];
        for (int i = 0; i < loads.length; i++) {
            if (loads[i] + job <= maxTime) {
                loads[i] += job;
                if (canAssign(jobs, loads, index + 1, maxTime)) {
                    return true;
                }
                loads[i] -= job;
            }

            if (loads[i] == 0) {
                break;
            }
        }

        return false;
    }

    private void reverse(int[] arr) {
        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
}