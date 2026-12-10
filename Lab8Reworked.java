public class Lab8Reworked {
    /**
     * Prints 5 stars
     */
    public void mathTable() {
        for (int i = 0; i < 5; i++) {
            int x = i;
            int y = x^2 + 1;
            System.out.printf("x: %d, y: %d",x,y);
            System.out.println();
        }
        System.out.println();
    }

    /**
     * prints the requested function
     * 
     * @param power the number of stars to print.
     */
    public void printStars(int power) {
        
    }
    
    public static void main(String[] args) {
        Lab8Reworked runner = new Lab8Reworked();
        runner.mathTable();
        runner.printStars(2);
    }
}

