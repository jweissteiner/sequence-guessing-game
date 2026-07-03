import java.util.Arrays;
import java.util.ArrayList;
import java.util.Random;

public class Actions {
    public boolean gameRunning = true;
    public int attemptsLeft = 20;
    public ArrayList<String> inputList;

    public String[] commands = {"/exit", "/restart", "/show", "/commands", "/history", "/predefine"};
    public ArrayList<String> commandList = new ArrayList<>(Arrays.asList(commands));

    private final Character[] chars = {'a', 'b', 'c', 'd'};
    private final ArrayList<Character> allowedChars = new ArrayList<>(Arrays.asList(chars));

    private final ArrayList<Character> guessList = new ArrayList<>(4);
    private final ArrayList<String> guessHistory = new ArrayList<>(20);

    Random random = new Random();
    ArrayList<Character> sequence = new ArrayList<>(4);

    // 1) User Input

    public void splitInput(String userInput) {
        String[] inputs = userInput.split(" ");
        inputList = new ArrayList<>(Arrays.asList(inputs));
    }

    public void splitGuess(String userInput) {
        guessList.clear();
        for(int i = 0; i < userInput.length(); i++) {
            char c = userInput.charAt(i);
            guessList.add(c);
        }
    }

    public void manageGuess(String guess) {
        splitGuess(guess);
        int validLetters = 0;
        int foundSolution = 0;

        for(int i = 0; i < 4; i++) {
            if(allowedChars.contains(guessList.get(i)) && guessList.size() == 4) {
                validLetters++;
            }
        }

        if(validLetters == 4) {
            for(int i = 0; i < 4; i++) {
                if(guessList.get(i).equals(sequence.get(i))) {
                    System.out.print(guessList.get(i));
                    foundSolution++;
                } else {
                    System.out.print("-");
                }
            }
            guessHistory.add(guess);
        } else {
            System.out.print("SEQUENCE CONSISTS OF 4 CHARACTERS [a-b].");
            attemptsLeft++;
        }
        System.out.println();

        if(foundSolution == 4) {
            System.out.println("YOU FOUND THE SEQUENCE, IT WAS \"" + guessHistory.getLast() + "\"");
        }
    }

    // 2) Attempts

    public int getAttempts() {
        return attemptsLeft;
    }

    public void updateAttempts() {
        attemptsLeft--;
    }

    public void resetAttempts() {
        attemptsLeft = 20;
    }

    // 3) Managing Sequence

    public void generateSequence() {
        sequence.clear();
        for(int i = 0; i < 4; i++) {
            int num = random.nextInt(97, 101);
            sequence.add((char) num);
        }
    }

    public String getSolution() {
        return sequence.toString();
    }

    public void preDefine(String userInput) {
        splitGuess(userInput);
        sequence.clear();

        for(int i = 0; i < 4; i++) {
            if(allowedChars.contains(guessList.get(i))) {
                sequence.add(guessList.get(i));
            } else {
                System.out.println("SEQUENCE MUST CONSIST OF 4 CHARACTERS [a-d]");
                sequence.clear();
                break;
            }
        }
    }

    // 4) Commands
    public void showSolution() {
        if(!sequence.isEmpty()) {
            System.out.println("SOLUTION --> " + getSolution());
            System.out.println("TYPE \"/restart\" or \"/exit\" TO PROCEED.");
            attemptsLeft++;
        } else {
            System.out.println("SOLUTION --> ['no sequence predefined/generated'], \"/commands\" FOR MORE INFORMATION.");
        }
    }

    public void getCommandList() {
        System.out.println("AVAILABLE COMMANDS --> " + commandList.toString());
    }

    public void exitGame() {
        System.out.print("Terminating Game...");
        System.exit(0);
    }

    public void restartGame() {
        System.out.println("Restarting...");
        generateSequence();
        resetAttempts();
        resetHistory();
        gameRunning = false;
    }

    public void getHistory() {
        attemptsLeft++;
        int size = guessHistory.size();
        if(!guessHistory.isEmpty()) {
            System.out.println("HISTORY:");
            for(int i = 0; i < size; i++) {
                System.out.println("\t" + (i + 1) + "# -> " + guessHistory.get(i));
            }
        } else {
            System.out.println("HISTORY IS EMPTY!");
        }
    }

    public void resetHistory() {
        guessHistory.clear();
    }
}
