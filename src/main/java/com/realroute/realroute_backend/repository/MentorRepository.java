package com.realroute.realroute_backend.repository;

import com.realroute.realroute_backend.model.Mentor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MentorRepository extends JpaRepository<Mentor, Long> {
    List<Mentor> findByIndustry(String industry);
    List<Mentor> findByNameContainingIgnoreCase(String name);
}
