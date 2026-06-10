package DSA;

public class ArrayCreation {
    static void main() {
        //int[] num = {10,20, 30, 40, 50};// Direct Creation
        //System.out.println(num[3]);// accessing element
        int[] num = new int[5];// create first then assign
        num[0] = 10;
        num[1] = 20;
        num[2] = 30;
        num[3] = 40;
        num[4] = 50;
        System.out.println(num[3]);

    }
}
