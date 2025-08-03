package com.ra.projectJavaService.service;

import com.ra.projectJavaService.model.dto.request.MentorDTO;
import com.ra.projectJavaService.model.entity.Mentor;

import java.util.List;

public interface MentorService {
    List<Mentor> findAll();
    Mentor findById(Long id);
    Mentor add(MentorDTO mentor);
    Mentor update(MentorDTO mentor,Long id);
    void delete(Long id);
}
