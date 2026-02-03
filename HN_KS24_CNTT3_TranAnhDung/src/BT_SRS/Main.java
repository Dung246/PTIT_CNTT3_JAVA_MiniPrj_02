package BT_SRS;
import java.util.*;
public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = Integer.parseInt(readInt());
            switch (choice) {
                case 1:
                    showMenu();
                    break;
                case 2:
                    showList();
                    break;
                case 3:
                    getRank();
                    break;
                case 4:
                    ;
                    break;
                case 5:
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        } while (choice != 0);
    }

    static void showMenu() {
        System.out.println("\n===== Quản lí điểm sinh viên =====");
        System.out.println("1. Nhập danh sách sinh viên");
        System.out.println("2. Hiển thị danh sách sinh viên ");
        System.out.println("3. Tìm kiếm sinh viên theo học lực");
        System.out.println("4. Sắp xếp theo học lực giảm dần ");
        System.out.println("0. Thoát");
        System.out.println("\n====================================");
        System.out.print("\nChọn chức năng: ");
    }

    static String readInt() {
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Nhập số danh sách sinh viên : ");
        }
        return scanner.next();
    }

    static void showList() {
        scanner.nextLine();
        System.out.print("Nhập thông tin sinh viên: ");
        String s = scanner.nextLine();

        String clean = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

    }


    static String getRank(){
        scanner.nextLine();
        System.out.println("Nhập điểm");
        float grade= scanner.nextFloat();
        if(grade >= 8.0){
            System.out.println("Giỏi");
        }else if(grade >= 6.5 && grade <8.0){
            System.out.println("Kha");
        }else if(grade <6.5){
            System.out.println("Trung bình");
        }else{
            System.out.println("Không hợp lệ");
        }
        return "THoát";
        }
    }