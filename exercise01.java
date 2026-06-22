
import java.util.Scanner;

public class exercise01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Khởi tạo đối tượng quản lý
        StudentManagement manager = new StudentManagement();
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n*********************QUẢN LÝ SINH VIÊN********************");
            System.out.println("1. Hiển thị danh sách sinh viên");
            System.out.println("2. Thêm sinh viên");
            System.out.println("3. Cập nhật thông tin sinh viên theo mã sinh viên");
            System.out.println("4. Xóa sinh viên theo mã sinh viên");
            System.out.println("5. Tìm sinh viên theo tên sinh viên");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int choice = Integer.parseInt(scanner.nextLine());

            // Switch case giờ đây cực kỳ gọn gàng và dễ đọc
            switch (choice) {
                case 1:
                    manager.displayAll();
                    break;
                case 2:
                    manager.addStudents(scanner);
                    break;
                case 3:
                    manager.updateStudent(scanner);
                    break;
                case 4:
                    manager.deleteStudent(scanner);
                    break;
                case 5:
                    manager.searchStudentByName(scanner);
                    break;
                case 6:
                    System.out.println("=> Đang thoát chương trình. Tạm biệt!");
                    isRunning = false;
                    break;
                default:
                    System.out.println("=> Lựa chọn không hợp lệ. Vui lòng chọn (1-6).");
            }
        }
        scanner.close();
    }

    public static class Student {
        private String studentId;
        private String studentName;
        private int age;
        private String major;

        // Constructor không tham số
        public Student() {
        }

        // Constructor đầy đủ tham số
        public Student(String studentId, String studentName, int age, String major) {
            this.studentId = studentId;
            this.studentName = studentName;
            this.age = age;
            this.major = major;
        }

        // Getters / Setters
        public String getStudentId() { return studentId; }
        public void setStudentId(String studentId) { this.studentId = studentId; }

        public String getStudentName() { return studentName; }
        public void setStudentName(String studentName) { this.studentName = studentName; }

        public int getAge() { return age; }
        public void setAge(int age) { this.age = age; }

        public String getMajor() { return major; }
        public void setMajor(String major) { this.major = major; }

        // Phương thức nhập dữ liệu
        public void inputData(Scanner scanner) {
            System.out.print("Nhập mã sinh viên: ");
            this.studentId = scanner.nextLine();

            System.out.print("Nhập tên sinh viên: ");
            this.studentName = scanner.nextLine();

            System.out.print("Nhập tuổi: ");
            this.age = Integer.parseInt(scanner.nextLine());

            System.out.print("Nhập chuyên ngành: ");
            this.major = scanner.nextLine();
        }

        // Phương thức hiển thị dữ liệu
        public void displayData() {
            System.out.println("Mã SV: " + studentId
                    + " | Tên SV: " + studentName
                    + " | Tuổi: " + age
                    + " | Chuyên ngành: " + major);
        }
    }

    public static class StudentManagement {
        // Không dùng static nữa, mảng sẽ thuộc về thực thể của lớp quản lý này
        private Student[] students = new Student[100];
        private int size = 0;

        // 1. Hàm hiển thị
        public void displayAll() {
            if (size == 0) {
                System.out.println("=> Danh sách sinh viên đang trống.");
            } else {
                System.out.println("--- DANH SÁCH SINH VIÊN ---");
                for (int i = 0; i < size; i++) {
                    students[i].displayData();
                }
            }
        }

        // 2. Hàm thêm sinh viên
        public void addStudents(Scanner scanner) {
            System.out.print("Nhập số lượng sinh viên muốn thêm: ");
            int count = Integer.parseInt(scanner.nextLine());
            for (int i = 0; i < count; i++) {
                if (size >= students.length) {
                    System.out.println("=> Lỗi: Bộ nhớ đã đầy, không thể thêm tiếp.");
                    break;
                }
                System.out.println("\n[Nhập thông tin sinh viên thứ " + (i + 1) + "]");
                Student newStudent = new Student();
                newStudent.inputData(scanner);
                students[size] = newStudent;
                size++;
            }
            System.out.println("=> Đã hoàn tất thêm mới sinh viên.");
        }

        // 3. Hàm cập nhật
        public void updateStudent(Scanner scanner) {
            System.out.print("Nhập mã sinh viên cần cập nhật: ");
            String updateId = scanner.nextLine();
            boolean isUpdated = false;

            for (int i = 0; i < size; i++) {
                if (students[i].getStudentId().equals(updateId)) {
                    System.out.println("=> Đã tìm thấy. Mời nhập thông tin mới (Giữ nguyên ID):");

                    System.out.print("Nhập tên mới: ");
                    students[i].setStudentName(scanner.nextLine());

                    System.out.print("Nhập tuổi mới: ");
                    students[i].setAge(Integer.parseInt(scanner.nextLine()));

                    System.out.print("Nhập chuyên ngành mới: ");
                    students[i].setMajor(scanner.nextLine());

                    System.out.println("=> Cập nhật thành công!");
                    isUpdated = true;
                    break;
                }
            }
            if (!isUpdated) System.out.println("=> Mã sinh viên không tồn tại");
        }

        // 4. Hàm xóa
        public void deleteStudent(Scanner scanner) {
            System.out.print("Nhập mã sinh viên cần xóa: ");
            String deleteId = scanner.nextLine();
            int deleteIndex = -1;

            for (int i = 0; i < size; i++) {
                if (students[i].getStudentId().equals(deleteId)) {
                    deleteIndex = i;
                    break;
                }
            }

            if (deleteIndex != -1) {
                for (int i = deleteIndex; i < size - 1; i++) {
                    students[i] = students[i + 1];
                }
                students[size - 1] = null;
                size--;
                System.out.println("=> Đã xóa sinh viên thành công!");
            } else {
                System.out.println("=> Mã sinh viên không tồn tại");
            }
        }

        // 5. Hàm tìm kiếm
        public void searchStudentByName(Scanner scanner) {
            System.out.print("Nhập tên sinh viên cần tìm: ");
            String searchName = scanner.nextLine().toLowerCase();
            int foundCount = 0;

            System.out.println("\n--- KẾT QUẢ TÌM KIẾM ---");
            for (int i = 0; i < size; i++) {
                if (students[i].getStudentName().toLowerCase().contains(searchName)) {
                    students[i].displayData();
                    foundCount++;
                }
            }
            System.out.println("=> Tổng số lượng sinh viên tìm thấy: " + foundCount);
        }
    }
}