package com.portofolio.portofolio_web.model;

public class Profile {
    private String nama;
    private String nim;
    private String programStudi;
    private String foto;
    private String deskripsi;
    private String pendidikan;
    private String email;
    private String github;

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

    public String getNama() { return nama; }
    public String getNim() { return nim; }
    public String getProgramStudi() { return programStudi; }
    public String getFoto() { return foto; }
    public String getDeskripsi() { return deskripsi; }
    public String getPendidikan() { return pendidikan; }
    public String getEmail() { return email; }
    public String getGithub() { return github; }
}