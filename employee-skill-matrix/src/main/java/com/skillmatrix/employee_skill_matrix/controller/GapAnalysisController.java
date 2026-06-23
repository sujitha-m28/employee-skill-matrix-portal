package com.skillmatrix.employee_skill_matrix.controller;

import com.skillmatrix.employee_skill_matrix.dto.DepartmentCoverage;
import com.skillmatrix.employee_skill_matrix.service.GapAnalysisService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/gap")
@CrossOrigin("*")
public class GapAnalysisController {

    private final GapAnalysisService gapService;

    public GapAnalysisController(GapAnalysisService gapService) {
        this.gapService = gapService;
    }

    @GetMapping("/overall")
    public double getOverallCoverage() {
        return gapService.getOverallCoverage();
    }

    @GetMapping("/department")
    public List<DepartmentCoverage> getDepartmentCoverage() {
        return gapService.getDepartmentCoverage();
    }
}
