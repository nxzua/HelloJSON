package iscteiul.ista;
import com.google.gson.Gson;

public class Student {
    private String name;
    private int num;
    public Student(String s, int i){
        this.name = s;
        this.num = i;
    }

    public String toCSV() {
        return num + "," + name;
    }

    public static void main(String arg[]){
        Gson gson = new Gson();
    }
}