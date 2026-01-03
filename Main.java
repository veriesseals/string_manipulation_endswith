public class Main {
    public static void main(String[] args){

        // Next, check if a String ends with another String by employing the method endsWith(String suffix). Review the code and then select Run to view the output. 

        // Create a String
        String testString = "This is a test";

        // Check if the string starts with a specific prefix using endsWith() method

    	boolean result1 = testString.endsWith("test"); // true
    	boolean result2 = testString.endsWith("This"); // false


        // Print the results
        System.out.println("testString.endsWith(\"test\") : " + "The test result is: " + testString.endsWith("test") + " there for the result is: " + result1);

        System.out.println("testString.endsWith(\"This\") : " + "The test result is: " + testString.endsWith("This") + " there for the result is: " + result2);
    }
}
