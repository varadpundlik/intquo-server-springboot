package com.example.intquo.interviews;

import com.example.intquo.flags.FeatureFlags;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class InterviewController {
    @Autowired
    private InterviewRepository interviewRepository;

    @Autowired
    private FeatureFlags featureFlags;

    @GetMapping("/interviews")
    public List<Interview> getAllInterviews(){
        return interviewRepository.findAll();
    }

    @GetMapping("/interviews/{id}")
    public Interview getInterviewById(@PathVariable Integer id){
        return interviewRepository.findById(id).orElse(null);
    }

    @PostMapping("/interviews")
    public Interview createInterview(@RequestBody Interview interview){
        if (!featureFlags.isInterviewCreateBetaEnabled()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Interview creation is in closed beta");
        }
        return interviewRepository.save(interview);
    }
}
