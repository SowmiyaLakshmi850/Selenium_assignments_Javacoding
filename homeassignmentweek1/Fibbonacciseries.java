package homeassignmentweek1;

public class Fibbonacciseries {

    public static void main(String[] args) {
        int a = 0;
        int b = 1;
        int c;

        // Loop to print within the range
        for (int i = 0; i < 8; i++) {
            System.out.print(a + " "); 
            c = a + b; 
            a = b;     
            b = c;      
        }
    }
}
