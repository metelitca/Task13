import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner inputStream = new Scanner(System.in);
        System.out.println("Введите произвольную строку с пробелами:");
        String inputSequence = inputStream.nextLine();

        String[] array = inputSequence.split(" ");
        for(String substring : array){
            boolean isSequenceEnglish = true;
            for(char ch : substring.toCharArray()){
                if(!((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z'))){
                    isSequenceEnglish = false;
                    break;
                }
            }

            if(isSequenceEnglish)
                System.out.println(substring);
        }
    }
}