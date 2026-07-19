package com.rithik.airesumeanalyser.Ai.dto;

import java.util.ArrayList;
import java.util.List;

public class ResumeExtractionResult {

    private List<String> skills = new ArrayList<>();

    private List<String> education = new ArrayList<>();

    private List<String> experience = new ArrayList<>();

    private List<String> projects = new ArrayList<>();

    private List<String> certifications = new ArrayList<>();

    public ResumeExtractionResult() {
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public List<String> getEducation() {
        return education;
    }

    public void setEducation(List<String> education) {
        this.education = education;
    }

    public List<String> getExperience() {
        return experience;
    }

    public void setExperience(List<String> experience) {
        this.experience = experience;
    }

    public List<String> getProjects() {
        return projects;
    }

    public void setProjects(List<String> projects) {
        this.projects = projects;
    }

    public List<String> getCertifications() {
        return certifications;
    }

    public void setCertifications(List<String> certifications) {
        this.certifications = certifications;
    }

}