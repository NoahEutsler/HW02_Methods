import java.util.Scanner;
public class CheckOut {
    public static void main(){
        Scanner in = new Scanner(System.in);
        double total = 0;
        double cost = 0;
        boolean tF = true;
        while(tF == true){
            cost = SafeInput.getRangedDouble(in,"What is the cost of your item?",0.5,99.99);
            total = total + cost;
            tF = SafeInput.getYNConfirm(in,"Do you want to continue to enter items? (Y,N,Yes or No)");
        }
        System.out.printf("Your final cost is %.2f dollars.", total);
    }
}
