package com.portofolio.portofolio_web.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "skills")
public class Skill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nama;
    private String tingkat;

    public Skill() {}

    public Skill(String nama, String tingkat) {
        this.nama = nama;
        this.tingkat = tingkat;
    }

    public Long getId() { return id; }
    public String getNama() { return nama; }
    public String getTingkat() { return tingkat; }
}