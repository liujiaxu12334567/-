package com.project;

import java.util.Random;

public class BankAccount {
    private int accountId; // 主关键字
    private String accountNumber;
    private String ownerName;
    private String accountType;
    private double balance;
    private int openYear;

    public BankAccount(int accountId, String accountNumber, String ownerName, String accountType, double balance, int openYear) {
        this.accountId = accountId;
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.accountType = accountType;
        this.balance = balance;
        this.openYear = openYear;
    }

    public int getAccountId() { return accountId; }
    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName() { return ownerName; }
    public String getAccountType() { return accountType; }
    public double getBalance() { return balance; }
    public int getOpenYear() { return openYear; }

    public static BankAccount random(Random rnd) {
        int id = rnd.nextInt(90000) + 10000;
        String accountNumber = "6217" + String.format("%012d", rnd.nextInt(1000000000));
        String[] surnames = {"张", "李", "王", "刘", "陈", "杨", "赵", "黄"};
        String[] firstNames = {"伟", "芳", "娜", "强", "磊", "军", "敏", "静"};
        String ownerName = surnames[rnd.nextInt(surnames.length)] + firstNames[rnd.nextInt(firstNames.length)];
        String[] types = {"储蓄卡", "信用卡", "借记卡", "定期账户", "活期账户", "理财账户"};
        String accountType = types[rnd.nextInt(types.length)];
        double balance = 1000 + rnd.nextDouble() * 99000;
        int openYear = 2010 + rnd.nextInt(14);
        return new BankAccount(id, accountNumber, ownerName, accountType, Math.round(balance * 100.0) / 100.0, openYear);
    }

    @Override
    public String toString() {
        return String.format("BankAccount{id=%d, number='%s', owner='%s', type='%s', balance=%.2f, year=%d}",
                accountId, accountNumber, ownerName, accountType, balance, openYear);
    }
}
