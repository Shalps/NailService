import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<String> firstClients = List.of("Anya", "Sveta","Olya","Aleksandra", "Ruslana", "Olesya","Vika");
        Queue<String> queueList = new LinkedList<>(firstClients);


        while (!queueList.isEmpty()){
            String s = queueList.poll();
            System.out.println(s+" сделала новый маникюр!");
            if (Math.random()>0.5){
                System.out.println("friend of "+s+" записалсся");
            }
            else {
                System.out.println("friend of " + s + " не записался");
            }


        }    }
}