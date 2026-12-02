package com.nikita.jobportal.service;

import com.nikita.jobportal.entity.Job;
import com.nikita.jobportal.entity.JobApplication;
import com.nikita.jobportal.entity.User;
import com.nikita.jobportal.repository.JobApplicationRepository;
import com.nikita.jobportal.repository.JobRepository;
import com.nikita.jobportal.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class JobApplicationService {

  private final JobApplicationRepository applicationRepository;
  private final UserRepository userRepository;
  private final JobRepository jobRepository;

  public JobApplicationService(JobApplicationRepository applicationRepository, UserRepository userRepository, JobRepository jobRepository) {
    this.applicationRepository = applicationRepository;
    this.userRepository = userRepository;
    this.jobRepository = jobRepository;
  }

  public JobApplication submitApplication(JobApplication application, Long candidateId, Long jobId) {
    if(applicationRepository.existsByCandidateIdAndJobId(candidateId, jobId)) {
      throw new RuntimeException("You have already applied for this job!");
    }

    User candidate = userRepository.findById(candidateId).orElseThrow(() -> new RuntimeException("Candidate not found"));

    Job job = jobRepository.findById(jobId).orElseThrow(() -> new RuntimeException("Job not found"));

    application.setCandidate(candidate);
    application.setJob(job);

    return applicationRepository.save(application);
  }
  
}
