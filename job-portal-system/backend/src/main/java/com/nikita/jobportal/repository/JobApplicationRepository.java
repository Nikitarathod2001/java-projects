package com.nikita.jobportal.repository;

import com.nikita.jobportal.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

  boolean existsByCandidateIdAndJobId(Long candidateId, Long jobId);
  
}
