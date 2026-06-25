import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nhap vao so nguyen 3 chu so: ");
        int number = Integer.parseInt(input.nextLine());

        if (number < 100 || number > 999) {
            System.err.println("So nhap vao khong hop le");
            System.exit(1);
        }

        int units = number % 10;
        int tens  = number / 10 % 10;
        int hundreds = number /100 % 10;

        String output = "";
        switch (hundreds) {
            case 1:
                output += "Mot tram";
                break;
            case 2:
                output += "Hai tram";
                break;
            case 3:
                output += "Ba tram";
                break;
            case 4:
                output += "Bon tram";
                break;
            case 5:
                output += "Nam tram";
                break;
            case 6:
                output += "Sau tram";
                break;
            case 7:
                output += "Bay tram";
                break;
            case 8:
                output += "Tam tram";
                break;
            case 9:
                output += "Chin tram";
                break;
        }

        switch (tens) {
            case 1:
                output += " muoi";
                break;
            case 2:
                output += " hai muoi";
                break;
            case 3:
                output += " ba muoi";
                break;
            case 4:
                output += " bon muoi";
                break;
            case 5:
                output += " nam muoi";
                break;
            case 6:
                output += "  sau muoi";
                break;
            case 7:
                output += " bay muoi";
                break;
            case 8:
                output += " tam muoi";
                break;
            case 9:
                output += " chin muoi";
                break;
            case 0:
                if (units != 0) {
                    output += " le";
                }
                break;
        }

        switch (units) {
            case 1:
                output += " mot";
                break;
            case 2:
                output += " hai";
                break;
            case 3:
                output += " ba";
                break;
            case 4:
                output += " bon";
                break;
            case 5:
                if (tens == 0)
                {
                    output += " nam";
                }
                else {
                    output += " lam";
                }
                break;
            case 6:
                output += "  sau";
                break;
            case 7:
                output += " bay";
                break;
            case 8:
                output += " tam";
                break;
            case 9:
                output += " chin";
                break;
            case 0:
                break;
        }

        System.out.println(output);
    }
}
