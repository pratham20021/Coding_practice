package common;

public class AlternateCase {
    public static void main(String[] args) {
        String s = "prathamesh";
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);


            if (i%2== 0) {
                result += Character.toLowerCase(c);
            }
            else{
                result += Character.toUpperCase(c);
            }
        }
        System.out.println(result);
    }
}
