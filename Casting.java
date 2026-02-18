public class Casting {
    public static void main(String[] args) {
       int maxScore = 600;

       int userScore = 450;

       double percentage = (double) userScore / maxScore * 100;
       System.out.println("User's Percentage: " + percentage + "%");
    }
}
