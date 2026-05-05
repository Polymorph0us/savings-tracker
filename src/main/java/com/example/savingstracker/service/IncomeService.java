package com.example.savingstracker.service;

import com.example.savingstracker.entity.Income;
import com.example.savingstracker.repository.IncomeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class IncomeService {

    @Autowired
    private IncomeRepository incomeRepository;

    public List<Income> getAllIncomes() {
        return incomeRepository.findAll();
    }

    public Income createIncome(Income income) {
        return incomeRepository.save(income);
    }

    public Optional<Income> getIncomeById(Long id) {
        return incomeRepository.findById(id);
    }

    public Income updateIncome(Long id, Income incomeDetails) {
        return incomeRepository.findById(id).map(income -> {
            income.setIncome(incomeDetails.getIncome());
            if (incomeDetails.getUser() != null) {
                income.setUser(incomeDetails.getUser());
            }
            return incomeRepository.save(income);
        }).orElse(null);
    }

    public boolean deleteIncome(Long id) {
        if (incomeRepository.existsById(id)) {
            incomeRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
