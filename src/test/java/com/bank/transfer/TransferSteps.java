package com.bank.transfer;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TransferSteps {
    private final TransferContext context;

    public TransferSteps(TransferContext context) {
        this.context = context;
    }

    @Given("the approval-free threshold is {amount}")
    public void setThreshold(BigDecimal threshold) {
        context.account = new Account(threshold);
    }

    @Given("a customer has already transferred {amount} today")
    public void alreadyTransferred(BigDecimal amount) {
        context.account.recordTransfer(amount);
    }

    @When("they issue a new transfer of {amount}")
    public void issueTransfer(BigDecimal amount) {
        context.transfer = context.account.issue(amount);
    }

    @Then("the transfer is {status}")
    public void assertTransferStatus(TransferStatus status) {
        assertEquals(status, context.transfer.status());
    }
}
