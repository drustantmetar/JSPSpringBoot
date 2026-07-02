package com.example.demo.entity;

import java.time.LocalDate;

public class entity {
    private long empId;
    private long tranId;
    private String name;
    private LocalDate tran_date;

    // Getters & Setters
    public long getEmpId() { return empId; }
    public void setEmpId(long empId) { this.empId = empId; }

    public long getTranId() { return tranId; }
    public void setTranId(long tranId) { this.tranId = tranId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getTran_date() { return tran_date; }
    public void setTran_date(LocalDate tran_date) { this.tran_date = tran_date; }
}
