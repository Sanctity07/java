public class Array {
    public static void main(String[] args) {
        // int[] anArray;
        // anArray = new int[5];

        // anArray[0] = 10;
        // anArray[1] = 20;
        // anArray[2] = 30;
        // anArray[3] = 40;
        // anArray[4] = 50;

        // for (int i = 0; i < anArray.length; i++) {
        //     System.out.println(anArray[i]);
        // }

        // String [][] names ={
        //     {"Mr.", "Mrs.","Ms."},
        //     {"Lucky", "Irase", "Yolla"}
        // };

        // System.out.println(names[0][1] + names[1][1]);

        // An array storing different ages
int ages[] = {20, 22, 18, 35, 48, 26, 87, 70};

float avg, sum = 0;

int length = ages.length;

for (int age : ages) {
  sum += age;
}

  avg = sum / length;
System.out.println("The average age is: " + avg);
System.out.println(ages[4]);
    }
}
