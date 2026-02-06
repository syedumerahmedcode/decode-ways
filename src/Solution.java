public class Solution {

      public int numDecodings(String s) {
          /**
           * solved using dynamic programming
           * 
           */
          //edge case scenario
            if (s.charAt(0) == '0'){
            return 0;
        }
          int one = 1;
          int two = 1;
          for (int i = 1; i < s.length(); i++) {
              int current = 0;

              if (s.charAt(i) != '0') {
                  current = one;
              }
              int value = Integer.parseInt(s.substring(i - 1, i + 1));
              if (value >= 10 && value <= 26) {
                  current = current + two;
              }
              two = one;
              one = current;
          }
          //Ideally, we should return current but since cuirrent is initialized within the loop, 
        // we return one as one has the value of current
          return one;


    }

}
