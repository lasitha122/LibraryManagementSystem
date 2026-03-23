package com.mycompany.library_management_system;

public class Member {
    private String memberId;
    private String name;
    private String contactNumber;
    private String address;
    private String email;

    public Member(String memberId, String name, String contactNumber, String address, String email) {
        this.memberId = memberId;
        this.name = name;
        this.contactNumber = contactNumber;
        this.address = address;
        this.email = email;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Member ID: " + memberId + ", Name: " + name +
                ", Contact: " + contactNumber + ", Address: " + address +
                ", Email: " + email;
    }
}
