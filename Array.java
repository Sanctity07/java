public class Array {
    public static void main(String[] args) {
        int[] anArray;
        anArray = new int[5];

        anArray[0] = 10;
        anArray[1] = 20;
        anArray[2] = 30;
        anArray[3] = 40;
        anArray[4] = 50;

        for (int i = 0; i < anArray.length; i++) {
            System.out.println(anArray[i]);
        }

        String [][] names ={
            {"Mr.", "Mrs.","Ms."},
            {"Lucky", "Irase", "Yolla"}
        };

        System.out.println(names[0][1] + names[1][1]);
    }
}
