package entity;

import business.CustomerBusiness;

import javax.sound.midi.MidiFileFormat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.util.UUID;

public class Customer {
    private String customerId;
    private String customerName;
    private String email;
    private String phone;
    private String customerType;
    private LocalDate registrationDate;

    // Contructor không tham số
    public Customer() {
    }

    // Contructor tham số đầy đủ
    public Customer(String customerId, String customerName, String email, String phone, String customerType, LocalDate registrationDate) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.email = email;
        this.phone = phone;
        this.customerType = customerType;
        this.registrationDate = registrationDate;
    }

    // Phương thức nhập dữ liệu
    public void inputData(Scanner sc, CustomerBusiness customerBusiness) {
        // Tạo ID người dùng
        // Nếu tạo trùng phải tạo lại
        if (this.customerId == null) {
            this.customerId = String.valueOf((int) (Math.random() * 100000));
        }

        // Nhập tên
        String str;
        while (true) {
            System.out.print("Nhập tên khách hàng (0 để bỏ qua): ");
            str = sc.nextLine();
            if (customerName != null && str.equals("0")) {
                break;
            } else if (customerName == null && str.equals("0")) {
                System.out.println("Không thể bỏ qua");
            } else if (str.isBlank()) {
                System.out.println("Không được để trống");
            } else if (str.length() < 6) {
                System.out.println("Phải có ít nhát 6 ký tự");
            } else {
                setCustomerName(str);
                break;
            }
        }

        // Nhập email
        while (true) {
            System.out.print("Nhập email khách hàng (0 để bỏ qua): ");
            str = sc.nextLine();
            if (email != null && str.equals("0")) {
                break;
            } else if (email == null && str.equals("0")) {
                System.out.println("Không thể bỏ qua");
            } else if (str.isBlank()) {
                System.out.println("Không được để trống");
            } else if (!str.matches("^[a-zA-z0-9-_]+@gmail.com")) {
                System.out.println("Email không hợp lệ");
            } else if (customerBusiness.findByEmail(str) != null) {
                System.out.println("Email đã tồn tại");
            } else {
                setEmail(str);
                break;
            }
        }

        // Nhập số điện thoại
        while (true) {
            System.out.print("Nhập số điện thoại: ");
            str = sc.nextLine();
            if (phone != null && str.equals("0")) {
                break;
            } else if (phone == null && str.equals("0")) {
                System.out.println("Không thể bỏ qua");
            } else if (str.length() != 10) {
                System.out.println("Phải có 10 số");
            } else if (!str.matches("^[0-9]+")) {
                System.out.println("Không phải là số");
            } else {
                setPhone(str);
                break;
            }
        }

        // Nhập loại khách hàng
        while (true) {
            System.out.print("Nhập loại khách hàng: ");
            str = sc.nextLine();
            if (customerType != null && str.equals("0")) {
                break;
            } else if (customerType == null && str.equals("0")) {
                System.out.println("Không thể bỏ qua");
            } else if (str.isBlank()) {
                System.out.print("Không được để trống");
            } else {
                setCustomerType(str);
                break;
            }
        }

        // Nhập ngày đăng ký
        while (true) {
            System.out.print("Nhập ngày đăng ký (YY-MM-DD): ");
            try {
                this.registrationDate = LocalDate.parse(sc.nextLine());
                if (registrationDate.isAfter(LocalDate.now())) {
                    System.out.println("Không được lớn hơn ngày hiện tại");
                } else {
                    break;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Nhập không hợp lệ");
            }
        }
    }

    // Hiển thị thông tin dạng bảng
    public void displayInfor() {
        System.out.printf("| %-10s | %-25s | %-20s | %-20s | %-9s | %-12s |\n", customerId, customerName, email, phone, customerType, registrationDate);
    }

    // Getter và setter
    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }
}
