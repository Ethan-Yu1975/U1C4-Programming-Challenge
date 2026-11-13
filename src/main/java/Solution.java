public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public boolean endsLy(String x) {
        if (x.contains("ly"))
        return true;
        else
        return false;
    }

    public String conCat(String s1, String s2) {
        int x = s1.length();
        int y = s2.length();
        if(s1.equals("")||s2.equals("")) {
        return  s1 + s2;
         
        }
        if (s1.substring(x-1).equals(s2.substring(0,1))) {
        return s1.substring(0,x) + s2.substring(1,y);
        }
        else 
        {
        return s1 + s2;
        }
    }

    public String withoutX(String s1) {
        int y = s1.length();
        if (s1.substring(0,1).equals("x") && s1.substring(y-1).equals("x")) {
        return (s1.substring(1,y-1));
        }
        else if 
        (s1.substring(0,1).equals("x")) {
         return (s1.substring(1,y));
        }
        else if 
        (s1.substring(y-1).equals("x"))
        {
        return (s1.substring(0,y-1));
        }
        else 
        {
        return s1;
        }
    }   
        
    

    public String fizzString(String s1) {
        int x = s1.length();
        if(s1.substring(0,1).equals("f") && s1.substring(x-1).equals("b")) {
            return ("FizzBuzz");
        }
        else if 
        (s1.substring(0,1).equals("f")) {
            return "Fizz";
        }
        else if 
        (s1.substring(x-1).equals("b")) {
        return "Buzz";
        }
        else 
        {    
        return s1;
        }
    }

    public String fizzString2(int x) {
        if(x % 3 == 0 && x % 5 == 0) {
        return "FizzBuzz!";
        }
        else if 
        (x % 3 == 0) {
        return ("Fizz!");
        }
        else if 
        (x % 5 == 0) {
        return ("Buzz!");
        }
        else {
        return x + "!";
        }
    }

}
