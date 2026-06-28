public class Main {
    public static void main(String[] args) {

        MyStringBuilder stringBuilder = new MyStringBuilder("aloha");
        System.out.println(stringBuilder);

        stringBuilder.append(" привет");
        System.out.println(stringBuilder);

        stringBuilder.append(" Меня ");
        System.out.println(stringBuilder);

        stringBuilder.append("Зовут ");
        System.out.println(stringBuilder);

        stringBuilder.undo().undo();
        System.out.println(stringBuilder);
    }
}