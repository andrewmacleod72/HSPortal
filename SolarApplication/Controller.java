public class Controller {

    String name = "hello";
    public static void main(String[] args) {
        Controller c = new Controller();
        c.hello();
    }

    public void hello() {
        System.out.println(name);
    }



    
}