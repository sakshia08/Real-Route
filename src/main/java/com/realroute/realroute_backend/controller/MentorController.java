package com.realroute.realroute_backend.controller;


import com.realroute.realroute_backend.model.Mentor;
import com.realroute.realroute_backend.service.MentorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
        import java.util.List;

@RestController
@RequestMapping("/api/mentors")
@CrossOrigin(origins = "*")
public class MentorController {

    @Autowired
    private MentorService mentorService;

    @GetMapping
    public List<Mentor> getAllMentors() {
        return mentorService.getAllMentors();
    }

    @GetMapping("/industry/{industry}")
    public List<Mentor> getMentorsByIndustry(@PathVariable String industry) {
        return mentorService.getMentorsByIndustry(industry);
    }

    @GetMapping("/{id}")
    public Mentor getMentorById(@PathVariable Long id) {
        return mentorService.getMentorById(id);
    }

    @GetMapping("/search")
    public List<Mentor> searchMentors(@RequestParam String query) {
        return mentorService.searchMentors(query);
    }
}
