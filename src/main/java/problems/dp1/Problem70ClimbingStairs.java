package problems.dp1;

public class Problem70ClimbingStairs {
    //n1=1, n2=2 
    //n=4
    //i=3 (n1+n2)=3, n2=
    public int climbStairs(int n) {
        if (n<3) {
            return n;
        }
        int n1=1;
        int n2=2;
        for(int i=3;i<=n;i++) {
           int result=n1+n2;
           n1=n2;
           n2=result;
        }
        return n2;
    }
}
