package Learning.banking_app.service.implementation;

import Learning.banking_app.dto.AccountDto;
import Learning.banking_app.entity.Account;
import Learning.banking_app.mapper.AccountMapper;
import Learning.banking_app.repository.AccountRepository;
import Learning.banking_app.service.AccountService;
import org.springframework.stereotype.Service;


@Service
public class AccountServiceImpl  implements AccountService {

    private AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }
    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account=AccountMapper.mapToAccount(accountDto);
        Account savedAccount=accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto getAccountById(Long id) {
        Account account=accountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account not found"));

        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public AccountDto deposit(Long id, Double amount) {

        Account account=accountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account not found"));

        double total=account.getBalance()+amount;
        account.setBalance(total);
        Account savedAccount=accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

}
