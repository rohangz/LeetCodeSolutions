package problems;

import java.util.*;

public class Problem647PalindromicSubstrings {

    private int countPali(String s, int i, int j) {
        int count=0;
        while(i>=0 && j<s.length() && s.charAt(i)==s.charAt(j)) {
            count++;
            i--;
            j++;
        }
        return count;
    }
    public int countSubstrings(String s) {
        int count=0;
        for(int i=0;i<s.length();i++) {
            count=count+countPali(s, i, i);
            count=count+countPali(s, i, i+1);
        }
        return count;
    }

    // Problem 853: Car Fleet
    private int [][]getFleets(int []position, int []speed) {
        int [][]result = new int[position.length][2];
        for (int i=0;i<position.length;i++) {
            result[i][0]=position[i];
            result[i][1]=speed[i];
        }
         Comparator<int []> comparator = new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return o1[0]-o2[0];
            }
        };
        Arrays.sort(result, comparator);
        return result;
    }

    private float time(int target, int position, int speed) {
        return ((target-position)*1.0f)/speed;
    }

    public int carFleet(int target, int[] position, int[] speed) {
        Stack<int []> stack = new Stack<>();
        int [][]sortedFleets=getFleets(position, speed);
        for(int []f : sortedFleets) {
           while(!stack.isEmpty() && time(target, stack.peek()[0], stack.peek()[1])-time(target, f[0],f[1])<=0) {
                stack.pop();
            }
            stack.push(f);
        }
        return stack.size();
    }

    // Problem 150: Evaluate Reverse Polish Notation
    private boolean isOperator(String token) {
        return Objects.equals(token, "+") || Objects.equals(token, "-") || Objects.equals(token, "*") || Objects.equals(token, "/");
    }

    private int operate(int first, int second, String token) {
        switch(token) {
            case "+":
                return first + second;
            case "-":
                return first - second;
            case "*":
                return first * second;
            default:
                return first/second;
        }
    }

    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        stack.push(Integer.parseInt(tokens[0]));
        for (int i=1;i<tokens.length;i++) {
            if (!isOperator(tokens[i])) {
                stack.push(Integer.parseInt(tokens[i]));
            } else {
                int second = stack.pop();
                int first = stack.pop();
                stack.push(operate(first, second, tokens[i]));
            }
        }
        return stack.peek();
    }

}
