package br.com.account.account.repo;

import br.com.account.account.model.Account;
import org.springframework.data.repository.ListCrudRepository;

public interface AccountRepo extends ListCrudRepository<Account, Integer> {

}
