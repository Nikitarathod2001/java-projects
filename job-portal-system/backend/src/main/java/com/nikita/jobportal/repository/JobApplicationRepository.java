package com.nikita.jobportal.repository;

import com.nikita.jobportal.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

  boolean existsByCandidateIdAndJobId(Long candidateId, Long jobId);

  List<JobApplication> findByCandidate_Id(Long candidateId);
  List<JobApplication> findByJob_Id(Long jobId);
  
}
