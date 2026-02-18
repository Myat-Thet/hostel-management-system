package com.hostel.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "hostel_owners")
public class HostelOwner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column
    private String phone;
    
    @OneToOne(cascade = CascadeType.ALL)
    private AuthUser authUser;

    // Constructors
    public HostelOwner() {}

    public HostelOwner(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
