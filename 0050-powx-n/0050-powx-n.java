class Solution {
    public double myPow(double x, int n) {
         long power = n;      // use long to safely handle Integer.MIN_VALUE
        boolean negative = false;

        if (power < 0) {
            negative = true;
            power = -power;
        }
         double result = 1;
         while (power>0){ 
         if((power & 1)==1){
            result*=x;
         }
         x*=x;
         power>>=1;
         }

        if (negative) {
            result = 1 / result;
        }

        return result;
    }
}