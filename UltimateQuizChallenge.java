import java.util.*;

// Question class
class Question {
    private String question;
    private String[] options;
    private int correctAnswer;

    public Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public void displayQuestion() {
        System.out.println("\n" + question);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }

    public boolean checkAnswer(int answer) {
        return answer == correctAnswer;
    }
}

// Main class
public class UltimateQuizChallenge {
    private static Scanner scanner = new Scanner(System.in);
    private static Map<String, List<Question>> categories = new LinkedHashMap<>();

    public static void main(String[] args) {
        loadQuestions();
        System.out.println("Welcome to the Ultimate Quiz Challenge!");

        boolean playAgain = true;
        while (playAgain) {
            System.out.println("\nAvailable Categories:");
            int index = 1;
            for (String category : categories.keySet()) {
                System.out.println(index + ". " + category);
                index++;
            }

            System.out.print("Select a category (1-" + categories.size() + "): ");
            int choice = getIntInput(1, categories.size());
            String selectedCategory = (String) categories.keySet().toArray()[choice - 1];

            playQuiz(categories.get(selectedCategory));

            System.out.print("\nDo you want to play again? (yes/no): ");
            playAgain = scanner.next().equalsIgnoreCase("yes");
        }

        System.out.println("Thank you for playing Ultimate Quiz Challenge!");
    }

    private static void loadQuestions() {
        // Hardcoded questions
        List<Question> science = new ArrayList<>();
        science.add(new Question("What is the chemical symbol for water?",
                new String[]{"O2", "H2O", "CO2", "HO"}, 2));
        science.add(new Question("Which planet is known as the Red Planet?",
                new String[]{"Earth", "Mars", "Jupiter", "Venus"}, 2));

        List<Question> technology = new ArrayList<>();
        technology.add(new Question("Which language is used for Android development?",
                new String[]{"Java", "Python", "C#", "Ruby"}, 1));
        technology.add(new Question("What does CPU stand for?",
                new String[]{"Central Processing Unit", "Computer Personal Unit", "Central Print Unit", "Control Processing Unit"}, 1));

        List<Question> generalKnowledge = new ArrayList<>();
        generalKnowledge.add(new Question("Who wrote 'Romeo and Juliet'?",
                new String[]{"Charles Dickens", "William Shakespeare", "Leo Tolstoy", "Mark Twain"}, 2));
        generalKnowledge.add(new Question("The Great Wall of China is approximately how long?",
                new String[]{"5,500 miles", "2,000 miles", "10,000 miles", "1,000 miles"}, 1));

        categories.put("Science", science);
        categories.put("Technology", technology);
        categories.put("General Knowledge", generalKnowledge);
    }

    private static void playQuiz(List<Question> questions) {
        int score = 0;

        for (Question q : questions) {
            q.displayQuestion();
            System.out.print("Enter your answer (1-4): ");
            int answer = getIntInput(1, 4);
            if (q.checkAnswer(answer)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Try the next question.");
            }
        }

        System.out.println("\nYour score: " + score + " out of " + questions.size());
        if (score == questions.size()) {
            System.out.println("Excellent! You got all correct!");
        } else if (score >= questions.size() / 2) {
            System.out.println("Good job! Keep practicing!");
        } else {
            System.out.println("Better luck next time!");
        }
    }

    private static int getIntInput(int min, int max) {
        int input = -1;
        while (true) {
            try {
                input = Integer.parseInt(scanner.next());
                if (input >= min && input <= max) break;
                else System.out.print("Please enter a valid number (" + min + "-" + max + "): ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a number: ");
            }
        }
        return input;
    }
}
