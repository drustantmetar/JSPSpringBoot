package com.example.demo.service;

import com.example.demo.dao.UserDao;
import com.example.demo.entity.entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class Users {

    @Autowired
    private UserDao userDao;

    public void saveTransaction(entity ember) {
        // Generate tranId (example: timestamp-based)
        ember.setTranId(System.currentTimeMillis());

        // Set current date
        ember.setTran_date(LocalDate.now());

        userDao.save(ember);
    }
}
