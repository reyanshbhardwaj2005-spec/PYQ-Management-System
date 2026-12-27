package com.iiitsonepat.questionbank.service;

import com.iiitsonepat.questionbank.dto.resopnse.StudentPaperResponse;
import com.iiitsonepat.questionbank.enums.Branch;
import com.iiitsonepat.questionbank.enums.ExaminationType;

import java.util.List;

public interface PublicPaperService {

    List<StudentPaperResponse> searchPapers(Integer semester, ExaminationType examinationType, Integer academicYear, Branch branch);
    List<Integer> getAcademicYears();
    List<Branch> getBranches();
    List<ExaminationType> getExaminationTypes();
    List<Integer> getSemesters();
}
