package com.banque.virement;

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

    @Given("le seuil sans validation est de {amount}")
    public void setThreshold(BigDecimal threshold) {
        context.account = new Account(threshold);
    }

    @Given("un client a déjà viré {amount} aujourd'hui")
    public void alreadyTransferred(BigDecimal amount) {
        context.account.recordTransfer(amount);
    }

    @When("il émet un nouveau virement de {amount}")
    public void issueTransfer(BigDecimal amount) {
        context.transfer = context.account.issue(amount);
    }

    @Then("le virement est {status}")
    public void assertTransferStatus(TransferStatus status) {
        assertEquals(status, context.transfer.status());
    }
}
