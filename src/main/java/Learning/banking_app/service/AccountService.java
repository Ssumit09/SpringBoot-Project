package Learning.banking_app.service;
import Learning.banking_app.dto.AccountDto;
import Learning.banking_app.entity.Account;

public interface AccountService {
    AccountDto createAccount(AccountDto accountDto);

    AccountDto getAccountById(Long id);

    AccountDto deposit(Long id, Double amount);

}
