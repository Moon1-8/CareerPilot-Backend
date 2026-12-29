package com.careerpilot.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.careerpilot.entity.Resume;
import com.careerpilot.entity.User;
import com.careerpilot.repository.ResumeRepository;
import com.careerpilot.repository.UserRepository;

@Service
public class ResumeService {

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private UserRepository userRepository;

    private final String uploadDirectory = "uploads/resumes/";

    public Resume uploadResume(MultipartFile file) throws IOException {

        if (file == null || file.isEmpty()) {
            throw new RuntimeException("Please select a file.");
        }

        if (!"application/pdf".equalsIgnoreCase(file.getContentType())
                || !file.getOriginalFilename().toLowerCase().endsWith(".pdf")) {
            throw new RuntimeException("Only PDF files are allowed.");
        }

        if (file.getSize() > 5 * 1024 * 1024) {
            throw new RuntimeException("File size must be less than 5 MB.");
        }

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found."));

        Path directory = Paths.get(uploadDirectory);
        Files.createDirectories(directory);

        String storedFileName = UUID.randomUUID() + ".pdf";
        Path filePath = directory.resolve(storedFileName);

        Files.copy(file.getInputStream(), filePath,
                StandardCopyOption.REPLACE_EXISTING);

        Resume resume = new Resume();
        resume.setFileName(file.getOriginalFilename());
        resume.setFileType("application/pdf");
        resume.setFilePath(filePath.toString());
        resume.setUser(user);

        return resumeRepository.save(resume);
    }
    
    public List<Resume> getAllResumes() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        return resumeRepository.findByUserEmail(email);
    }
    
    public String deleteResume(Long id) throws IOException {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        Resume resume = resumeRepository.findByIdAndUserEmail(id, email)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        Path filePath = Paths.get(resume.getFilePath());

        Files.deleteIfExists(filePath);

        resumeRepository.delete(resume);

        return "Resume deleted successfully!";
    }
    
    public Resume getResumeForDownload(Long id) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        return resumeRepository.findByIdAndUserEmail(id, email)
                .orElseThrow(() -> new RuntimeException("Resume not found"));
    }
}