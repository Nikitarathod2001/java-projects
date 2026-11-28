package com.nikita.jobportal.service;

import com.nikita.jobportal.repository.JobRepository;
import org.springframework.stereotype.Service;
import com.nikita.jobportal.entity.Job;
import java.util.List;

import com.nikita.jobportal.entity.User;
import com.nikita.jobportal.repository.UserRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class JobService {

  private final JobRepository jobRepository;
  private final UserRepository userRepository;

  public JobService(JobRepository jobRepository, UserRepository userRepository) {
    this.jobRepository = jobRepository;
    this.userRepository = userRepository;
  }

  public Job createJob(Job job, Long recruiterId) {
    User recruiter = userRepository.findById(recruiterId).orElseThrow(() -> new RuntimeException("Recruiter not found"));

    job.setRecruiter(recruiter);

    return jobRepository.save(job);
  }

  public List<Job> getAllJobs() {
    return jobRepository.findAll();
  }

  @Transactional(readOnly = true)
  public Job getJobById(Long id) {
    return jobRepository.findById(id).orElseThrow(() -> new RuntimeException("Job not found."));
  }

  public Job updateJob(Long id, Job updatedJob) {
    Job existingJob = jobRepository.findById(id).orElseThrow(() -> new RuntimeException("Job not found"));

    existingJob.setTitle(updatedJob.getTitle());
    existingJob.setDescription(updatedJob.getDescription());
    existingJob.setCompanyName(updatedJob.getCompanyName());
    existingJob.setLocation(updatedJob.getLocation());
    existingJob.setSalary(updatedJob.getSalary());
    existingJob.setJobType(updatedJob.getJobType());
    existingJob.setExperienceLevel(updatedJob.getExperienceLevel());

    return jobRepository.save(existingJob);
  }

  public void deleteJob(Long id) {
    Job job = jobRepository.findById(id).orElseThrow(() -> new RuntimeException("Job not found"));
    jobRepository.delete(job);
  }
  
}
