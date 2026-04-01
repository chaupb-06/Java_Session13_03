package bt03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InvoiceManager manager = new InvoiceManager();
        Scanner sc = new Scanner(System.in);
        int choice;
        while (true) {
            System.out.println("**************** MENU QUẢN LÝ HÓA ĐƠN *****************");
            System.out.println("1. Thêm hóa đơn");
            System.out.println("2. Sửa hóa đơn");
            System.out.println("3. Xóa hóa đơn");
            System.out.println("4. Hiển thị danh sách hóa đơn");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn:");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.print("new ID: ");
                    String id1 = sc.nextLine();
                    System.out.print("new Amount: ");
                    double amount1 = Double.parseDouble(sc.nextLine());
                    manager.add(new Invoice(id1, amount1));
                    System.out.println("Added!");
                    break;
                case 2:
                    System.out.print("ID to update: ");
                    String id2 = sc.nextLine();
                    boolean isExist = false;
                    for (int i = 0; i < manager.lists.size(); i++) {
                        if (manager.lists.get(i).getId().equals(id2)) {
                            System.out.print("new Amount: ");
                            double amount2 = Double.parseDouble(sc.nextLine());
                            manager.update(i, new Invoice(id2, amount2));
                            System.out.println("Updated!");
                            isExist = true;
                            break;
                        }
                    }
                    if (!isExist) {
                        System.out.println("ID doesn't exist!");
                    }
                    break;
                case 3:
                    System.out.print("ID to remove: ");
                    String id3 = sc.nextLine();
                    boolean isRemoved = false;
                    for (int i = 0; i < manager.lists.size(); i++) {
                        if (manager.lists.get(i).getId().equals(id3)) {
                            manager.delete(i);
                            System.out.println("Removed!");
                            isRemoved = true;
                            break;
                        }
                    }
                    if (!isRemoved) {
                        System.out.println("ID doesn't exist!");
                    }
                    break;
                case 4:
                    manager.display();
                    break;
                case 5:
                    System.out.println("Thoát chương trình");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
    }
}
