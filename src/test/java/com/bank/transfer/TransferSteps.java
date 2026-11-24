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

    @Given("a customer has already transferred {amount} today")
    public void aCustomerHasAlreadyTransferredToday(BigDecimal amount) {
        context.customer().recordExecutedTransfer(amount);
    }

    @When("they issue a new transfer of {amount}")
    public void theyIssueANewTransferOf(BigDecimal amount) {
        context.transfer(context.customer().issueTransfer(amount));
    }

    @Then("the transfer is executed")
    public void theTransferIsExecuted() {
        assertEquals(TransferStatus.EXECUTED, context.transfer().status());
    }

    @Then("the transfer is pending approval")
    public void theTransferIsPendingApproval() {
        assertEquals(TransferStatus.PENDING_APPROVAL, context.transfer().status());
    }
}
