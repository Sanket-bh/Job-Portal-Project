package com.project.jobPortal.util;

import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Component
public class MatchScoreCalculator {
    public static int calculateScore(String requiredSkills, String resumeText) {
        if (requiredSkills == null || resumeText == null) return 0;

        Set<String> skillsSet = new HashSet<>(Arrays.asList(requiredSkills.toLowerCase().split(",")));
        String resumeLower = resumeText.toLowerCase();

        int matchCount = 0;
        for (String skill : skillsSet) {
            if (resumeLower.contains(skill.trim())) {
                matchCount++;
            }
        }

        if (skillsSet.isEmpty()) return 0;

        return (int) ((matchCount * 100.0) / skillsSet.size());
    }

    public int calculateMatchScore(String resumeText, String jobSkills) {
        if (resumeText == null || jobSkills == null) return 0;

        String[] resume = resumeText.toLowerCase().split(",");
        String[] job = jobSkills.toLowerCase().split(",");

        int matchCount = 0;
        for (String skill : job) {
            for (String r : resume) {
                if (r.trim().equals(skill.trim())) {
                    matchCount++;
                }
            }
        }
        return (int) ((matchCount * 100.0) / job.length);
    }

    public String findMissingSkills(String resumeText, String jobSkills) {
        if (resumeText == null || jobSkills == null) return "";

        List<String> resume = Arrays.stream(resumeText.split(","))
                .map(String::trim)
                .map(String::toLowerCase)
                .toList();

        return Arrays.stream(jobSkills.split(","))
                .map(String::trim)
                .filter(skill -> !resume.contains(skill.toLowerCase()))
                .collect(Collectors.joining(", "));
    }

}
