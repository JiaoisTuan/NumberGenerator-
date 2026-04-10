//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
  NumberGenerator person1= new NumberGenerator("Person1");
  NumberGenerator person2 = new NumberGenerator("Person2");
  Thread t1 = new Thread(person1);
  Thread t2 = new Thread(person2);
  t1.setPriority(1);
  t2.setPriority(10);
  t1.start();
  t2.start();
    }
}