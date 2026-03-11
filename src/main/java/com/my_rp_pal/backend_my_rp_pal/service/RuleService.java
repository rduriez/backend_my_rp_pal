package com.my_rp_pal.backend_my_rp_pal.service;

import com.my_rp_pal.backend_my_rp_pal.model.Rule;
import com.my_rp_pal.backend_my_rp_pal.repository.RuleRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Data
@Service
public class RuleService {

    @Autowired
    private RuleRepository ruleRepository;

    public Iterable<Rule> getRules() {
        return ruleRepository.findAll();
    }

    public Optional<Rule> getRule(final Long id) {
        return ruleRepository.findById(id);
    }

    public Rule saveRule(Rule item) {
        return ruleRepository.save(item);
    }

    public void deleteRule(final Long id) {
        ruleRepository.deleteById(id);
    }
}