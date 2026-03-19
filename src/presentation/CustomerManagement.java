package presentation;

import business.CustomerBusiness;
import entity.Customer;

import java.util.Scanner;

public class CustomerManagement {
    private static final Scanner sc = new Scanner(System.in);

    // Xử lý thêm khách hàng
    public void processAddCustomer() {
        Customer customer = new Customer();
        customer.inputData(sc, CustomerBusiness.getInstance());
        CustomerBusiness.getInstance().addCustomer(customer);
        processAddContinue();
    }

    // Sau khi thêm xong
    public void processAddContinue() {
        int choice;
        while (true) {
            System.out.println("Bạn có muốn thêm tiếp không?");
            System.out.println("1. Có");
            System.out.println("2. Không");
            System.out.print("Lựa chọn: ");
            try {
                choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        processAddCustomer();
                        break;
                    case 2:
                        return;
                }
            } catch (NumberFormatException e) {
                System.out.println("Nhập không hợp lệ");
            }
        }
    }

    // Xử lý cập nhật khách hàng
    public void processUpdateCustomer() {
        System.out.print("Nhập ID: ");
        String id = sc.nextLine();
        Customer customer = CustomerBusiness.getInstance().findById(id);
        if (customer == null) {
            System.out.println("Người dùng không tồn tại");
            return;
        }
        customer.inputData(sc, CustomerBusiness.getInstance());
        CustomerBusiness.getInstance().updateCustomer(customer);
    }

    // Xử lý xóa khách hàng
    public void processRemoveCustomer() {
        System.out.print("Nhập ID: ");
        String id = sc.nextLine();
        CustomerBusiness.getInstance().removeCustomer(id);
    }

    // Xử lý tìm kiếm theo tên
    public void processSearchByName() {
        System.out.print("Nhập tên: ");
        String name = sc.nextLine();
        CustomerBusiness.getInstance().searchByName(name);
    }

    public void menu() {
        int choice = -1;
        do {
            System.out.println("1. Hiển thị danh sách khách hàng");
            System.out.println("2. Thêm khách hàng mới");
            System.out.println("3. Cập nhật khách hàng theo mã");
            System.out.println("4. Xóa khách hàng theo mã");
            System.out.println("5. Tìm kiếm khách hàng theo tên");
            System.out.println("6. Lọc khách hàng theo loại");
            System.out.println("7. Sắp xếp theo tên tăng dần");
            System.out.println("8. Thoát");
            System.out.print("Chọn chức năng: ");
            try {
                choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        CustomerBusiness.getInstance().displayAll();
                        break;
                    case 2:
                        processAddCustomer();
                        break;
                    case 3:
                        processUpdateCustomer();
                        break;
                    case 4:
                        processRemoveCustomer();
                        break;
                    case 5:
                        processSearchByName();
                        break;
                    case 6:
                        break;
                    case 7:
                        CustomerBusiness.getInstance().sortByNameAcs();
                        break;
                    case 8:
                        break;
                    default:
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Nhập không hợp lệ");
            }
        } while (choice != 8);
    }
}
