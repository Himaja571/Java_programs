import java.util.Scanner;

public class reverseastr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        StringBuilder sb = new StringBuilder(text);

        System.out.println(sb.reverse());

        sc.close();
    }
}