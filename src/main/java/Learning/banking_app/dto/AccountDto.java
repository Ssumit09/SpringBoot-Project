package Learning.banking_app.dto;

import lombok.Data;

@Data  // This automatically generate getter, setter, constructors
public class AccountDto {
    private String accountHolderName;
    private Double balance;
    private Long id;
}
