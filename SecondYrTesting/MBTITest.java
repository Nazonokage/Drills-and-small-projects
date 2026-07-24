package SecondYrTesting;

import java.util.Scanner;

//import javax.print.DocFlavor.READER;

class PersonalityTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Welcome to the Personality Test!");
        System.out.print("Please enter your name: ");
        String name = scanner.nextLine();
        //System.out.print("Please enter your birthday: ");
        EI ei = new EI();
        ei.askQuestions();
        
        SN sn = new SN();
        sn.askQuestions();
        
        FT ft = new FT();
        ft.askQuestions();
        
        PJ pj = new PJ();
        pj.askQuestions();
        
        // Calculate MBTI result
        String mbtiResult = calculateMBTIResult(ei, sn, ft, pj);
        
        // Output result and facts
        System.out.println(name + " is a " + mbtiResult);
        System.out.println(getMBTIFacts(mbtiResult));
        
        // Close the scanner after all questions have been asked
        scanner.close();
    }
    
    
    public static String calculateMBTIResult(EI ei, SN sn, FT ft, PJ pj) {
        // Calculate the most chosen value for each dimension
        char eiResult = (ei.getECount() > ei.getICount()) ? 'E' : 'I';
        char snResult = (sn.getSCount() > sn.getNCount()) ? 'S' : 'N';
        char ftResult = (ft.getFCount() > ft.getTCount()) ? 'F' : 'T';
        char pjResult = (pj.getPCount() > pj.getJCount()) ? 'P' : 'J';
        
        // Construct MBTI result
        return "" + eiResult + snResult + ftResult + pjResult;
    }
    
    public static String getMBTIFacts(String mbtiResult) {

        // Add facts about each MBTI type
        // You can define your own facts based on each type
        // This is just an example
        switch (mbtiResult) {
            case "ENTJ":
                return "ENTJs are natural leaders with a strong desire to achieve goals.";
            case "ESTP":
                return "Energetic, adaptable, and action-oriented individuals who thrive in dynamic environments and enjoy taking risks. They are pragmatic problem-solvers, enjoy exploring new experiences, and are skilled at thinking on their feet.";
            // Add cases for other MBTI types
            default:
                return "No facts available for this MBTI type.";
        }
    }
}

class Dimension {
    protected int eCount;
    protected int iCount;
    protected int sCount;
    protected int nCount;
    protected int fCount;
    protected int tCount;
    protected int pCount;
    protected int jCount;
    
    // Getters and setters for counts
    
    // Add methods to ask questions and update counts
}

class EI extends Dimension {
    private Scanner scanner = new Scanner(System.in);
    private String[] questions = {
        "Do you often feel energized after socializing with a large group of people?",
        "Do you enjoy initiating conversations with strangers?",
        "Do you prefer attending lively events like parties or concerts over quiet gatherings?",
        "Do you feel comfortable speaking up in group settings or meetings?",
        "Do you tend to think out loud, expressing your thoughts and ideas as you have them?",
        "Do you seek out new social experiences and enjoy meeting new people?",
        "Do you feel restless or bored when spending long periods of time alone?"
    };

    public void askQuestions() {
        System.out.println("Extroversion/Introversion:");
        for (String question : questions) {
            System.out.println(question);
            System.out.print("Enter 'true' if yes, 'false' if no: ");
            String answerStr = scanner.nextLine();
            boolean answer = Boolean.parseBoolean(answerStr.toLowerCase());
            if (answer) {
                eCount++;
            } else {
                iCount++;
            }
        }
    }

    public int getECount() {
        return eCount;
    }
    
    public int getICount() {
        return iCount;
    }
}


class SN extends Dimension {
    private Scanner scanner = new Scanner(System.in);
    private String[] questions = {
        "1 Do you tend to focus on concrete facts and details rather than abstract concepts?",
        "2 Are you often drawn to practical, hands-on activities rather than theoretical discussions?",
        "3 Do you prefer to rely on past experiences and proven methods when making decisions?",
        "4 Are you good at noticing and remembering specific details in your environment?",
        "5 Do you find it easier to focus on the present moment rather than thinking about future possibilities?",
        "6 Are you practical and realistic when setting goals and planning for the future?",
        "7 Do you prefer clear, step-by-step instructions when learning new tasks or skills?"
    };

    public void askQuestions() {
        System.out.println("Sensing/Intuition : ");
        for (String question : questions) {
            System.out.println(question);
            boolean answer = scanner.nextBoolean();
            if (answer) {
                sCount++;
            } else {
                nCount++;
            }
        }
    }

    public int getSCount() {
        return sCount;
    }
    
    public int getNCount() {
        return nCount;
    }
}

class FT extends Dimension {
    private Scanner scanner = new Scanner(System.in);
    private String[] questions = {
        "1.\tDo you prioritize considering the impact of decisions on people's emotions?",
        "2.\tAre you more likely to base decisions on personal values and beliefs?",
        "3.\tDo you prioritize maintaining harmony and avoiding conflict in relationships?",
        "4.\tWhen making decisions, do you prioritize logical analysis and objective criteria?",
        "5.\tAre you more inclined to prioritize fairness and justice in decision-making?",
        "6.\tDo you tend to prioritize efficiency and effectiveness in problem-solving?",
        "7.\tWhen giving feedback, do you tend to focus more on the impact on individuals' feelings?"
    };
    // Implement askQuestions() for Feeling/Thinking dimension
    public void askQuestions() {
        System.out.println("Feeling/Thinking:");
        for (String question : questions) {
            System.out.println(question);
            boolean answer = scanner.nextBoolean();
            if (answer) {
                fCount++;
            } else {
                tCount++;
            }
        }
    }
    public int getFCount(){
        return fCount;
    }
    public int getTCount(){
        return tCount;
    }
}

class PJ extends Dimension {
    private Scanner scanner = new Scanner(System.in);
    private String[] questions = {
        "1.\tDo you prefer having a detailed itinerary when planning vacations?",
        "2.\tDo you tend to make decisions quickly, based on set criteria and goals?",
        "3.\tIn group projects, do you prefer having a clear plan and timeline?",
        "4.\tWhen faced with a deadline, do you prefer working steadily towards it?",
        "5.\tDo you prefer structure and routine in your daily life?",
        "6.\tWhen faced with unexpected changes, do you tend to feel stressed?",
        "7.\tDo you prefer completing tasks as soon as possible?"
    };
    // Implement askQuestions() for Perceiving/Judging dimension
    public void askQuestions() {
        System.out.println("Judging/Perceiving:");
        for (String question : questions) {
            System.out.println(question);
            boolean answer = scanner.nextBoolean();
            if (answer) {
                jCount++;
            } else {
                pCount++;
            }
        }
    }
    public int getJCount(){
        return jCount;
    }
    public int getPCount(){
        return pCount;
    }
}
