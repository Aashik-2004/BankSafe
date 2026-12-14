package com.edutech.progressive.repository;

import com.edutech.progressive.entity.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

@Repository
public interface TransactionRepository
        extends JpaRepository<Transactions, Integer> {

    @Query("SELECT t FROM Transactions t WHERE t.account.accountId = :accountId")
    List<Transactions> findByAccountsAccountId(
            @Param("accountId") int accountId);

    @Modifying
    @Transactional
    @Query("DELETE FROM Transactions t WHERE t.account.accountId = :accountId")
    void deleteByAccountId(@Param("accountId") int accountId);

    @Modifying
    @Transactional
    @Query("DELETE FROM Transactions t WHERE t.account.accountId IN " +
           "(SELECT a.accountId FROM Accounts a WHERE a.customer.customerId = :customerId)")
    void deleteByCustomerId(@Param("customerId") int customerId);
}