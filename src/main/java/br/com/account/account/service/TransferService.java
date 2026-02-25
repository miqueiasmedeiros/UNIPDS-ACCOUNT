package br.com.account.account.service;

import br.com.account.account.dto.TransferDTO;
import br.com.account.account.exception.InvalidAccountException;
import br.com.account.account.exception.InvalidBalanceAccontException;
import br.com.account.account.model.Account;
import br.com.account.account.model.Transaction;
import br.com.account.account.repo.AccountRepo;
import br.com.account.account.repo.TransactionRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TransferService implements ITransferService{

    private final AccountRepo accountRepo;
    private final TransactionRepo transactionRepo;

    public TransferService(AccountRepo accountRepo, TransactionRepo transactionRepo) {
        super();
        this.accountRepo = accountRepo;
        this.transactionRepo = transactionRepo;
    }

    @Override
    @Transactional
    public Transaction transferValues(TransferDTO transferDTO) {
        Account src = accountRepo.findById(transferDTO.debitAccountNumber())
                .orElseThrow(()-> new InvalidAccountException("Account # "+transferDTO.debitAccountNumber()+" does not exists"));
        Account dst = accountRepo.findById(transferDTO.creditAccountNumber())
                .orElseThrow(()-> new InvalidAccountException("Account # "+transferDTO.creditAccountNumber()+" does not exists"));
        
        dst.setBalance(dst.getBalance() + transferDTO.amount());
        accountRepo.save(dst);
        System.out.println("Account "+dst.getNumber()+" New Balance $ "+dst.getBalance());
        src.setBalance(src.getBalance() - transferDTO.amount());
        accountRepo.save(src);
        System.out.println("Account "+src.getNumber()+" New Balance $ "+src.getBalance());

        Transaction transaction = new Transaction();
        transaction.setDebitAccount(src);
        transaction.setCreditAccount(dst);
        transaction.setAmount(transferDTO.amount());
        transaction.setTimestamp(LocalDateTime.now());
        return transactionRepo.save(transaction);
    }
}
