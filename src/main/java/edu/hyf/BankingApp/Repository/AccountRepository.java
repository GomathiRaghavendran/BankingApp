package edu.hyf.BankingApp.Repository;

import edu.hyf.BankingApp.Model.Account;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    @EntityGraph(attributePaths = {"customer", "transactions"})
    List<Account> findAll();

}

