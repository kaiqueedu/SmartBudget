import enums.ExpenseType;

import java.math.BigDecimal;

public class Expense {

    private String description;
    private ExpenseType type;
    private BigDecimal amount;


    public Expense(String description, ExpenseType type, BigDecimal amount){
        this.description = description;
        this.type = type;
        this.amount = amount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public ExpenseType getType() {
        return type;
    }

    public void setType(ExpenseType type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Expense{" +
                "description='" + description + '\'' +
                ", type=" + type +
                ", amount=" + amount +
                '}';
    }
}
