package com.example.eventmanagementsystem;

public class BookingModel {
    String bookingId,name,email,mobileNumber,occasionType,numberOfPersons,bookingTime,bookingDate,address,status;

    public BookingModel() {

    }

    public BookingModel(String bookingId, String name, String email, String mobileNumber, String occasionType, String numberOfPersons, String bookingTime, String bookingDate, String address, String status) {
        this.bookingId = bookingId;
        this.name = name;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.occasionType = occasionType;
        this.numberOfPersons = numberOfPersons;
        this.bookingTime = bookingTime;
        this.bookingDate = bookingDate;
        this.address = address;
        this.status = status;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getOccasionType() {
        return occasionType;
    }

    public void setOccasionType(String occasionType) {
        this.occasionType = occasionType;
    }

    public String getNumberOfPersons() {
        return numberOfPersons;
    }

    public void setNumberOfPersons(String numberOfPersons) {
        this.numberOfPersons = numberOfPersons;
    }

    public String getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(String bookingTime) {
        this.bookingTime = bookingTime;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
