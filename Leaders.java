import java.util.Scanner;




public class Leaders{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt(); //cows
        scanner.nextLine();
        String cowBreed = scanner.nextLine(); //GHHG
        String[] array = new String[N];
        int[] list = new int[N];
        for(int i = 0;i < N;i++){
            list[i] = scanner.nextInt();
            System.out.println(list[i]);
            //reads the list of cows
        }
        //matching logic
    }
}