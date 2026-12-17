package com.hrish.invoicemanagement.dto.invoice;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public class InvoiceRequestDTO {
    @NotNull(message = "Invoice date is required")
    private LocalDate invoiceDate;
    @NotNull(message = "Due date is required")
    private LocalDate dueDate;
    @DecimalMin(value = "0.00", message = "Discount cannot be negative")
    private BigDecimal discount;
    @DecimalMin(value = "0.00", message = "Tax Rate cannot be negative")
    private BigDecimal taxRate;
    @NotNull(message = "Customer selection is required")
    private Long customerId;

    public InvoiceRequestDTO() {
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }
    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }
    public LocalDate getDueDate() {
        return dueDate;
    }
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    public BigDecimal getDiscount() {
        return discount;
    }
    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }
    public BigDecimal getTaxRate() {
        return taxRate;
    }
    public void setTaxRate(BigDecimal taxRate) {
        this.taxRate = taxRate;
    }
    public Long getCustomerId() {
        return customerId;
    }
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
}
