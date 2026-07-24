package SecondYrTesting;
import java.util.*;;
// A class for Extroverted/Introverted dimension
class EI {
    // A field to store the score
    private int score;
  
    // A constructor that initializes the score to zero
    public EI() {
      score = 0;
    }
  
    // A method to update the score based on the answer
    public void updateScore(String answer) {
      // If the answer is true, increase the score by 1
      if (answer.equalsIgnoreCase("T")) {
        score++;
      }
      // If the answer is false, decrease the score by 1
      else if (answer.equalsIgnoreCase("F")) {
        score--;
      }
    }
  
    // A method to get the result based on the score
    public String getResult() {
      // If the score is positive, the result is E
      if (score > 0) {
        return "E";
      }
      // If the score is negative, the result is I
      else if (score < 0) {
        return "I";
      }
      // If the score is zero, the result is X
      else {
        return "X";
      }
    }
  }
  
  // A main class that runs the MBTI test
  class MBTITest {
    public static void main(String[] args) {
      // Create an object of Scanner class to get user input
      Scanner sc = new Scanner(System.in);
  
      // Create an object of EI class
      EI ei = new EI();
  
      // Declare an array of questions for EI dimension
      String[] eiQuestions = {
        "You enjoy meeting new people and making friends. (True/False)",
        "You prefer to work alone rather than in a team. (True/False)",
        "You often feel energized after socializing with others. (True/False)",
        "You like to plan your activities ahead of time and stick to a schedule. (True/False)",
        "You tend to express your thoughts and feelings openly. (True/False)",
        "You enjoy trying new things and taking risks. (True/False)",
        "You often need some time alone to recharge and relax. (True/False)"
      };
  
      // Loop through the EI questions and get the user input
      for (int i = 0; i < eiQuestions.length; i++) {
        // Print the question
        System.out.println((i + 1) + ". " + eiQuestions[i]);
  
        // Get the user input
        String input = sc.nextLine();
  
        // Validate the input
        while (!input.equalsIgnoreCase("T") && !input.equalsIgnoreCase("F")) {
          // Print an error message
          System.out.println("Invalid input. Please enter T or F.");
  
          // Get the user input again
          input = sc.nextLine();
        }
  
        // Update the EI score based on the input
        ei.updateScore(input);
      }
  
      // Get the EI result
      String eiResult = ei.getResult();
  
      // Print the EI result
      System.out.println("Your EI type is: " + eiResult);
  
      // TODO: Add the other dimensions (SN, FT, JP) and their questions here
      // You can create separate classes for each dimension and follow the same logic as EI class
      // You can also create separate arrays for each dimension's questions and loop through them
      // You can update the scores and get the results for each dimension accordingly
      // You can print the final result as a combination of all four dimensions
  
      // Close the scanner
      sc.close();
    }
  }
  