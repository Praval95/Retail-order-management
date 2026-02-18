package com.example.retailorder.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="customer_code", nullable = false, unique = true)
    private String customerCode;

    private String firstName;
    private String lastName;

    @Column(unique = true)
    private String email;

    private String phone;
    private String address;
    private String city;
    private String state;
    private String pincode;

    private boolean isActive = true;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "customer")
    private List<Order> orders;

    public Customer() {}

    // Write all getters & setters (same pattern as Category)

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCustomerCode() { return customerCode; }
    public void setCustomerCode(String code) { this.customerCode = code; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String f) { this.firstName = f; }

    public String getLastName() { return lastName; }
    public void setLastName(String l) { this.lastName = l; }

    public String getEmail() { return email; }
    public void setEmail(String e) { this.email = e; }

    public String getPhone() { return phone; }
    public void setPhone(String p) { this.phone = p; }

    public String getAddress() { return address; }
    public void setAddress(String a) { this.address = a; }

    public String getCity() { return city; }
    public void setCity(String c) { this.city = c; }

    public String getState() { return state; }
    public void setState(String s) { this.state = s; }

    public String getPincode() { return pincode; }
    public void setPincode(String p) { this.pincode = p; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean a) { this.isActive = a; }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
