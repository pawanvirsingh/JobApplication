package com.pawan.jobapplication.job.ImplementationClasses;

import com.pawan.jobapplication.JobService;
import com.pawan.jobapplication.job.Job;
import com.pawan.jobapplication.job.JobRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;


@Service
public class JobServiceImplementation implements JobService {
//    private List<Job> jobs = new ArrayList<Job>();
    JobRepository jobRepository ;
    public JobServiceImplementation(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    private Long nextId = 1l;


    @Override
    public String createJobs(Job job) {
//        job.setId(nextId++);
       jobRepository.save(job);
        return "Added";
    }

    @Override
    public List<Job> findAll() {
        return jobRepository.findAll();
    }

    @Override
    public Job getJobById(Long id) {

        return jobRepository.findById(id).orElse(null);
//        System.out.println("I am Job "+ id);
//        for (Job job : jobs) {
////            System.out.println(job);
//            if (job.getId().equals(id)) {
//                return job;
//            }
//        }
//        return null;
    }

    @Override
    public boolean updateJob(Long id, Job updateJob) {
        Optional<Job> optionalJob = jobRepository.findById(id);

            if (optionalJob.isPresent()) {
                Job job = optionalJob.get();
                job.setTitle(updateJob.getTitle());
                job.setDescription(updateJob.getDescription());
                job.setMaxSalary(updateJob.getMaxSalary());
                job.setMinSalary(updateJob.getMinSalary());
                job.setLocation(updateJob.getLocation());
                jobRepository.save(job);
                return true;
            }

        return false;
    }

    @Override
    public boolean deleteJobbyId(Long id) {
        try {
            jobRepository.deleteById(id);
        }
       catch (Exception e) {
            return false;

       }
        return true;}
}
//        Iterator<Job> iterator = jobs.iterator();
//        while (iterator.hasNext()) {
//            Job job = iterator.next();
//            if (job.getId().equals(id)) {
//                iterator.remove();
//                return true;
//            }
//
//        }
//        return false;
//    }
//}