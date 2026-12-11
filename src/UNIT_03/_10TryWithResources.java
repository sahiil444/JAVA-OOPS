package UNIT_03;
import java.io.FileWriter;
import java.io.IOException;

//------------------------------------------Try-with-resources using AutoCloseable------------------------------------

class MyResource implements AutoCloseable {

    public void display() {
        System.out.println("Resource is being used");
    }

    @Override
    public void close() {
        System.out.println("Resource closed automatically");
    }
}

class TryWithResources {

    public static void main(String[] args) {

        try (MyResource obj = new MyResource()) {

            obj.display();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}

//-----------------------------------------Try-with-resources using FileWriter-----------------------------------------

class FileWriterDemo {

    public static void main(String[] args) {

        try (FileWriter fw = new FileWriter("test.txt")) {

            fw.write("Hello Java");
            fw.write("\nTry-with-resources");

            System.out.println("Data written successfully");

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}
