package com.portofolio.portofolio_web.service;

import com.portofolio.portofolio_web.model.ContactMessage;
import com.portofolio.portofolio_web.model.Profile;
import com.portofolio.portofolio_web.model.Project;
import com.portofolio.portofolio_web.model.Skill;
import com.portofolio.portofolio_web.repository.ContactMessageRepository;
import com.portofolio.portofolio_web.repository.ProfileRepository;
import com.portofolio.portofolio_web.repository.ProjectRepository;
import com.portofolio.portofolio_web.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PortfolioService {
    private final ProfileRepository profileRepository;
    private final SkillRepository skillRepository;
    private final ProjectRepository projectRepository;
    private final ContactMessageRepository contactMessageRepository;

    public PortfolioService(ProfileRepository profileRepository,
                            SkillRepository skillRepository,
                            ProjectRepository projectRepository,
                            ContactMessageRepository contactMessageRepository) {
        this.profileRepository = profileRepository;
        this.skillRepository = skillRepository;
        this.projectRepository = projectRepository;
        this.contactMessageRepository = contactMessageRepository;

        if (profileRepository.count() == 0) {
            profileRepository.save(new Profile(
                    "Ratna Kurnia Wati",
                    "202515047",
                    "Teknologi Rekayasa Perangkat Lunak",
                    "foto.jpg",
                    "Halo! Saya mahasiswa TRPL yang tertarik pada pengembangan aplikasi web.",
                    "Politeknik Kelapa Sawit Citra Widya Edukasi (2025 - Sekarang)",
                    "ratnakurnia1503@gmail.com",
                    "https://github.com/ratnakurnia1503-coder"
            ));
        }

        if (skillRepository.count() == 0) {
            skillRepository.saveAll(List.of(
                new Skill("Java", "Menengah"),
                new Skill("Spring Boot", "Menengah"),
                new Skill("HTML & CSS", "Dasar"),
                new Skill("JavaScript", "Dasar"),
                new Skill("Git & GitHub", "Menengah")
            ));
        }

        if (projectRepository.count() == 0) {
            projectRepository.saveAll(List.of(
                    new Project(null, "Website Portofolio",
                            "Portofolio pribadi menggunakan Spring Boot dan Thymeleaf.", "Java, Spring Boot, Bootstrap"),
                    new Project(null, "Sawit Lestari Edu",
                            "Rancangan antarmuka (UI/UX) aplikasi edu sawit dengan 13 layar interaktif.", "Figma"),
                    new Project(null, "Inventori Minimarket",
                            "Aplikasi untuk mencatat dan mengelola data stok barang minimarket.", "Java, MySQL (XAMPP)")
            ));
        }
    }

    public Profile getProfile() {
        return profileRepository.findFirstByOrderByIdAsc()
                .orElseThrow(() -> new IllegalStateException("Data profil belum tersedia"));
    }

    public List<Skill> getSkills() {
        return skillRepository.findAllByOrderByIdAsc();
    }

    public List<Project> getProjects() {
        return projectRepository.findAll();
    }

    public Optional<Project> getProjectById(Long id) {
        return projectRepository.findById(id);
    }

    public Project addProject(Project project) {
        project.setId(null);
        return projectRepository.save(project);
    }

    public Optional<Project> updateProject(Long id, Project updated) {
        Optional<Project> existing = getProjectById(id);
        if (existing.isPresent()) {
            Project p = existing.get();
            p.setJudul(updated.getJudul());
            p.setDeskripsi(updated.getDeskripsi());
            p.setTeknologi(updated.getTeknologi());
            return Optional.of(projectRepository.save(p));
        }
        return existing;
    }

    public boolean deleteProject(Long id) {
        if (!projectRepository.existsById(id)) {
            return false;
        }
        projectRepository.deleteById(id);
        return true;
    }

    public ContactMessage saveMessage(ContactMessage message) {
        message.setId(null);
        return contactMessageRepository.save(message);
    }
}