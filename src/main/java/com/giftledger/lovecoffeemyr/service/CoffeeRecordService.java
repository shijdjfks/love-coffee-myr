package com.giftledger.lovecoffeemyr.service;

import com.giftledger.lovecoffeemyr.entity.CoffeeRecord;
import com.giftledger.lovecoffeemyr.repository.CoffeeRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CoffeeRecordService {

    @Autowired
    private CoffeeRecordRepository repository;

    public CoffeeRecord save(CoffeeRecord record) {
        if (record.getRating() != null && (record.getRating() < 1 || record.getRating() > 10)) {
            throw new IllegalArgumentException("评分必须在 1 到 10 之间");
        }
        return repository.save(record);
    }

    public List<CoffeeRecord> findAll() {
        return repository.findAll();
    }

    public Optional<CoffeeRecord> findById(Long id) {
        return repository.findById(id);
    }

    public CoffeeRecord update(Long id, CoffeeRecord newData) {
        return repository.findById(id).map(record -> {
            record.setName(newData.getName());
            record.setOrigin(newData.getOrigin());
            record.setRoastLevel(newData.getRoastLevel());
            record.setFlavorNotes(newData.getFlavorNotes());
            record.setRating(newData.getRating());
            record.setComment(newData.getComment());
            return repository.save(record);
        }).orElseThrow(() -> new RuntimeException("要更新的咖啡记录不存在，id: " + id));
    }

    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("要删除的记录不存在，id: " + id);
        }
        repository.deleteById(id);
    }
}