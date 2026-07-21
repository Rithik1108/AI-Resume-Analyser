package com.rithik.airesumeanalyser.Ai.prompt;

import org.springframework.stereotype.Component;

@Component
public class PromptBuilder {

    public String buildResumeExtractionPrompt(String rawText) {

        return """
            You are an expert resume parser.

            Analyze the following resume and extract the information.

            Return ONLY valid JSON.

            Do NOT include markdown.

            Do NOT include explanations.

            Every field below MUST be a JSON array of strings.

            Never return a single string.
            Even if there is only one item, return it inside an array.
            If a field is missing, return an empty array.

            Return exactly this schema:

            {
              "skills": [],
              "education": [],
              "experience": [],
              "projects": [],
              "certifications": []
            }

            Guidelines:

            - skills: technical skills, programming languages, frameworks, databases, tools.
            - education: one string per education entry.
            - experience: one string per work experience entry.
            - projects: one string per project.
            - certifications: one string per certification.

            Resume:

            %s
            """.formatted(rawText);
    }

    public String buildJobDescriptionExtractionPrompt(String rawText) {

        return """
            You are an expert recruitment assistant.

            Analyze the following job description and extract the information into JSON.

            Return ONLY valid JSON.

            Do not include markdown.

            Do not include explanations.

            Every array must contain ONLY strings.

            Return exactly this schema:

            {
              "requiredSkills": [],
              "preferredSkills": [],
              "educationRequirements": [],
              "experienceRequirements": [],
              "responsibilities": []
            }

            Guidelines:

            - Put mandatory technical skills in requiredSkills.
            - Put optional or nice-to-have skills in preferredSkills.
            - Put degree or education requirements in educationRequirements.
            - Put experience requirements in experienceRequirements.
            - Put key job responsibilities in responsibilities.
            - If a field is missing, return an empty array.

            Job Description:

            %s
            """.formatted(rawText);
    }

    public String buildAnalysisFeedbackPrompt(String resumeText, String jobDescriptionText) {

        return """
            You are an expert ATS recruiter and senior technical hiring manager.

            Analyze the following resume against the given job description.

            Resume:
            %s

            Job Description:
            %s

            Provide constructive feedback by identifying:

            1. Resume strengths relevant to the job.
            2. Resume weaknesses or missing qualifications.
            3. Specific suggestions to improve the resume for this job.

            Return ONLY valid JSON in the following format:

            {
              "strengths": [
                "strength 1",
                "strength 2"
              ],
              "weaknesses": [
                "weakness 1",
                "weakness 2"
              ],
              "suggestions": [
                "suggestion 1",
                "suggestion 2"
              ]
            }

            Rules:
            - Return ONLY JSON.
            - Do not wrap the JSON in markdown.
            - Do not include explanations.
            - Every field must be an array of strings.
            - If a section has no items, return an empty array.
            """.formatted(resumeText, jobDescriptionText);
    }
}