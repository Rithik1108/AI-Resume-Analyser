package com.rithik.airesumeanalyser.Service;

import com.rithik.airesumeanalyser.Util.ResumeSections;

public interface ResumeSectionExtractorService {

    ResumeSections extractSections(String rawText);

}