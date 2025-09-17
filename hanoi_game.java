import java.util.Stack;
import java.util.Scanner;

public class TowerOfHanoi {
    private Stack<Integer> towerA;
    private Stack<Integer> towerB;
    private Stack<Integer> towerC;
    private int numDisks;
    private int moveCount;
    
    public TowerOfHanoi(int disks) {
        this.numDisks = disks;
        this.moveCount = 0;
        
        // Initialize towers
        towerA = new Stack<>();
        towerB = new Stack<>();
        towerC = new Stack<>();
        
        // Place all disks on tower A (largest to smallest)
        for (int i = disks; i >= 1; i--) {
            towerA.push(i);
        }
    }
    
    public void displayTowers() {
        System.out.println("\n=== Tower of Hanoi ===");
        System.out.println("Move #" + moveCount);
        System.out.println("A: " + towerA);
        System.out.println("B: " + towerB);
        System.out.println("C: " + towerC);
        System.out.println("======================");
    }
    
    public boolean makeMove(char from, char to) {
        Stack<Integer> fromTower = getTower(from);
        Stack<Integer> toTower = getTower(to);
        
        if (fromTower == null || toTower == null) {
            System.out.println("Invalid tower! Use A, B, or C.");
            return false;
        }
        
        if (fromTower.isEmpty()) {
            System.out.println("Cannot move from empty tower " + from);
            return false;
        }
        
        int diskToMove = fromTower.peek();
        
        if (!toTower.isEmpty() && toTower.peek() < diskToMove) {
            System.out.println("Cannot place larger disk on smaller disk!");
            return false;
        }
        
        // Make the move
        int disk = fromTower.pop();
        toTower.push(disk);
        moveCount++;
        
        System.out.println("Moved disk " + disk + " from " + from + " to " + to);
        return true;
    }
    
    private Stack<Integer> getTower(char tower) {
        switch (Character.toUpperCase(tower)) {
            case 'A': return towerA;
            case 'B': return towerB;
            case 'C': return towerC;
            default: return null;
        }
    }
    
    public boolean isGameWon() {
        return towerC.size() == numDisks;
    }
    
    public void playGame() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Welcome to Tower of Hanoi!");
        System.out.println("Goal: Move all disks from tower A to tower C");
        System.out.println("Rules: Only move one disk at a time, never place a larger disk on a smaller one");
        System.out.println("Commands: Enter moves as 'AB' (move from A to B), or 'quit' to exit\n");
        
        displayTowers();
        
        while (!isGameWon()) {
            System.out.print("Enter your move (from-to, e.g., 'AB'): ");
            String input = scanner.nextLine().trim().toUpperCase();
            
            if (input.equals("QUIT")) {
                System.out.println("Thanks for playing!");
                break;
            }
            
            if (input.length() != 2) {
                System.out.println("Invalid input! Enter two letters (e.g., 'AB')");
                continue;
            }
            
            char from = input.charAt(0);
            char to = input.charAt(1);
            
            if (makeMove(from, to)) {
                displayTowers();
                
                if (isGameWon()) {
                    System.out.println("\n🎉 Congratulations! You solved the Tower of Hanoi in " + moveCount + " moves!");
                    System.out.println("Minimum possible moves for " + numDisks + " disks: " + (Math.pow(2, numDisks) - 1));
                }
            }
        }
        
        scanner.close();
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter number of disks (3-8 recommended): ");
        int disks = scanner.nextInt();
        
        if (disks < 1) {
            System.out.println("Number of disks must be at least 1!");
            return;
        }
        
        TowerOfHanoi game = new TowerOfHanoi(disks);
        game.playGame();
        
        scanner.close();
    }
}