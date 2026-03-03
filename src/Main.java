
import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hello World!");
        System.out.println("Hi Pramod D K");
    }

    class Engine{
        static void  run(){
            System.out.println("Running");
        }
    }
    class car extends Engine {
        //Engine engine= new Engine();
        void start(){
            System.out.println("Starting");
            run();
        }
    }
}
