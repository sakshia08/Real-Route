package com.realroute.realroute_backend.service;


import com.realroute.realroute_backend.model.Mentor;
import com.realroute.realroute_backend.repository.MentorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MentorService {

    @Autowired
    private MentorRepository mentorRepository;

    public List<Mentor> getAllMentors() {
        return mentorRepository.findAll();
    }

    public List<Mentor> getMentorsByIndustry(String industry) {
        if (industry.equalsIgnoreCase("all")) {
            return getAllMentors();
        }
        return mentorRepository.findByIndustry(industry);
    }

    public Mentor getMentorById(Long id) {
        return mentorRepository.findById(id).orElse(null);
    }

    public List<Mentor> searchMentors(String query) {
        return mentorRepository.findByNameContainingIgnoreCase(query);
    }
}
