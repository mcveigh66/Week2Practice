public class Excercise4 {
   
    private String id;
    private String desc;
    private int qty;
    private double unitPrice;

    private static int invoiceCount = 0;

    public Excercise4(String id, String desc, int qty, double unitPrice) {
        this.id = id;
        this.desc = desc;
        this.qty = qty;
        this.unitPrice = unitPrice;
        invoiceCount++; 
    }

    public Excercise4(Excercise4 source) {
        this.id = source.id;
        this.desc = source.desc;
        this.qty = source.qty;
        this.unitPrice = source.unitPrice;
        invoiceCount++; 
    }

    public static int getInvoiceCount() {
        return invoiceCount;
    }

    public Excercise4() {
    }

    public String getID() {
        return id;
    }

    public String getDesc() {
        return desc;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double getTotal() {
        return unitPrice * qty;
    }

    @Override
    public String toString() {
        return "InvoiceItem[id=" + id + ",desc=" + desc + ",qty=" + qty + ",unitPrice=" + unitPrice + "]";
    }
}