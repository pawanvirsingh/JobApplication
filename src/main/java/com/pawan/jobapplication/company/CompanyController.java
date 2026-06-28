package com.pawan.jobapplication.company;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/company")
public class CompanyController {
    private CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @GetMapping
    public ResponseEntity<List<Company>> getAllCompanies() {
        return ResponseEntity.ok(companyService.getAllCompanies());
   }
    @GetMapping("/{id}")
    public ResponseEntity<Company> getCompany(@PathVariable Long id) {
        Company company = companyService.findCompany(id);
        if (company != null) {
            return ResponseEntity.ok(company);
        } else {
                return ResponseEntity.notFound().build();
        }
    }

   @PostMapping
   public ResponseEntity<Company> createCompany(@RequestBody Company company) {
        Company createdCompany = companyService.createCompany(company);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCompany);
   }

   @PutMapping("/{id}")
    public ResponseEntity<Boolean> updateCompany(@RequestBody Company company, @PathVariable Long id) {
        Boolean updatedCompany = companyService.updateCompany(company, id);
        if (updatedCompany != null) {
            return ResponseEntity.ok(updatedCompany);
        } else {
            return ResponseEntity.notFound().build();
        }
   }

   @DeleteMapping("/{id}")
    public boolean deleteCompany(@PathVariable Long id) {
        companyService.deleteCompany(id);
        return true;
    }
}
