package com.jobportal.repository;

import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByEmployer(User employer);
    List<Job> findByStatus(Job.JobStatus status);
    List<Job> findByCategory(String category);
    List<Job> findByLocation(String location);
    
    @Query("SELECT j FROM Job j WHERE j.category = :category AND j.location = :location")
    List<Job> findByCategoryAndLocation(@Param("category") String category, @Param("location") String location);
}

