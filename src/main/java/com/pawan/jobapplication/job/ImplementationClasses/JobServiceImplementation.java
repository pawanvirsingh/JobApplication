package com.pawan.jobapplication.job.ImplementationClasses;

import com.pawan.jobapplication.JobService;
import com.pawan.jobapplication.job.Job;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


@Service
public class JobServiceImplementation implements JobService {
    private List<Job> jobs = new ArrayList<Job>();
    private Long nextId = 1l;


    @Override
    public String createJobs(Job job) {
        job.setId(nextId++);
        jobs.add(job);
        return "Added";
    }

    @Override
    public List<Job> findAll() {
        return jobs;
    }

    @Override
    public Job getJobById(Long id) {
        System.out.println("I am Job "+ id);
        for (Job job : jobs) {
            System.out.println(job);
            if (job.getId().equals(id)) {
                return job;
            }
        }
        return null;
    }

    @Override
    public boolean updateJob(Long id, Job updateJob) {
        for (Job job : jobs) {
            if (job.getId().equals(id)) {
                job.setDescription(updateJob.getDescription());
                job.setMaxSalary(updateJob.getMaxSalary());

                return true;
            }
        }
        return false;
    }

    @Override
    public boolean deleteJobbyId(Long id) {
        Iterator<Job> iterator = jobs.iterator();
        while (iterator.hasNext()) {
            Job job = iterator.next();
            if (job.getId().equals(id)) {
                iterator.remove();
                return true;
            }

        }
        return false;
    }
}