package vn.edu.rikkei.session08.ex05;

public class Account {
    private static int autoId = 1001;
    private String accountNumber;
    private String customerName;
    private double balance;

    public Account(String customerName, double balance) {
        this.accountNumber = "ACC-" + autoId;
        this.customerName = customerName;
        this.balance = balance;
        autoId++;
    }

    public void displayAccount() {
        System.out.printf("""
                | Mã TK: %-8s | Chủ TK: %-28s|
                | -> Số dư hiện tại: %,.0f VNĐ                      |
                """,
                this.accountNumber,
                this.customerName,
                this.balance);
    }
}
