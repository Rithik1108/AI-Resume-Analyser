package com.rithik.airesumeanalyser.Util;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResumeSections {

    @Builder.Default
    private List<String> skills = new ArrayList<>();

    @Builder.Default
    private List<String> education = new ArrayList<>();

    @Builder.Default
    private List<String> experience = new ArrayList<>();

    @Builder.Default
    private List<String> projects = new ArrayList<>();

    @Builder.Default
    private List<String> certifications = new ArrayList<>();
}