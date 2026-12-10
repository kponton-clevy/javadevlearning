import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);
        ProjectList asd = new ProjectList();
        GUItest Window = new GUItest();
        while (true) {
            home(asd, inputScanner);
        }
    }
    public static void home(ProjectList asd, Scanner scanner){
        String input = scanner.nextLine();
        switch (input){
            case "1":
                asd.createproj();
                break;
            case "2":
                asd.viewProj();
                break;
            default:
                break;
        }
    }
}
