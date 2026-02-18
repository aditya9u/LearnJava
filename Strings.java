public class Strings{

    public static void main(String[] args) {
        String str1 = "abc";
        String str2 = "abc";// created in String pool

        String str3 = new String("abc"); // Created in heap

        System.out.println(str1==str2);
        System.out.println(str1==str3);

    }
}