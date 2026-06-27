package com.pawan.jobapplication;

import com.pawan.jobapplication.job.Job;

import java.util.List;

public interface JobService{
  String createJobs(Job job);
  List<Job> findAll();
  Job getJobById(Long id);
  boolean updateJob(Long id, Job updateJob);
  boolean deleteJobbyId(Long id);
}
