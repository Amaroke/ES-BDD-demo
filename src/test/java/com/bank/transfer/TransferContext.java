package com.bank.transfer;

public class TransferContext {

    private final Customer customer = new Customer();
    private Transfer transfer;

    public Customer customer() {
        return customer;
    }

    public Transfer transfer() {
        return transfer;
    }

    public void transfer(Transfer transfer) {
        this.transfer = transfer;
    }
}
