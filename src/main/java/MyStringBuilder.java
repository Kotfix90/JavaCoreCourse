import java.sql.Array;
import java.util.Arrays;
import java.util.Stack;

public class MyStringBuilder {
    private char[] charArray;
    private int count = 0;
    private Stack<Snapshot> history = new Stack<>();

    public static class Snapshot{
        private final char[] state;
        private final int count;

        private Snapshot(char[] state, int count){
            this.state = state;
            this.count = count;
        }
    }
    public Snapshot creapteSnapshot(){
        return new Snapshot(Arrays.copyOf(charArray, charArray.length),count) ;
    }

    public MyStringBuilder undo(){
        restore(history.pop());
        return this;
    }

    private void restore(Snapshot snapshot){
        this.charArray = Arrays.copyOf(snapshot.state, snapshot.state.length);
        this.count = snapshot.count;
    }

    // Если строка пустая
    public MyStringBuilder() {
        charArray = new char[16];
    }

    public MyStringBuilder(String string) {
        charArray = string.toCharArray();
        count = charArray.length;
    }

    @Override
    public String toString() {
        return new String(charArray, 0, count);
    }

    public MyStringBuilder append(String inpStr){

        int requreLength = count + inpStr.length();
        int newCapacity = 0;
        int newLength = inpStr.length();

        history.push(creapteSnapshot());

        if (charArray.length<requreLength){
            if (charArray.length*2+2 >= requreLength) {
            newCapacity = charArray.length * 2 + 2;
        } else {newCapacity = requreLength;}
            charArray = Arrays.copyOf(charArray, newCapacity);}

        // Дописывание входной строки
        for (int i=0; i<newLength; i++){
            charArray[count+i] = inpStr.charAt(i);
        }
        count+=newLength;
        return this;
    }
}

