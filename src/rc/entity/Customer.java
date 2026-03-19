package rc.entity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Customer {
    private String customerId;
    private String customerName;
    private String email;
    private String phone ;
    private String customerType;
    private LocalDate registrationDate;



    public Customer(String customerId, String customerName, String email, String phone, String customerType, LocalDate registrationDate) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.email = email;
        this.phone = phone;
        this.customerType = customerType;
        this.registrationDate = registrationDate;
    }

    public Customer() {
    }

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

    public void inputData(Scanner scanner) {
        while (true) {
            System.out.print("Nhập mã khách hàng (C + 3 số): ");
            this.customerId = scanner.nextLine().trim();
            if (this.customerId.matches("^C\\d{3}$")) {
                break;
            }
            System.out.println("Định dạng không hợp lệ.");
        }

        while (true) {
            System.out.print("Nhập tên khách hàng: ");
            this.customerName = scanner.nextLine().trim();
            if (!this.customerName.isEmpty()) {
                break;
            }
            System.out.println("Tên khách hàng không được để trống.");
        }

        while (true) {
            System.out.print("Nhập email: ");
            this.email = scanner.nextLine().trim();
            if (this.email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
                break;
            }
            System.out.println("Email không hợp lệ.");
        }

        while (true) {
            System.out.print("Nhập số điện thoại (bắt đầu bằng 0, 10-11 số): ");
            this.phone = scanner.nextLine().trim();
            if (this.phone.matches("^0\\d{9,10}$")) {
                break;
            }
            System.out.println("Số điện thoại không hợp lệ.");
        }

        while (true) {
            System.out.print("Nhập loại khách hàng (Cá nhân/Doanh nghiệp/Ưu đãi): ");
            this.customerType = scanner.nextLine().trim();
            if (this.customerType.equals("Cá nhân") || this.customerType.equals("Doanh nghiệp") || this.customerType.equals("Ưu đãi")) {
                break;
            }
            System.out.println("Loại khách hàng không hợp lệ.");
        }

        while (true) {
            System.out.print("Nhập ngày đăng ký (dd/MM/yyyy): ");
            String dateStr = scanner.nextLine().trim();
            try {
                LocalDate parsedDate = LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                if (!parsedDate.isAfter(LocalDate.now())) {
                    this.registrationDate = parsedDate;
                    break;
                } else {
                    System.out.println("Ngày đăng ký không lớn hơn ngày hiện tại.");
                }
            } catch (DateTimeParseException e) {
                System.out.println("Định dạng ngày không hợp lệ.");
            }
        }
    }

    public void displayData() {
        System.out.printf("| %-6s | %-20s | %-25s | %-12s | %-15s | %-12s |\n",
                customerId, customerName, email, phone, customerType,
                registrationDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    }
}