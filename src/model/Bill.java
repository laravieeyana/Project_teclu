/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 *
 * @author User
 */
public class Bill implements Serializable {

    private String taskId;
    private String description;
    private Double amount;
    private String date;
    private String due;
    private String status;

    private static final long serialVersionUID = 1L;

    public Bill() {
        this.status = "Pending";
        setDate();

    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getDate() {
        return date;
    }

    public void setDate() {
        LocalDate now = LocalDate.now();
        this.date = now.toString();
    }

    public String getDue() {
        return due;
    }

    public void setDue(String due) {
        this.due = due;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Bill{" + "taskId=" + taskId + ", description=" + description + ", amount=" + amount + ", date=" + date + ", due=" + due + ", status=" + status + '}';
    }

}
