import enums.ExpenseType;
import enums.IncomeSource;

void main() {

    IO.println("My Financial Management");

    //Para representação monetária, usar new BigDecimal("850.5") para manter a integridade de valores quebrados
    List<Expense> expenses = new ArrayList<>(List.of(
            new Expense("Financiamento Ap", ExpenseType.FIXED, new BigDecimal("850")),
            new Expense("Financiamento Carro", ExpenseType.FIXED, new BigDecimal("950"))));

    expenses.add(new Expense("Combustível", ExpenseType.VARIABLE, new BigDecimal("300")));

    Income salary = new Income("Salary - December", new BigDecimal("2800"), IncomeSource.MONTHLY_SALARY);

    // for-each
    for(Expense expense : expenses){
        IO.println(expense);
    }

    IO.println(salary);

}

