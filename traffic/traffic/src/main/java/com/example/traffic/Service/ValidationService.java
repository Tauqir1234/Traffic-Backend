package com.example.traffic.Service;

import com.example.traffic.Entity.Validation;
import com.example.traffic.Repository.ValidationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ValidationService {
    private final ValidationRepository repo;

    public ValidationService(ValidationRepository repo) {
        this.repo = repo;
    }

    public Validation addValidation(Validation v) {

        List<Validation> existing = repo.findAll();

        for (Validation val : existing) {
            if (val.getUserId().equals(v.getUserId())
                    && val.getReportId().equals(v.getReportId())) {
                throw new RuntimeException("User already voted on this report");
            }
        }

        if (!v.getVoteType().equalsIgnoreCase("UPVOTE") &&
                !v.getVoteType().equalsIgnoreCase("DOWNVOTE")) {
            throw new RuntimeException("Invalid vote type");
        }

        return repo.save(v);
    }

    public List<Validation> getAllValidations() {
        return repo.findAll();
    }

    public long countUpvotes(Long reportId) {
        return repo.findAll()
                .stream()
                .filter(v -> v.getReportId().equals(reportId)
                        && v.getVoteType().equalsIgnoreCase("UPVOTE"))
                .count();
    }

    public long countDownvotes(Long reportId) {
        return repo.findAll()
                .stream()
                .filter(v -> v.getReportId().equals(reportId)
                        && v.getVoteType().equalsIgnoreCase("DOWNVOTE"))
                .count();
    }

    public List<Validation> getByReportId(Long reportId) {
        return repo.findAll()
                .stream()
                .filter(v -> v.getReportId().equals(reportId))
                .toList();
    }
}
