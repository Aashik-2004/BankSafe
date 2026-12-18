package com.edutech.progressive.repository;
 
import com.edutech.progressive.entity.CreditCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
 
@Repository
public interface CreditCardRepository
        extends JpaRepository<CreditCard, Long> {
 
}