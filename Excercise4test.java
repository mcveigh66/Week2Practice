public class Excercise4test {
    public static void main(String[] args) {
        // Create multiple InvoiceItem instances with different values (Requirement 5)
        InvoiceItem item1 = new InvoiceItem();
        InvoiceItem item2 = new InvoiceItem();
        InvoiceItem item3 = new InvoiceItem();
        InvoiceItem item4 = new InvoiceItem();

  
        InvoiceItem item5Copy = new InvoiceItem();

        System.out.println("--- Invoice Items Created ---");
        System.out.println(item1);
        System.out.println(item2);
        System.out.println(item3);
        System.out.println(item4);
        System.out.println(item5Copy + " (Copied from A101)");
        
        InvoiceItem[] items = {item1, item2, item3, item4, item5Copy};
        System.out.println("\n------------------------------------");
        
        // Print total number of invoices generated at the end (Requirement 6)
        System.out.println("Total number of Invoice items generated: " + items.length);
    }
}
