package ra.presentation;

import java.util.Scanner;

public class exercise02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PetLogic logic = new PetLogic();
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n*********************QUẢN LÝ THÚ CƯNG********************");
            System.out.println("1. Hiển thị danh sách thú cưng");
            System.out.println("2. Thêm thú cưng");
            System.out.println("3. Gọi tiếng kêu");
            System.out.println("4. Xóa thú cưng");
            System.out.println("5. Tìm thú cưng theo tên");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1: logic.displayAll(); break;
                    case 2: logic.addPet(scanner); break;
                    case 3: logic.makeThemSpeak(); break;
                    case 4: logic.deletePet(scanner); break;
                    case 5: logic.searchPetByName(scanner); break;
                    case 6:
                        System.out.println("=> Tạm biệt!");
                        isRunning = false;
                        break;
                    default: System.out.println("=> Chọn từ 1-6.");
                }
            } catch (NumberFormatException e) {
                System.out.println("=> Vui lòng nhập số!");
            }
        }
        scanner.close();
    }

    public abstract static class Pet {
        private String id;
        private String name;
        private int age;

        public Pet() {}

        public Pet(String id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public int getAge() { return age; }
        public void setAge(int age) { this.age = age; }

        // Phương thức trừu tượng
        public abstract void speak();

        // Truyền thêm mảng hiện tại để kiểm tra tính duy nhất của ID
        public void inputData(Scanner scanner, Pet[] existingPets, int currentSize) {
            // 1. Validate ID (4 ký tự, bắt đầu C/D, 3 số, duy nhất)
            while (true) {
                System.out.print("Nhập mã thú cưng (Ví dụ: C001, D999): ");
                String inputId = scanner.nextLine();
                // Regex: ^ (bắt đầu) [CD] (chữ C hoặc D) \d{3} (3 chữ số) $ (kết thúc)
                if (inputId.matches("^[CD]\\d{3}$")) {
                    boolean isDuplicate = false;
                    for (int i = 0; i < currentSize; i++) {
                        if (existingPets[i].getId().equals(inputId)) {
                            isDuplicate = true;
                            break;
                        }
                    }
                    if (isDuplicate) {
                        System.out.println("Lỗi: Mã thú cưng đã tồn tại. Vui lòng nhập lại!");
                    } else {
                        this.id = inputId;
                        break; // Dữ liệu hợp lệ, thoát vòng lặp
                    }
                } else {
                    System.out.println("Lỗi: Mã phải gồm 4 ký tự, bắt đầu bằng C hoặc D, theo sau là 3 số.");
                }
            }

            // 2. Validate Tên (20 - 50 ký tự)
            while (true) {
                System.out.print("Nhập tên thú cưng (20-50 ký tự): ");
                String inputName = scanner.nextLine();
                if (inputName.length() >= 20 && inputName.length() <= 50) {
                    this.name = inputName;
                    break;
                } else {
                    System.out.println("Lỗi: Tên thú cưng phải từ 20 đến 50 ký tự. Bạn đang nhập " + inputName.length() + " ký tự.");
                }
            }

            // 3. Validate Tuổi (> 0)
            while (true) {
                System.out.print("Nhập tuổi thú cưng (>0): ");
                try {
                    int inputAge = Integer.parseInt(scanner.nextLine());
                    if (inputAge > 0) {
                        this.age = inputAge;
                        break;
                    } else {
                        System.out.println("Lỗi: Tuổi phải lớn hơn 0.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Lỗi: Vui lòng nhập một số nguyên hợp lệ.");
                }
            }
        }

        public void displayData() {
            System.out.println("Mã: " + id + " | Tên: " + name + " | Tuổi: " + age);
        }
    }

    public static class Dog extends Pet {
        public Dog() {}

        public Dog(String id, String name, int age) {
            super(id, name, age);
        }

        @Override
        public void speak() {
            System.out.println("Thú cưng [" + getName() + "] kêu: Gâu gâu");
        }
    }

    public static class Cat extends Pet {
        public Cat() {}

        public Cat(String id, String name, int age) {
            super(id, name, age);
        }

        @Override
        public void speak() {
            System.out.println("Thú cưng [" + getName() + "] kêu: Meo meo");
        }
    }

    public static class PetLogic {
        private Pet[] pets = new Pet[100];
        private int size = 0;

        public void displayAll() {
            if (size == 0) {
                System.out.println("=> Danh sách trống.");
                return;
            }
            System.out.println("--- DANH SÁCH THÚ CƯNG ---");
            for (int i = 0; i < size; i++) {
                pets[i].displayData();
            }
        }

        public void addPet(Scanner scanner) {
            if (size >= pets.length) {
                System.out.println("=> Lỗi: Bộ nhớ đã đầy.");
                return;
            }

            System.out.println("Chọn loại thú cưng muốn thêm (1. Chó | 2. Mèo): ");
            int type = Integer.parseInt(scanner.nextLine());

            Pet newPet;
            if (type == 1) {
                newPet = new Dog();
            } else if (type == 2) {
                newPet = new Cat();
            } else {
                System.out.println("=> Lựa chọn không hợp lệ.");
                return;
            }

            // Truyền mảng và size hiện tại để check trùng ID
            newPet.inputData(scanner, pets, size);
            pets[size] = newPet;
            size++;
            System.out.println("=> Thêm thú cưng thành công!");
        }

        public void makeThemSpeak() {
            if (size == 0) {
                System.out.println("=> Chưa có thú cưng nào để gọi.");
                return;
            }
            System.out.println("--- GỌI TIẾNG KÊU TẤT CẢ THÚ CƯNG ---");
            for (int i = 0; i < size; i++) {
                pets[i].speak(); // Đa hình (Polymorphism) hoạt động tại đây
            }
        }

        public void deletePet(Scanner scanner) {
            System.out.print("Nhập mã thú cưng cần xóa: ");
            String deleteId = scanner.nextLine();
            int deleteIndex = -1;

            for (int i = 0; i < size; i++) {
                if (pets[i].getId().equals(deleteId)) {
                    deleteIndex = i;
                    break;
                }
            }

            if (deleteIndex != -1) {
                for (int i = deleteIndex; i < size - 1; i++) {
                    pets[i] = pets[i + 1];
                }
                pets[size - 1] = null;
                size--;
                System.out.println("=> Đã xóa thú cưng!");
            } else {
                System.out.println("=> Không tìm thấy mã thú cưng.");
            }
        }

        public void searchPetByName(Scanner scanner) {
            System.out.print("Nhập tên thú cưng cần tìm: ");
            String searchName = scanner.nextLine().toLowerCase();
            boolean isFound = false;

            System.out.println("--- KẾT QUẢ TÌM KIẾM ---");
            for (int i = 0; i < size; i++) {
                if (pets[i].getName().toLowerCase().contains(searchName)) {
                    pets[i].displayData();
                    isFound = true;
                }
            }
            if (!isFound) System.out.println("=> Không có kết quả phù hợp.");
        }
    }
}
