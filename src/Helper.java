public class Helper {


    static void main() {
    /* hello();  this works when the method is static*/
    Helper h = new Helper();
    h.hello();


    }

         void hello(){
        IO.println("Hello from Codeline");

    }
}
