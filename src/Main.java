//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MediaLibrary library = new MediaLibrary();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 媒体库管理系统 ===");
            System.out.println("1. 添加物品");
            System.out.println("2. 查询物品");
            System.out.println("3. 显示物品库");
            System.out.println("4. 编辑物品");
            System.out.println("5. 删除物品");
            System.out.println("6. 统计信息");
            System.out.println("7. 退出");
            System.out.print("请选择功能 (1-7): ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // 处理换行符

            switch (choice) {
                case 1: // 添加物品
                    addItem(library, scanner);
                    break;
                case 2: // 查询物品
                    findItem(library, scanner);
                    break;
                case 3: // 显示物品库
                    library.printAllItems();
                    break;
                case 4: // 编辑物品
                    bianjiItem(library, scanner);
                    break;
                case 5: // 删除物品
                    deleteItem(library, scanner);
                    break;
                case 6: // 统计信息
                    library.tongji();
                    break;
                case 7: // 退出
                    System.out.println("退出程序！");
                    return;
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    // 添加物品
    private static void addItem(MediaLibrary library, Scanner scanner) {
        System.out.println("\n=== 添加物品 ===");
        System.out.println("1. 图书");
        System.out.println("2. 视频光盘");
        System.out.println("3. 图画");
        System.out.print("请选择物品类别 (1-3): ");
        int typeChoice = scanner.nextInt();
        scanner.nextLine(); // 处理换行符

        System.out.print("请输入编号: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("请输入标题: ");
        String title = scanner.nextLine();

        System.out.print("请输入作者: ");
        String author = scanner.nextLine();

        System.out.print("请输入评级 (未评级/一般/成人/儿童): ");
        String rating = scanner.nextLine();

        switch (typeChoice) {
            case 1: // 图书
                System.out.print("请输入出版社: ");
                String publisher = scanner.nextLine();

                System.out.print("请输入ISBN号: ");
                String isbn = scanner.nextLine();

                System.out.print("请输入页数: ");
                int pages = scanner.nextInt();
                scanner.nextLine();

                Book book = new Book(id, title, author, rating, publisher, isbn, pages);
                if (library.addItem(book)) {
                    System.out.println("图书添加成功！");
                } else {
                    System.out.println("添加失败！");
                }
                break;
            case 2: // 视频光盘
                System.out.print("请输入出品者: ");
                String chupingfang = scanner.nextLine();

                System.out.print("请输入出品年份: ");
                int year = scanner.nextInt();
                scanner.nextLine();

                System.out.print("请输入视频时长（分钟）: ");
                int time = scanner.nextInt();
                scanner.nextLine();

                DVD dvd = new DVD(id, title, author, rating, chupingfang, year, time);
                if (library.addItem(dvd)) {
                    System.out.println("视频光盘添加成功！");
                } else {
                    System.out.println("添加失败！");
                }
                break;
            case 3: // 图画
                System.out.print("请输入出品国籍: ");
                String country = scanner.nextLine();

                System.out.print("请输入长度（厘米）: ");
                int length = scanner.nextInt();
                scanner.nextLine();

                System.out.print("请输入宽度（厘米）: ");
                int width = scanner.nextInt();
                scanner.nextLine();

                Picture picture = new Picture(id, title, author, rating, country, length, width);
                if (library.addItem(picture)) {
                    System.out.println("图画添加成功！");
                } else {
                    System.out.println("添加失败！");
                }
                break;
            default:
                System.out.println("无效选择！");
        }
    }

    // 查询物品
    private static void findItem(MediaLibrary library, Scanner scanner) {
        System.out.println("\n=== 查询物品 ===");
        System.out.println("1. 按标题查询");
        System.out.println("2. 按编号查询");
        System.out.println("3. 按类别查询");
        System.out.print("请选择查询方式 (1-3): ");
        int searchChoice = scanner.nextInt();
        scanner.nextLine();

        switch (searchChoice) {
            case 1: // 按标题查询
                System.out.print("请输入标题: ");
                String title = scanner.nextLine();
                MediaItem itemByTitle = library.findTitle(title);
                if (itemByTitle != null) {
                    System.out.println(itemByTitle);
                }
                break;
            case 2: // 按编号查询
                System.out.print("请输入编号: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                MediaItem itemById = library.findId(id);
                if (itemById != null) {
                    System.out.println(itemById);
                }
                break;
            case 3: // 按类别查询
                System.out.print("请输入类别 (Book/DVD/Picture): ");
                String type = scanner.nextLine();
                var itemsByType = library.findlei(type);
                if (!itemsByType.isEmpty()) {
                    itemsByType.forEach(System.out::println);
                }
                break;
            default:
                System.out.println("无效选择！");
        }
    }

    // 编辑物品
    private static void bianjiItem(MediaLibrary library, Scanner scanner) {
        System.out.println("\n=== 编辑物品 ===");
        System.out.print("请输入要编辑的物品编号: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        MediaItem item = library.findId(id);
        if (item == null) {
            System.out.println("该编号不存在！");
            return;
        }

        System.out.println("当前物品信息: " + item);
        System.out.print("请输入新的标题: ");
        String newTitle = scanner.nextLine();
        item.setTitle(newTitle);

        System.out.print("请输入新的作者: ");
        String newAuthor = scanner.nextLine();
        item.setAuthor(newAuthor);

        System.out.print("请输入新的评级 (未评级/一般/成人/儿童): ");
        String newRating = scanner.nextLine();
        item.setRating(newRating);

        if (library.gaiItem(item)) {
            System.out.println("物品信息更新成功！");
        } else {
            System.out.println("更新失败！");
        }
    }

    // 删除物品
    private static void deleteItem(MediaLibrary library, Scanner scanner) {
        System.out.println("\n=== 删除物品 ===");
        System.out.print("请输入要删除的物品编号: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (library.deletebiao(id)) {
            System.out.println("删除成功！");
        } else {
            System.out.println("删除失败，可能编号不存在！");
        }
    }
}
