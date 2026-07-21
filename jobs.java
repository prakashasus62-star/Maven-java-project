package rest.jobs;

import java.time.LocalDate;

public class jobs {
    private int jobcard;
    private String customerName;
    private long contact;
    private String vehicle;
    private String engineer;
    private java.time.LocalDate date;
    private String complaints;
    private double tentativeBill;
    public int getJobcard() {
        return jobcard;
    }
    public void setJobcard(int jobcard) {
        this.jobcard = jobcard;
    }
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    public long getContact() {
        return contact;
    }
    public void setContact(long contact) {
        this.contact = contact;
    }
    public String getVehicle() {
        return vehicle;
    }
    public void setVehicle(String vehicle) {
        this.vehicle = vehicle;
    }
    public String getEngineer() {
        return engineer;
    }
    public void setEngineer(String engineer) {
        this.engineer = engineer;
    }
    public java.time.LocalDate getDate() {
        return date;
    }
    public void setDate(java.time.LocalDate date) {
        this.date = date;
    }
    public String getComplaints() {
        return complaints;
    }
    public jobs(String customerName, long contact, String vehicle, String engineer, LocalDate date, String complaints,
            double tentativeBill, String status) {
        this.customerName = customerName;
        this.contact = contact;
        this.vehicle = vehicle;
        this.engineer = engineer;
        this.date = date;
        this.complaints = complaints;
        this.tentativeBill = tentativeBill;
        this.status = status;
    }
    public void setComplaints(String complaints) {
        this.complaints = complaints;
    }
    public double getTentativeBill() {
        return tentativeBill;
    }
    public void setTentativeBill(double tentativeBill) {
        this.tentativeBill = tentativeBill;
    }
    public double getActualBill() {
        return actualBill;
    }
    public void setActualBill(double actualBill) {
        this.actualBill = actualBill;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    private double actualBill;
    private String status;
}
