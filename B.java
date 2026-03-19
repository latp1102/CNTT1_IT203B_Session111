package b1.entity;

import java.util.Scanner;

public class User {
    private String userId;
    private String userName;
    private int age;
    private String role;
    private double score;

    public User(String userId, String userName, int age,String role, double score) {
        this.userId = userId;
        this.role = role;
        this.age = age;
        this.score = score;
        this.userName = userName;
    }

    public User() {
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    //    public void inputData(Scanner scanner){
//        this.id = id;
//        this.userName = userName;
//        this.age = age;
//        this.role = role;
//        this.score =score;
//    }
    public void inputData(Scanner scanner){
        do {
            System.out.println("Nhập id user: ");
            String id = scanner.nextLine().trim();
            if (id.matches("U\\d{3}")){
                this.userId=id;
                break;
            }else {
                System.out.println("Sai định dạng");
            }
        }while (true);
        System.out.println("Nhập tên: ");
        this.userName= scanner.nextLine().trim();
        do {
            System.out.println("Nhập tuôi: ");
            int age = Integer.parseInt(scanner.nextLine());
            if(age >= 18){
                this.age=age;
                break;
            }else {
                System.out.println("Tuổi lớn >= 18");
            }
        }while (true);
        do {
            System.out.println("Nhập vai trò: ");
            String role = scanner.nextLine().toUpperCase();
            if (role.equals("USER") || role.equals("ADMIN")){
                this.role=role;
                break;
            }else {
                System.out.println("Sai vai trò");
            }
        }while (true);
        do {
            System.out.println("Nhập điểm: ");
            double score = Double.parseDouble(scanner.nextLine());
            if(score >= 0 && score <= 10){
                this.score=score;
                break;
            }else {
                System.out.println("Điểm ko đúng");
            }
        }while (true);
    }
    public void displayData(){
        System.out.printf("| ID: %-5s | Tên: %-20s | Tuổi: %-5d | Vai trò: %-10s | Điểm: %-5.2f |\n", userId, userName, age, role, score);
    }
}
package b1.businness;

import b1.entity.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class UserBusiness {
    private static UserBusiness instance;
    private List<User> users;

    public UserBusiness(List<User> users) {
        this.users = users;
    }
    private UserBusiness(){
        users = new ArrayList<>();
    }
    public static UserBusiness getInstance(){
        if (instance==null){
            instance= new UserBusiness();
        }
        return instance;
    }
    public void displayUser(){
        if (users.isEmpty()){
            System.out.println("Danh sách rỗng");
            return;
        }
        //users.forEach(User::displayData);
        users.forEach(u -> u.displayData());
    }
    public void add(User user){
        boolean exists = users.stream()
                .filter(u -> u.getUserId().equals(user.getUserId()))
                .findFirst()
                .isPresent();
        if (exists){
            System.out.println("Id tồn tại");
        }else {
            users.add(user);
        }
    }
    //
    public Optional<User> findById(String id){
        return users.stream().filter(u -> u.getUserId().equals(id)).findFirst();
    }
    //    public void update(String id, Scanner scanner){
//        Optional<User> optionalUser = findById(id);
//        if (!optionalUser.isPresent()){
//            System.out.println("id người dùng ko tồn tại");
//            return;
//        }
//        User user = optionalUser.get();
//        System.out.println("1. Tên \n 2. Tuổi \n 3. Vai trò \n 4. Điểm");
//        int choice = Integer.parseInt(scanner.nextLine());
//        switch (choice){
//            case 1:
//                System.out.println("Tên mới: ");
//                user.setUserName(scanner.nextLine());
//                break;
//            case 2:
//                System.out.println("Tuổi mới: ");
//                user.setAge(Integer.parseInt(scanner.nextLine()));
//                break;
//            case 3:
//                System.out.println("Nhập vai trò: ");
//                user.setRole(scanner.nextLine());
//                break;
//            case 4:
//                System.out.println("Nhập điểm: ");
//                user.setScore(Double.parseDouble(scanner.nextLine()));
//                break;
//        }
//    }
    public void update(String id, Scanner scanner){
        Optional<User> optionalUser = findById(id);
        if (!optionalUser.isPresent()){
            System.out.println("id người dùng ko tồn tại");
            return;
        }
        User user = optionalUser.get();
        System.out.println("===== NHẬP THÔNG TIN MỚI =====");
        System.out.print("Tên mới: ");
        String name = scanner.nextLine();
        System.out.print("Tuổi mới: ");
        int age;
        try {
            age = Integer.parseInt(scanner.nextLine());
        } catch (Exception e){
            System.out.println("Tuổi không hợp lệ!");
            return;
        }
        System.out.print("Vai trò: ");
        String role = scanner.nextLine();
        System.out.print("Điểm: ");
        double score;
        try {
            score = Double.parseDouble(scanner.nextLine());
        } catch (Exception e){
            System.out.println("Điểm không hợ");
            return;
        }
        // cập nhật 1 lần
        user.setUserName(name);
        user.setAge(age);
        user.setRole(role);
        user.setScore(score);
        System.out.println("Cập nhật thành công");
    }
    //
    public void search(String word){
        List<User> result = users.stream()
                .filter(u -> u.getUserName().toLowerCase()
                        .contains(word.toLowerCase()))
                .collect(Collectors.toList());
        if(result.isEmpty()){
            System.out.println("Không tìm thấy");
        }else{
            result.forEach(User::displayData);
            System.out.println("Tổng: "+result.size());
        }
    }
    public void delete(String id){
        int b = users.size();
        users.removeIf(u -> u.getUserId().equals(id));
        if(users.size()==b){
            System.out.println("Id người dùng ko tồn tại");
        }
    }
    public void filterAdmin(){
        users.stream().filter(u -> u.getRole().equals("ADMIN"))
                .forEach(User::displayData);
    }
    public void sortGiam(){
        users.stream()
                .sorted((u1, u2) -> Double.compare(u2.getScore(), u1.getScore()))
                .forEach(User::displayData);
    }
}
package b1.presentation;

import b1.businness.UserBusiness;
import b1.entity.User;

import java.util.Scanner;

public class UserManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserBusiness userBusiness = UserBusiness.getInstance();
        int choice;
        do {
            System.out.println("menu");
            System.out.println("1. Hiển thị danh sách");
            System.out.println("2. Thêm");
            System.out.println("3. Cập nhật");
            System.out.println("4. Xóa");
            System.out.println("5. Tìm kiếm");
            System.out.println("6. Lọc ADMIN");
            System.out.println("7. Sắp xếp giảm dần");
            System.out.println("8. Thoát chương trình");
            System.out.println("Nhập lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    userBusiness.displayUser();
                    break;
                case 2:
                    User user = new User();
                    user.inputData(sc);
                    userBusiness.add(user);
                    break;
                case 3:
                    System.out.println("Nhâp id: ");
                    userBusiness.update(sc.nextLine(), sc);
                    break;
                case 4:
                    System.out.println("Nhấp id: ");
                    userBusiness.delete(sc.nextLine());
                    break;
                case 5:
                    System.out.println("Nhập tên: ");
                    userBusiness.search(sc.nextLine());
                    break;
                case 6:
                    userBusiness.filterAdmin();
                    break;
                case 7:
                    userBusiness.sortGiam();
                    break;
                case 8:
                    System.out.println("Thoát chường trình");
                    break;
                default:
                    System.out.println("Lựa chọn ko hợp lệ");
            }
        }while (choice != 8);
    }
}
