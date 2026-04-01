package bt03;

import java.util.ArrayList;

public class InvoiceManager implements Manage<Invoice>{
    ArrayList<Invoice> lists = new ArrayList<>();

    @Override
    public void add(Invoice invoice) {
        lists.add(invoice);
    }

    @Override
    public void update(int index, Invoice invoice) {
        lists.set(index, invoice);
    }

    @Override
    public void delete(int index) {
        lists.remove(index);
    }

    @Override
    public void display() {
        System.out.println("=============== INVOICE LIST ==============");
        for (Invoice invoice : lists) {
            System.out.println(invoice.toString());
            System.out.println("===========================================");
        }
    }
}
