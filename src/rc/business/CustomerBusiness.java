package rc.business;

import rc.entity.Customer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class CustomerBusiness {
    private static CustomerBusiness instance;
    private List<Customer> customers;

    private CustomerBusiness() {
        customers = new ArrayList<>();
    }

    public static CustomerBusiness getInstance() {
        if (instance == null) {
            instance = new CustomerBusiness();
        }
        return instance;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void displayAll() {
        if (customers.isEmpty()) {
            System.out.println("Danh sách khách hàng trống.");
            return;
        }
        System.out.println("-------------------------------------------------------------------------------------------------------------");
        System.out.printf("| %-6s | %-20s | %-25s | %-12s | %-15s | %-12s |\n", "Mã KH", "Tên khách hàng", "Email", "Số điện thoại", "Loại khách", "Ngày đăng ký");
        System.out.println("-------------------------------------------------------------------------------------------------------------");
        customers.forEach(Customer::displayData);
        System.out.println("-------------------------------------------------------------------------------------------------------------");
    }

    public boolean addCustomer(Customer customer) {
        boolean exists = customers.stream()
                .anyMatch(c -> c.getCustomerId().equals(customer.getCustomerId()) || c.getEmail().equals(customer.getEmail()));
        if (exists) {
            System.out.println("Mã khách hàng hoặc email đã tồn tại");
            return false;
        }
        customers.add(customer);
        return true;
    }

    public Optional<Customer> findCustomerById(String id) {
        return customers.stream()
                .filter(c -> c.getCustomerId().equals(id))
                .findFirst();
    }

    public void deleteCustomer(String id) {
        Optional<Customer> opt = findCustomerById(id);
        if (!opt.isPresent()) {
            System.out.println("Lỗi: Mã khách hàng không tồn tại");
        } else {
            customers.remove(opt.get());
            System.out.println("Xóa thành công.");
        }
    }

    public void searchByName(String name) {
        List<Customer> result = customers.stream()
                .filter(c -> c.getCustomerName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Không tìm thấy khách hàng nào.");
        } else {
            System.out.println("Kết quả tìm kiếm: " + result.size() + " khách hàng");
            System.out.println("-------------------------------------------------------------------------------------------------------------");
            result.forEach(Customer::displayData);
            System.out.println("-------------------------------------------------------------------------------------------------------------");
        }
    }

    public void sortByName() {
        customers.stream()
                .sorted(Comparator.comparing(Customer::getCustomerName))
                .forEach(Customer::displayData);
    }

    public void filterByType(String type) {
        List<Customer> result = customers.stream()
                .filter(c -> c.getCustomerType().equalsIgnoreCase(type))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Không có khách hàng thuộc loại này.");
        } else {
            System.out.println("-------------------------------------------------------------------------------------------------------------");
            result.forEach(Customer::displayData);
            System.out.println("-------------------------------------------------------------------------------------------------------------");
        }
    }
}