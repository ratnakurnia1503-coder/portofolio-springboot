package com.portofolio.portofolio_web.service;

import com.portofolio.portofolio_web.model.ContactMessage;
import com.portofolio.portofolio_web.model.Profile;
import com.portofolio.portofolio_web.model.Project;
import com.portofolio.portofolio_web.model.Skill;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PortfolioService {
    private final Profile profile;
    private final List<Skill> skills = new ArrayList<>();
    private final List<Project> projects = new ArrayList<>();
    private final List<ContactMessage> messages = new ArrayList<>();
    private long nextProjectId = 1;

    public PortfolioService() {
        // Silakan ganti bagian ini dengan data asli kamu nanti
        this.profile = new Profile(
                "Ratna Kurnia Wati",
                "202515047",
                "Teknologi Rekayasa Perangkat Lunak",
                "foto.jpg",
                "Halo! Saya mahasiswa TRPL yang tertarik pada pengembangan aplikasi web.",
                "Politeknik Kelapa Sawit Citra Widya Edukasi (2025 - Sekarang)",
                "ratnakurnia1503@gmail.com",
                "https://github.com/ratnakurnia1503-coder"
        );

        // Minimal 5 keahlian
        skills.add(new Skill("Java", "Menengah"));
        skills.add(new Skill("Spring Boot", "Menengah"));
        skills.add(new Skill("HTML & CSS", "Dasar"));
        skills.add(new Skill("JavaScript", "Dasar"));
        skills.add(new Skill("Git & GitHub", "Menengah"));

        // Minimal 3 proyek
        addProject(new Project(null, "Website Portofolio",
                "Portofolio pribadi menggunakan Spring Boot dan Thymeleaf.", "Java, Spring Boot, Bootstrap"));
        addProject(new Project(null, "Sawit Lestari Edu",
                "Rancangan antarmuka (UI/UX) aplikasi edu sawit dengan 13 layar interaktif.", "Figma"));
        addProject(new Project(null, "Inventori Minimarket",
                "Aplikasi untuk mencatat dan mengelola data stok barang minimarket.", "Java, MySQL (XAMPP)"));
    }

    public Profile getProfile() {
        return profile;
    }

    public List<Skill> getSkills() {
        return skills;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public Optional<Project> getProjectById(Long id) {
        return projects.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    public Project addProject(Project project) {
        project.setId(nextProjectId++);
        projects.add(project);
        return project;
    }

    public Optional<Project> updateProject(Long id, Project updated) {
        Optional<Project> existing = getProjectById(id);
        if (existing.isPresent()) {
            Project p = existing.get();
            p.setJudul(updated.getJudul());
            p.setDeskripsi(updated.getDeskripsi());
            p.setTeknologi(updated.getTeknologi());
        }
        return existing;
    }

    public boolean deleteProject(Long id) {
        return projects.removeIf(p -> p.getId().equals(id));
    }

    public ContactMessage saveMessage(ContactMessage message) {
        messages.add(message);
        return message;
    }
}