package com.portofolio.portofolio_web.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "profiles")
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nama;
    private String nim;
    private String programStudi;
    private String foto;
    private String deskripsi;
    private String pendidikan;
    private String email;
    private String github;

    public Profile() {}

    public Profile(String nama, String nim, String programStudi, String foto,
                   String deskripsi, String pendidikan, String email, String github) {
        this.nama = nama;
        this.nim = nim;
        this.programStudi = programStudi;
        this.foto = foto;
        this.deskripsi = deskripsi;
        this.pendidikan = pendidikan;
        this.email = email;
        this.github = github;
    }

    public Long getId() { return id; }
    public String getNama() { return nama; }
    public String getNim() { return nim; }
    public String getProgramStudi() { return programStudi; }
    public String getFoto() { return foto; }
    public String getDeskripsi() { return deskripsi; }
    public String getPendidikan() { return pendidikan; }
    public String getEmail() { return email; }
    public String getGithub() { return github; }
}