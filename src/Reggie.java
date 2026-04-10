import java.util.Scanner;
public class Reggie {
    public static void main(){
        Scanner in = new Scanner(System.in);
        String Social = "";
        String mNum = "";
        String zip = "";
        Social = SafeInput.getRegExString(in,"Enter your SSN","\\d{3}-\\d{2}-\\d{4}");
        mNum = SafeInput.getRegExString(in,"Enter your M Number","(M|m)\\d{5}");
        // my MNum is M+8 digits but the directions say 5 so thats what I will use.
        zip = SafeInput.getRegExString(in,"Enter your zip code","\\d{5}-\\d{4}");
        System.out.println("Your SSN is " + Social + ", your M number is " + mNum + ", and your zip code is " + zip + ".");
    }
}
