package com.giftledger.lovecoffeemyr.controller;

import com.giftledger.lovecoffeemyr.entity.CoffeeRecord;
import com.giftledger.lovecoffeemyr.service.CoffeeRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // 标记为 REST 控制器，会自动将返回对象转为 JSON
@RequestMapping("/api/coffee-records") // 该类下所有接口的 URL 前缀
public class CoffeeRecordController {

    @Autowired
    private CoffeeRecordService service;

    // POST 请求，创建咖啡记录
    @PostMapping
    public ResponseEntity<CoffeeRecord> create(@RequestBody CoffeeRecord record) {
        CoffeeRecord saved = service.save(record);
        return new ResponseEntity<>(saved, HttpStatus.CREATED); // 返回 201 Created
    }

    // GET 请求，获取所有记录
    @GetMapping
    public List<CoffeeRecord> getAll() {
        return service.findAll();
    }

    // GET 请求，获取单条记录
    @GetMapping("/{id}")
    public ResponseEntity<CoffeeRecord> getOne(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)          // 找到返回 200 + 数据
                .orElse(ResponseEntity.notFound().build()); // 找不到返回 404
    }

    // PUT 请求，更新记录（也可用 PATCH 做部分更新，但这里用 PUT）
    @PutMapping("/{id}")
    public ResponseEntity<CoffeeRecord> update(@PathVariable Long id, @RequestBody CoffeeRecord record) {
        try {
            CoffeeRecord updated = service.update(id, record);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE 请求，删除记录
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            service.deleteById(id);
            return ResponseEntity.noContent().build(); // 204 No Content
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}