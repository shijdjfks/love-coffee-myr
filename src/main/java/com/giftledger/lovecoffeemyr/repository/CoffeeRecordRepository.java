package com.giftledger.lovecoffeemyr.repository;

import com.giftledger.lovecoffeemyr.entity.CoffeeRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CoffeeRecordRepository extends JpaRepository<CoffeeRecord, Long> {
}