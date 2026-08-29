package vn.edu.rikkei.session08.ex05;

public class Main {
    public static void main(String[] args) {

        System.out.println("""
                --- MỞ 3 TÀI KHOẢN NGÂN HÀNG MỚI ---
                KH1: "Nguyễn Văn An", số dư 5000000
                KH2: "Trần Thị Hoa", số dư 12000000
                KH3: "Lê Văn Bình", số dư 3500000
                """);

        Account[] accounts = new Account[3];

        accounts[0] = new Account("Nguyễn Văn An", 5000000);
        accounts[1] = new Account("Trần Thị Hoa", 12000000);
        accounts[2] = new Account("Lê Văn Bình", 3500000);

        System.out.print("""
                +-------------------------------------------------------+
                |            DANH SÁCH TÀI KHOẢN MỞ MỚI (AUTO ID)       |
                +-------------------------------------------------------+
                """);

        for (int i = 0; i < accounts.length; i++) {
            accounts[i].displayAccount();
            if (i == accounts.length - 1) {
                System.out.print("""
                        +-------------------------------------------------------+
                        """);
            } else {
                System.out.print("""
                        |-------------------------------------------------------|
                        """);
            }
        }

    }
}
