package com.lab.bankdevopslab;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    private String accountNo;
    private String owner;
    private long balance;

    public Account() {
    }

    public Account(String accountNo, String owner, long balance) {
        this.accountNo = accountNo;
        this.owner = owner;
        this.balance = balance;
    }

    public String getAccountNo() { return accountNo; }
    public String getOwner() { return owner; }
    public long getBalance() { return balance; }
}
