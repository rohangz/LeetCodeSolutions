package problems;

public class Problem7ReverseInteger {

    private Result getReverse(int x) {
        StringBuilder reversed = new StringBuilder();
        int temp = x;
        int digitCount = 0;
        while (temp != 0) {
            int r = Math.abs(temp % 10);
            temp = temp / 10;
            reversed.append(r);
            digitCount++;
        }
        Result result = new Result();
        result.digitCount = digitCount;
        result.reversed = (x < 0) ? Integer.parseInt("-" + reversed.toString()) : Integer.parseInt(reversed.toString());
        return result;
    }


    public int reverse(int x) {
        try {
            Result r1 = getReverse(x);
            int reReversed = r1.reReverse();
            if (reReversed == x) {
                return r1.reversed;
            }
        } catch (NumberFormatException e) {
            return 0;
        }
        return 0;
    }

    private static class Result {
        int reversed;
        int digitCount;

        public int reReverse() {

            StringBuilder reReversed = new StringBuilder();
            int temp = reversed;
            int curDigiCount = 0;
            while (temp != 0) {
                int r = Math.abs(temp % 10);
                temp = temp / 10;
                reReversed.append(r);
                curDigiCount++;
            }
            while(curDigiCount < digitCount) {
                reReversed.append("0");
                curDigiCount++;
            }
            return  (this.reversed < 0) ? Integer.parseInt("-" + reReversed.toString()) : Integer.parseInt(reReversed.toString());
        }
    }
}
