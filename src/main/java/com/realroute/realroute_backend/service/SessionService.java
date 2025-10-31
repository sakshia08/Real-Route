package com.realroute.realroute_backend.service;

import com.realroute.realroute_backend.model.Session;
import com.realroute.realroute_backend.repository.SessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SessionService {

    @Autowired
    private SessionRepository sessionRepository;

    public List<Session> getAllSessionsForMentee(Long menteeId) {
        return sessionRepository.findByMenteeIdOrderByScheduledTimeDesc(menteeId);
    }

    public List<Session> getUpcomingSessions(Long menteeId) {
        return sessionRepository.findByMenteeIdAndStatus(menteeId, "UPCOMING");
    }

    public List<Session> getCompletedSessions(Long menteeId) {
        return sessionRepository.findByMenteeIdAndStatus(menteeId, "COMPLETED");
    }

    public Session bookSession(Session session) {
        session.setStatus("UPCOMING");
        return sessionRepository.save(session);
    }

    public Session updateSession(Long id, Session sessionDetails) {
        Session session = sessionRepository.findById(id).orElse(null);
        if (session != null) {
            session.setScheduledTime(sessionDetails.getScheduledTime());
            session.setDurationMinutes(sessionDetails.getDurationMinutes());
            session.setTopic(sessionDetails.getTopic());
            session.setStatus(sessionDetails.getStatus());
            return sessionRepository.save(session);
        }
        return null;
    }
}