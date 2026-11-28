

public class StringPoolExample {
    public static void main(String[] args) {
        String str1 = "Vanshika";
        String str2 = "Vanshika";
        String str3 = new String("Vanshika");
        String str4 = new String("Vanshika");
//        == compares the reference
        System.out.println(str1 == str2);
        System.out.println(str3 == str4);

//        .equal compares the value
        System.out.println(str1.equals(str2));
        System.out.println(str1.equals(str3));
        System.out.println(str1.equals(str4));

    }
}
