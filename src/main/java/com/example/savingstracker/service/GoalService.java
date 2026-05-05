package com.example.savingstracker.service;

import com.example.savingstracker.entity.Goal;
import com.example.savingstracker.repository.GoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class GoalService {

    @Autowired
    private GoalRepository goalRepository;

    public List<Goal> getAllGoals() {
        return goalRepository.findAll();
    }

    public Goal createGoal(Goal goal) {
        return goalRepository.save(goal);
    }

    public Optional<Goal> getGoalById(Long id) {
        return goalRepository.findById(id);
    }

    public Goal updateGoal(Long id, Goal goalDetails) {
        return goalRepository.findById(id).map(goal -> {
            goal.setGoalTitle(goalDetails.getGoalTitle());
            goal.setTargetAmount(goalDetails.getTargetAmount());
            goal.setPerDayExpense(goalDetails.getPerDayExpense());
            goal.setDeadline(goalDetails.getDeadline());
            goal.setMoneySaved(goalDetails.getMoneySaved());
            if (goalDetails.getUser() != null) {
                goal.setUser(goalDetails.getUser());
            }
            return goalRepository.save(goal);
        }).orElse(null);
    }

    public boolean deleteGoal(Long id) {
        if (goalRepository.existsById(id)) {
            goalRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
