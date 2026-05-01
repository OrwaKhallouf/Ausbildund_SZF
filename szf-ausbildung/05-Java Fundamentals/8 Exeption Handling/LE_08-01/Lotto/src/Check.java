import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Check {
    public int[] lottoNumbers (){
        Scanner scanner = new Scanner(System.in);
        Set<Integer> lottoNumber = new HashSet<>();
        while (lottoNumber.size() < 6) {
            System.out.println("Geben Sie die " + (lottoNumber.size() + 1) + ". Zahl ein\n");
            String userInput = scanner.nextLine();
            int number;
            try {
                number = Integer.parseInt(userInput);
            } catch (NumberFormatException error) {
                System.out.println("Ungültige Eingabe");
                continue;
            }
            if (number < 1 || number > 45) {
                System.out.println("Die Zahl muss zwischen 1 und 45 liegen");
                continue;
            }
            if (!lottoNumber.add(number)) {
                System.out.println("Diese Zahl haben Sie schon");
            }
        }
        int[] lottoArray = lottoNumber.stream().mapToInt(i -> i).toArray();
        Arrays.sort(lottoArray);
        return lottoArray;
    }
}
