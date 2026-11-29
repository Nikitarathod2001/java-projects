package com.nikita.jobportal.entity;

import jakarta.persistence.*;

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

  public JobApplication() {}
  
}
