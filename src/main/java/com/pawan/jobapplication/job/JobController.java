package com.pawan.jobapplication.job;
import com.pawan.jobapplication.job.ImplementationClasses.JobServiceImplementation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class JobController {
    public JobServiceImplementation jobService;

    public JobController(JobServiceImplementation jobService) {
        this.jobService = jobService;
    }

    @GetMapping("/jobs")
    public List <Job> findAll(){
        System.out.println("This is a console message! For Pawan");
        return jobService.findAll();
    }

    @PostMapping("/jobs")
    public ResponseEntity<String> createJobs(@RequestBody Job job){
        jobService.createJobs(job);
        return new ResponseEntity<>( "Added Sucussessfully", HttpStatus.OK);
    }




    @GetMapping("/job/{id}")
    public Job findById(@PathVariable long id){
        System.out.println("This is Id for Input"+  id);
        Job result  = jobService.getJobById(id) ;
        if (result != null)
           {return result;}
        return null;
        //return new Job(id:1L, title:"Test", description : "we" minSalary:"299"; maxSalary:"100"; location: "we" );


//        return new Job( id:1L; title:"Test"; description :"we"; minSalary:"299"; maxSalary:"100"; location: "we" ) ;

    }

    @PutMapping("/job/{id}")
    public  ResponseEntity<String> updateJob(@PathVariable long id, @RequestBody Job updateJob){
        boolean result = jobService.updateJob(id, updateJob);
        if(result){
            return new ResponseEntity<>("Updated Sucussessfully", HttpStatus.OK);
        }
        else{return new ResponseEntity<>("Update Failed", HttpStatus.NOT_FOUND);}
    }

    @DeleteMapping("/job/{id}")
    public  ResponseEntity<String> deleteJob(@PathVariable long id){
        boolean result = jobService.deleteJobbyId(id);
        if(result){
            return new ResponseEntity<>("Deleted Sucussessfully", HttpStatus.OK);
        }
        else{return new ResponseEntity<>("Deleted Failed", HttpStatus.NOT_FOUND);}
    }


    }


