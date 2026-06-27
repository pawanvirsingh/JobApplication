package com.pawan.jobapplication.company;

import org.springframework.stereotype.Service;

import java.util.List;


public interface CompanyService {
    List<Company> getAllCompanies();
    Boolean updateCompany(Company company, Long id);
    void createCompany(Company company);
    Company findCompany(Long id);
    Boolean deleteCompany(Long id);
}
