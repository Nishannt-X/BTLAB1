package Team2.Group4.BT.controller;

import Team2.Group4.BT.dto.FdCalculationRequest;
import Team2.Group4.BT.service.FdCalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/fd")
public class FdCalculatorController {

    @Autowired
    private FdCalculatorService fdCalculatorService;

    @PostMapping("/calculate")
    public ResponseEntity<?> calculateFD(@RequestBody FdCalculationRequest request) {
        try {
            Map<String, Object> result = fdCalculatorService.calculateFD(
                    request.getPrincipal(),
                    request.getRate(),
                    request.getTenure(),
                    request.getCompoundingFrequency()
            );
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error calculating FD: " + e.getMessage());
        }
    }
}