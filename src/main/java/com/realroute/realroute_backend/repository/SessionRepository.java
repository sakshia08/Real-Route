package com.realroute.realroute_backend.repository;


import com.realroute.realroute_backend.model.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SessionRepository extends JpaRepository<Session, Long> {
    List<Session> findByMenteeIdOrderByScheduledTimeDesc(Long menteeId);
    List<Session> findByMenteeIdAndStatus(Long menteeId, String status);
    List<Session> findByMentorId(Long mentorId);
}
