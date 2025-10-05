import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String [] questions = { "What does CPU stand for?",
                                "Which device is used to input text into a computer?",
                                "Which of the following is an example of an operating system?",
                                "What does RAM stand for?",
                                "What is the function of a hard drive?" };

        String [][] options = {  {"1.Computer Personal Unit", "2.Central Power Utility", "3.Central Processing Unit"},
                                {"1.Keyboard", "2.Monitor", "3.Printer"},
                                {"1.Google Chrome", "2.Windows 10", "3.Microsoft Word"},
                                {"1.Readable Application Memory", "2.Random Access Memory", "3.Ready Access Mode"},
                                {"1.To store data and files", "2.To display images", "3.To type text"}};

        int  [] answers = {3, 1, 2, 2, 1};
        int score = 0;
        int guess;

        Scanner scanner = new Scanner(System.in);

        System.out.println("************************");
        System.out.println("Welcome to The Quiz Game");
        System.out.println("************************\n");

        for(int i = 0; i < questions.length; i++){
            System.out.println(questions[i]);

            for(String option: options[i]){
                System.out.println(option);
            }

            System.out.print("Enter You Answer: ");
            guess = scanner.nextInt();

            if(guess == answers[i]){
                System.out.println("**************");
                System.out.println("Answer Correct");
                System.out.println("**************\n");
                score++;

            }
            else {
                System.out.println("************");
                System.out.println("Answer Wrong");
                System.out.println("************\n");
            }
        }
        System.out.println("Your Final Score "+score+"/"+questions.length);


    }
}