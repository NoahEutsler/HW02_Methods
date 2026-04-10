import java.util.Scanner;
public class BirthDateTime {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int year;
        int month;
        int day;
        int hour;
        int min;
        year = SafeInput.getRangedInt(in,"Enter your Birth Year (use the real year)",1909, 2026);
        month = SafeInput.getRangedInt(in,"Enter your Birth Month (1-12)",1, 12);
        if (month == 1||month == 3||month == 5||month == 7||month == 8||month == 10||month == 12) {
            day = SafeInput.getRangedInt(in, "Enter your Birth Day (1-31)", 1, 31);
        } else if (month == 4||month == 6||month == 9||month == 11) {
            day = SafeInput.getRangedInt(in, "Enter your Birth Day (1-30)", 1, 30);
        }
        else{
            day = SafeInput.getRangedInt(in, "Enter your Birth Day (1-29)", 1, 29);
        }
        hour = SafeInput.getRangedInt(in,"Enter your Birth Hour (1-24)",1, 24);
        min = SafeInput.getRangedInt(in,"Enter your Birth Minute (1-59)",1, 59);
        System.out.println("You were born " + month + "/" + day + "/" + year + " at " + hour + ":" + min + ".");
    }
}
