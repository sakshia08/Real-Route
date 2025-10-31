package com.realroute.realroute_backend.controller;


import com.realroute.realroute_backend.model.Session;
import com.realroute.realroute_backend.service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
        import java.util.List;

@RestController
@RequestMapping("/api/sessions")
@CrossOrigin(origins = "*")
public class SessionController {

    @Autowired
    private SessionService sessionService;

    @GetMapping("/mentee/{menteeId}")
    public List<Session> getAllSessionsForMentee(@PathVariable Long menteeId) {
        return sessionService.getAllSessionsForMentee(menteeId);
    }

    @GetMapping("/mentee/{menteeId}/upcoming")
    public List<Session> getUpcomingSessions(@PathVariable Long menteeId) {
        return sessionService.getUpcomingSessions(menteeId);
    }

    @GetMapping("/mentee/{menteeId}/completed")
    public List<Session> getCompletedSessions(@PathVariable Long menteeId) {
        return sessionService.getCompletedSessions(menteeId);
    }

    @PostMapping
    public Session bookSession(@RequestBody Session session) {
        return sessionService.bookSession(session);
    }

    @PutMapping("/{id}")
    public Session updateSession(@PathVariable Long id, @RequestBody Session session) {
        return sessionService.updateSession(id, session);
    }
}