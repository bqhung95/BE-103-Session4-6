import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class ManageStaffSalaries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng nhân viên: ");
        int n = Integer.parseInt(sc.nextLine());
        double[] salaries = new double[n];
        for(int i = 0; i < n; i++) {
            System.out.printf("Nhập lương nhân viên %d: ",(i + 1));
            salaries[i] = Double.parseDouble(sc.nextLine());
        }
        do{
            System.out.println("--- QUẢN LÍ LƯƠNG NHÂN VIÊN ---");
            System.out.println("1. Xem danh sách lương");
            System.out.println("2. Sắp xếp lương");
            System.out.println("3. Tìm kiếm lương cụ thể");
            System.out.println("4. Thống kê lương");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Danh sách lương nhân viên");
                    for(int i = 0; i < n; i++) {
                        System.out.printf("Nhân viên %d: %.1f\n",(i + 1),salaries[i]);
                    }
                    break;
                case 2:
                    do{
                        System.out.println("Chọn cách sắp xếp:");
                        System.out.println("1. Tăng dần");
                        System.out.println("2. Giảm dần");
                        choice = Integer.parseInt(sc.nextLine());
                        switch (choice) {
                            case 1:
                                for(int i = 0; i < n - 1; i++) {
                                    for(int j = i + 1; j < n; j++) {
                                        if(salaries[i] < salaries[j]) {}
                                        double temp = salaries[i];
                                        salaries[i] = salaries[j];
                                        salaries[j] = temp;
                                    }
                                }
                                System.out.print("Đã sắp xếp lương tăng dần:");
                                for(int i = 0; i < n; i++) {
                                    System.out.printf("Nhân viên %d: %.1f\n",(i + 1),salaries[i]);
                                }
                                break;

                            case 2:
                                for(int i = 0; i < n - 1; i++) {
                                    for(int j = i + 1; j < n; j++) {
                                        if(salaries[i] > salaries[j]) {}
                                        double temp = salaries[i];
                                        salaries[i] = salaries[j];
                                        salaries[j] = temp;
                                    }
                                }

                                System.out.println("Đã sắp xếp lương giảm dần: ");
                                for(int i = 0; i < n; i++) {
                                    System.out.printf("Nhân viên %d: %.1f\n",(i + 1),salaries[i]);
                                }
                                break;
                        }
                    }while(choice == 1 || choice == 2);
                    break;

                case 3:
                    int left = 0;
                    int right = n - 1;
                    int result = -1;
                    boolean found = false;
                    double numberSearch = 0;
                    System.out.print("Nhập luơng cần tìm: ");
                    numberSearch = Double.parseDouble(sc.nextLine());
                    for(int i = 0; i < n; i++) {
                        if(numberSearch  == salaries[i]) {
                            System.out.printf("Linear Search: đã tìm thấy %.1f tại vị trí %d\n",numberSearch,i);
                            found  = true;
                        }
                    }
                    if(!found) {
                        System.out.println("Binary Search (mảng tăng dần): ");
                    }

                    System.out.print("Linear Search: ");
                    while (left <= right) {
                        int mid = (left + right) / 2;

                        if(salaries[mid] == numberSearch) {
                            result = mid;
                            break;
                        }else if(salaries[mid] < numberSearch) {
                            left = mid + 1;
                        }else {
                            right = mid - 1;
                        }
                    }

                    if(result == -1) {
                        System.out.print("Không tìm thấy");
                    }else {
                        System.out.printf("Binary Sea: đã tìm thấy %.1f tại vị trí %d\n",numberSearch,result);
                    }
                    break;

                case 4:
                    double sum = 0;
                    double avg = 0;
                    int countAvgSalaries = 0;
                    double maxSalaries = Float.MIN_VALUE;
                    double minSalaries = Float.MAX_VALUE;

                    for(int i = 0; i < n; i++) {
                        sum += salaries[i];
                        if (salaries[i] > maxSalaries) {
                            maxSalaries = (double) salaries[i];
                        }
                        if (salaries[i] < minSalaries) {
                            minSalaries = (double) salaries[i];
                        }
                    }
                    avg = sum/n;
                    for(int i = 0; i < n; i++) {
                        if(salaries[i] > avg) {
                            countAvgSalaries++;
                        }
                    }

                    System.out.printf("Tổng lương: %.1f\n", sum);
                    System.out.println("Lương trung bình: " + avg);
                    System.out.println("Lương cao nhất: " + maxSalaries);
                    System.out.println("Lương thấp nhất: " + minSalaries);
                    System.out.println("Số nhân viên có lương trên trung bình: " +  countAvgSalaries);

                    break;

                case 5:
                    System.out.println("Thoát chương trình");
                    System.exit(0);
                    break;
            }
        }while(true);
    }
}