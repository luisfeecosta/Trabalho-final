package com.ecommerce.currency.repository;

import com.ecommerce.currency.model.Currency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CurrencyRepository extends JpaRepository<Currency, Long> {
    Currency findByFromAndTo(String from, String to);
}
