import java.util.Scanner;

class Student {
    private String id;
    private String name;
    private double score;

    public Student() {
    }

    public Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getRank() {
        if (score >= 8.0) {
            return "Gioi";
        } else if (score >= 6.5) {
            return "Kha";
        } else {
            return "Trung Binh";
        }
    }

    @Override
    public String toString() {
        return "Ma: " + id + " | Ten: " + name + " | Diem: " + score + " | Hoc luc: " + getRank();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[100];
        int count = 0;
        int choice;

        do {
            System.out.println("===== QUAN LY DIEM SINH VIEN =====");
            System.out.println("1. Nhap danh sach sinh vien");
            System.out.println("2. Hien thi danh sach sinh vien");
            System.out.println("3. Tim kiem sinh vien theo hoc luc");
            System.out.println("5. Thoat");
            System.out.println("==================================");
            System.out.print("Chon chuc nang: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhap so luong sinh vien: ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    for (int i = 0; i < n; i++) {
                        String id;
                        while (true) {
                            System.out.print("Nhap ma sinh vien: ");
                            id = sc.nextLine();
                            if (id.startsWith("SV") && id.length() == 5 && id.substring(2).matches("\\d{3}")) {
                                break;
                            }
                            System.out.println("Ma sinh vien khong hop le");
                        }

                        System.out.print("Nhap ho ten: ");
                        String name = sc.nextLine();

                        System.out.print("Nhap diem trung binh: ");
                        double score = sc.nextDouble();
                        sc.nextLine();

                        students[count++] = new Student(id, name, score);
                    }
                    break;

                case 2:
                    for (int i = 0; i < count; i++) {
                        System.out.println(students[i]);
                    }
                    break;

                case 3:
                    System.out.print("Nhap hoc luc can tim: ");
                    String rank = sc.nextLine();
                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (students[i].getRank().equalsIgnoreCase(rank)) {
                            System.out.println(students[i]);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Khong tim thay sinh vien phu hop");
                    }
                    break;

                case 5:
                    System.out.println("Thoat chuong trinh");
                    break;

                default:
                    System.out.println("Lua chon khong hop le");
            }
        } while (choice != 5);
    }
}
