import java.util.Scanner;
import java.lang.String;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanStr = new Scanner(System.in);
        Scanner scan = new Scanner(System.in);
        int choice,i;
        String key;

        while (true)
        {

            System.out.print("1. Encrypt\n2. Decrypt\n3. Exit\nEnter : ");
            choice = scan.nextInt();

            if(choice == 3) break;
            else if (choice != 1 && choice != 2)
            {
                System.out.println("Invalid Choice, Try Again");
                continue;
            }


            while (true)
            {
                System.out.print("Enter your Key : ");
                key = scanStr.nextLine();
                if(key.isBlank() )
                { System.out.println("Invalid String, Try Again");  }
                else
                { break; }
            }

            String word;
            while (true)
            {
                System.out.print("Enter The "+((choice == 1)?"Plain Text":"Encrypted Text")+" : ");
                word = scanStr.nextLine();
                if(!word.isBlank()) break;
                System.out.println("Invalid String, Try Again");
            }

            int len = word.length();

            char[] keyArr = genKey(key,len);
            char[] chWord = word.toCharArray();
            for( i=0 ; i<len;i++)
            {
                if(choice == 1)
                { chWord[i] = (char)((((int)chWord[i] + (int)keyArr[i]- 64)%95)+32); }
                else
                { chWord[i] = (char)((((int)chWord[i] - 32 + (95 - (int)keyArr[i] + 32))%95)+32); }
            }
            word = new String(chWord);
            System.out.println(((choice == 1)?"Encrypted":"Decrypted")+" Text : "+word);

        }

        scanStr.close();
    }

    static char[] genKey(String key, int len)
    {
        char[] keyArr = key.toCharArray();
        int keyLen = keyArr.length;
        char[] ans = new char[len];
        for(int i=0 ; i<len; i++)
        { ans[i] = keyArr[i%keyLen]; }
        System.out.println(ans);
        return ans;


    }
}



