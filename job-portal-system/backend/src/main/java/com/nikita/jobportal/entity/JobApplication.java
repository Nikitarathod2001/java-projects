package com.nikita.jobportal.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(
  name = "job_applications",
  uniqueConstraints = {
    @UniqueConstraint(
      columnNames = {"candidate_id", "job_id"}
    )
  }
)
public class JobApplication {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(columnDefinition = "TEXT")
  private String coverLetter;

  private String resumeUrl;

  @Column(nullable = false)
  private String status = "PENDING";

  @Column(nullable = false, updatable = false)
  private LocalDateTime appliedAt;

  public JobApplication() {}

  @PrePersist
  protected void onCreate() {
    appliedAt = LocalDateTime.now();
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getCoverLetter() {
    return coverLetter;
  }

  public void setCoverLetter(String coverLetter) {
    this.coverLetter = coverLetter;
  }

  public String getResumeUrl() {
    return resumeUrl;
  }

  public void setResumeUrl(String resumeUrl) {
    this.resumeUrl = resumeUrl;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public LocalDateTime getAppliedAt() {
    return appliedAt;
  }

  public void setAppliedAt(LocalDateTime appliedAt) {
    this.appliedAt = appliedAt;
  }
  
}
