interface Printer{
    void print(String content);
}

class OldPrinter {

    public void oldPrint(String content) {
        System.out.println("Old Printer: " + content);
    }
}

class newPrinter implements Printer {

    public void print(String content) {
        System.out.println("New Printer: " + content);
    }
}

class OldPrinterAdapter implements Printer {

    private OldPrinter oldPrinter;

    public OldPrinterAdapter(OldPrinter oldPrinter) {
        this.oldPrinter = oldPrinter;
    }

    @Override
    public void print(String content) {
        oldPrinter.oldPrint(content);
    }


}

public class PrintSomething {

    public static void main(String[] args) {
        Printer newPrinter = new newPrinter();
        newPrinter.print("Hello, World!");

        OldPrinter oldPrinter = new OldPrinter();
        Printer oldPrinterAdapter = new OldPrinterAdapter(oldPrinter);
        oldPrinterAdapter.print("Hello, World!");
    }
    
}