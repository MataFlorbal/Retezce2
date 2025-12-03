package retezce2;

public class cviceni2 {
    public static void main(String[] args) {
        String slovo = "Hello";
        String string2 = slovo.substring(2,5);
            System.out.println(string2);
        int index;
            index = slovo.indexOf("ll");
                System.out.println(index);
            index = slovo.lastIndexOf("la");
                System.out.println(index);
    }
}