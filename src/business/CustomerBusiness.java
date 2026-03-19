package business;

import entity.Customer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CustomerBusiness {
    private static CustomerBusiness instance;
    private List<Customer> customers = new ArrayList<>();

    private CustomerBusiness() {
    }

    public static CustomerBusiness getInstance() {
        if (instance == null) instance = new CustomerBusiness();
        return instance;
    }

    // Thêm người dùng
    public void addCustomer(Customer customer) {
        customers.add(customer);
        System.out.println("Thêm người dùng thành công");
    }

    // Xóa người dùng theo mã
    public void removeCustomer(String id) {
        // Tìm người dùng
        Customer customer = findById(id);
        if (customer == null) {
            System.out.println("Không tìm thấy");
            return;
        }
        customers.remove(customer);
        System.out.println("Xóa thành công");
    }

    public void updateCustomer(Customer customer) {
        customers = customers.stream().map(c -> c.getCustomerId().equals(customer.getCustomerId()) ? customer : c).toList();
        System.out.println("Cập nhật thành công");
    }

    // Tìm kiếm theo tên
    public void searchByName(String name) {
        if (isEmpty()) {
            System.out.println("Danh sách trống");
            return;
        }
        for (Customer customer : customers) {
            if (customer.getCustomerName().toLowerCase().contains(name.toLowerCase())) {
                customer.displayInfor();
            }
        }
    }

    // Sắp xếp theo tên khách hàng tăng dần
    public void sortByNameAcs() {
        Collections.sort(customers, (c1, c2) -> c1.getCustomerName().toLowerCase().compareTo(c2.getCustomerName().toLowerCase()));
        System.out.println("Sắp xếp thành công");
    }

    // Lọc theo loại khách hàng
    public void filter(String type) {
        if (isEmpty()) {
            System.out.println("Danh sách trống");
            return;
        }
        for (Customer customer : customers) {
            if (customer.getCustomerType().toLowerCase().equals(type.toLowerCase())) {
                customer.displayInfor();
            }
        }
    }

    // In dach sách
    public void displayAll() {
        if (isEmpty()) {
            System.out.println("Danh sách trống");
            return;
        }
        System.out.printf("| %-10s | %-25s | %-20s | %-20s | %-5s | %-10s |\n", "ID", "Tên người dùng", "Email", "Số điện thoại", "Phân loại", "Ngày đăng ký");
        customers.forEach(Customer::displayInfor);
    }

    public Customer findById(String id) {
        return customers.stream().filter(c -> c.getCustomerId().equals(id)).findFirst().orElse(null);
    }

    public Customer findByEmail(String email) {
        return customers.stream().filter(c -> c.getEmail().equals(email)).findFirst().orElse(null);
    }

    public boolean isEmpty() {
        return customers.isEmpty();
    }

}
