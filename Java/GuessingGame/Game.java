import java.util.Scanner;

public class Game {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Actions action = new Actions();
        boolean running = action.gameRunning;

        String userInput;
        action.generateSequence();

        while(running) {
            System.out.println("|| GUESSING GAME ||");
            System.out.println("SEQUENCE GENERATED...");
            action.getCommandList();

            while(action.getAttempts() > 0) {
                System.out.print(action.getAttempts() + "# > ");

                userInput = scan.nextLine();
                action.splitInput(userInput);

                if(action.inputList.size() == 1) { // managing 'one-element' inputs
                    if(action.inputList.getFirst().equals("/exit")) {
                        action.exitGame();
                    } else if(action.inputList.getFirst().equals("/restart")) {
                        action.restartGame();
                        break;
                    } else if(action.inputList.getFirst().equals("/show")) {
                        action.showSolution();
                    } else if(action.inputList.getFirst().equals("/history")) {
                        action.getHistory();
                    } else if(action.inputList.getFirst().equals("/commands")) {
                        action.getCommandList();
                    } else {
                        action.manageGuess(action.inputList.getFirst());
                    }
                } else if(action.inputList.size() == 2) { // managing 'two-element' inputs
                    if(action.inputList.getFirst().equals("/predefine")) {
                        action.preDefine(action.inputList.get(1));
                    }
                } else {
                    System.out.println("INVALID INPUT.");
                    action.attemptsLeft++;
                }
                action.updateAttempts();
            }
        }
    }
}
