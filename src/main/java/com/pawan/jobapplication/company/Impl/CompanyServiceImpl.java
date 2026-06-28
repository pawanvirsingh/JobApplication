package com.pawan.jobapplication.company.Impl;
import java.util.List;
import java.util.Optional;

import com.pawan.jobapplication.company.Company;
import com.pawan.jobapplication.company.CompanyRepository;
import com.pawan.jobapplication.company.CompanyService;
import com.pawan.jobapplication.job.Job;
import org.springframework.stereotype.Service;

@Service
public class CompanyServiceImpl implements CompanyService {

    private CompanyRepository companyRepository;

    public CompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Override
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }



    @Override
    public Company createCompany(Company company) {
        companyRepository.save(company);
        return company;
    }

    @Override
    public Company findCompany(Long id) {
        return companyRepository.findById(id).orElse(null);
    }

    @Override
    public Boolean updateCompany(Company company,Long id) {

        Optional<Company> optionalCompany = companyRepository.findById(id);

        if (optionalCompany.isPresent()) {
            Company updatedCompany = optionalCompany.get();
            updatedCompany.setName(company.getName());
            updatedCompany.setDescription(company.getDescription());
            companyRepository.save(updatedCompany);
            return true;
        }
        return false;
    }

    @Override
    public Boolean deleteCompany(Long id) {
        Optional<Company> optionalCompany = companyRepository.findById(id);
        if (optionalCompany.isPresent()) {
            companyRepository.delete(optionalCompany.get());
            return true;
        }
        return false;
    }
}
