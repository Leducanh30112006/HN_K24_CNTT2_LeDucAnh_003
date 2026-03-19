package rc.presentation;

import rc.business.CustomerBusiness;
import rc.entity.Customer;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.Scanner;

public class CustomerManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CustomerBusiness business = CustomerBusiness.getInstance();

        while (true) {
            try {
                System.out.println("\n*****************QUẢN LÝ KHÁCH HÀNG ********************");
                System.out.println("1. Hiển thị danh sách toàn bộ khách hàng");
                System.out.println("2. Thêm mới khách hàng");
                System.out.println("3. Cập nhật thoong tin khách hàng theo mã");
                System.out.println("4. Xóa khách hàng theo mã");
                System.out.println("5. Tìm kiếm khách hàng theo tên");
                System.out.println("6. Lọc khách hàng theo loại");
                System.out.println("7. Sắp xếp khách hàng theo tên tăng dần");
                System.out.println("8. Thoát");
                System.out.print("Lựa chọn của bạn: ");

                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1:
                        business.displayAll();
                        break;
                    case 2:
                        do {
                            Customer newCustomer = new Customer();
                            newCustomer.inputData(scanner);
                            if (business.addCustomer(newCustomer)) {
                                System.out.println("Thêm thành công!");
                            }

                            System.out.print("Bạn có muốn thêm tiếp không? (Y/N): ");
                        } while (scanner.nextLine().trim().equalsIgnoreCase("Y"));
                        break;
                    case 3:
                        System.out.print("Nhập mã khách hàng cần cập nhật: ");
                        String updateId = scanner.nextLine().trim();
                        Optional<Customer> optCustomer = business.findCustomerById(updateId);

                        if (!optCustomer.isPresent()) {
                            System.out.println("Mã khách hàng không tồn tại");
                        } else {
                            Customer updateCustomer = optCustomer.get();

                            System.out.print("Nhập tên mới (để trống để giữ nguyên): ");
                            String newName = scanner.nextLine().trim();
                            if (!newName.isEmpty()) {
                                updateCustomer.setCustomerName(newName);
                            }

                            while (true) {
                                System.out.print("Nhập email mới (để trống để giữ nguyên): ");
                                String newEmail = scanner.nextLine().trim();
                                if (newEmail.isEmpty()) break;
                                if (newEmail.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
                                    boolean isDuplicate = false;
                                    for (Customer c : business.getCustomers()) {
                                        if (!c.getCustomerId().equals(updateId) && c.getEmail().equals(newEmail)) {
                                            isDuplicate = true;
                                            break;
                                        }
                                    }
                                    if (!isDuplicate) {
                                        updateCustomer.setEmail(newEmail);
                                        break;

                                    } else {
                                        System.out.println("Email đã tồn tại.");

                                    }
                                } else {
                                    System.out.println("Email không hợp lệ.");
                                }
                            }

                            while (true) {
                                System.out.print("Nhập số điện thoại mới (để trống để giữ nguyên): ");
                                String newPhone = scanner.nextLine().trim();
                                if (newPhone.isEmpty()) break;
                                if (newPhone.matches("^0\\d{9,10}$")) {
                                    updateCustomer.setPhone(newPhone);
                                    break;
                                } else {
                                    System.out.println("Số điện thoại không hợp lệ.");
                                }
                            }

                            while (true) {
                                System.out.print("Nhập loại khách hàng mới (Cá nhân/Doanh nghiệp/Ưu đãi) (để trống để giữ nguyên): ");
                                String newType = scanner.nextLine().trim();
                                if (newType.isEmpty()) break;
                                if (newType.equals("Cá nhân") || newType.equals("Doanh nghiệp") || newType.equals("Ưu đãi")) {
                                    updateCustomer.setCustomerType(newType);
                                    break;
                                } else {
                                    System.out.println("Loại khách hàng không hợp lệ.");
                                }
                            }

                            while (true) {
                                System.out.print("Nhập ngày đăng ký mới (dd/MM/yyyy) (để trống để giữ nguyên): ");
                                String newDateStr = scanner.nextLine().trim();
                                if (newDateStr.isEmpty()) break;
                                try {
                                    LocalDate parsedDate = LocalDate.parse(newDateStr, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                                    if (!parsedDate.isAfter(LocalDate.now())) {
                                        updateCustomer.setRegistrationDate(parsedDate);
                                        break;
                                    } else {
                                        System.out.println("Ngày đăng ký không lớn hơn ngày hiện tại.");
                                    }
                                } catch (Exception e) {
                                    System.out.println("Định dạng ngày không hợp lệ. ");
                                }
                            }
                            System.out.println(" Cập nhật thành công ");
                        }
                        break;
                    case 4:
                        System.out.print("Nhập mã khách hàng cần xóa: ");
                        String deleteId = scanner.nextLine().trim();
                        business.deleteCustomer(deleteId);
                        break;
                    case 5:
                        System.out.print("Nhập tên khách hàng cần tìm : ");
                        String searchName = scanner.nextLine().trim();
                        business.searchByName(searchName);
                        break;
                    case 6:
                        System.out.print("Nhập loại khách hàng cần lọc (Cá nhân /Doanh nghiệp/ Ưu đãi): ");
                        String filterType = scanner.nextLine().trim();
                        business.filterByType(filterType);
                        break;
                    case 7:
                        System.out.println("-------------------------------------------------------------------------------------------------------------");
                        business.sortByName();
                        System.out.println("-------------------------------------------------------------------------------------------------------------");
                        break;
                    case 8:
                        System.out.println("Thoát.");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ. Vui lòng thử lại.");
                }
            } catch (NumberFormatException e) {
                System.out.println("nhập một số hợp lệ.");
            } catch (Exception e) {
                System.out.println("Đã xảy ra lỗi . Vui lòng thử lại.");
            }
        }
    }
}