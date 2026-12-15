package assignment14dec;

public class MulOfarraymain {

    public static void main(String[] args) {
        int a[][] = new int[3][3];
        int b[][] = new int[3][3];
        int c[][] = new int[3][3];
        MulOfarray obj = new MulOfarray();
        
        System.out.println("Enter First Matrix");
        obj.acceptData(a);
        System.out.println("Enter Second Matrix");
        obj.acceptData(b);
        System.out.println("First Matrix");
        obj.ShowData(a);
        System.out.println("Second Matrix");
        obj.ShowData(b);
        obj.mulArray(a, b, c);
        System.out.println("Multiplication Result");
        obj.ShowData(c);
    }
}
