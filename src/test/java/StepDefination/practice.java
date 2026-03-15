package StepDefination;

public class practice {

    public static void main(String[] args) {
        String str = " Harshad";
        String rev = "";
        for(int i =str.length()-1;i>=0;i--){
           rev += str.charAt(i);
           System.out.println(rev);
        }
    }
}
