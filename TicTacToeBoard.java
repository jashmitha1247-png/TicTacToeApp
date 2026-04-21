public class TicTacToeBoard {

    // 🔹 Utility method to convert slot to row and column
    static void convertSlot(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;

        System.out.println("Row: " + row);
        System.out.println("Column: " + col);
    }

    public static void main(String[] args) {
        int slot = 5; // You can change this value or take user input

        // 🔹 Validate input
        if (slot < 1 || slot > 9) {
            System.out.println("Invalid slot! Enter a number between 1 and 9.");
        } else {
            convertSlot(slot);
        }
    }
}