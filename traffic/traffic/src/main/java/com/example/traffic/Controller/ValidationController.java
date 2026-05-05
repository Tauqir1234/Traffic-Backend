package com.example.traffic.Controller;

import com.example.traffic.Entity.Validation;
import com.example.traffic.Service.ValidationService;
import com.example.traffic.dto.ValidationRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/validation")
@CrossOrigin
public class ValidationController {
    private final ValidationService service;

    public ValidationController(ValidationService service) {
        this.service = service;
    }

    @PostMapping
    public Validation add(@RequestBody ValidationRequest req) {

        Validation v = new Validation();
        v.setReportId(req.getReportId());
        v.setUserId(req.getUserId());
        v.setVoteType(req.getVoteType());

        return service.addValidation(v);
    }

    @GetMapping
    public List<Validation> getAll() {
        return service.getAllValidations();
    }

    @GetMapping("/report/{reportId}/upvotes")
    public long getUpvotes(@PathVariable Long reportId) {
        return service.countUpvotes(reportId);
    }

    @GetMapping("/report/{reportId}/downvotes")
    public long getDownvotes(@PathVariable Long reportId) {
        return service.countDownvotes(reportId);
    }

    @GetMapping("/report/{reportId}")
    public Object getByReport(@PathVariable Long reportId) {
        return service.getByReportId(reportId);
    }
}
