package br.com.account.account.repo;

import br.com.account.account.model.Account;
import br.com.account.account.model.Transaction;
import org.springframework.data.repository.ListCrudRepository;

public interface TransactionRepo extends ListCrudRepository<Transaction, Integer> {
}
