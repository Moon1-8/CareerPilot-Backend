package com.careerpilot.controller;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.careerpilot.entity.Resume;
import com.careerpilot.service.ResumeService;

@RestController
@RequestMapping("/api/resumes")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Resume> uploadResume(
            @RequestParam("file") MultipartFile file) throws IOException {

        Resume resume = resumeService.uploadResume(file);

        return ResponseEntity.ok(resume);
    }
    
    @GetMapping("/all")
    public ResponseEntity<List<Resume>> getAllResumes() {

        return ResponseEntity.ok(resumeService.getAllResumes());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteResume(@PathVariable Long id)
            throws IOException {

        return ResponseEntity.ok(resumeService.deleteResume(id));
    }
    @GetMapping("/download/{id}")
    public ResponseEntity<Resource> downloadResume(@PathVariable Long id)
            throws IOException {

        Resume resume = resumeService.getResumeForDownload(id);

        Path path = Paths.get(resume.getFilePath());

        Resource resource = new UrlResource(path.toUri());

        if (!resource.exists() || !resource.isReadable()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + resume.getFileName() + "\"")
                .body(resource);
    }
}
