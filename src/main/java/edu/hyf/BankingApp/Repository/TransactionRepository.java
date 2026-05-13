package edu.hyf.BankingApp.Repository;


import edu.hyf.BankingApp.Model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

}
