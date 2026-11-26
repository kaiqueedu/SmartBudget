import enums.IncomeSource;

import java.math.BigDecimal;

//Uma classe definida com record, ja contém os getters, setter, construtor, toString etc...
public record Income(String description, BigDecimal amount, IncomeSource incomeSource) {}
