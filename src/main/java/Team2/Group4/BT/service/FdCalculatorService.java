package Team2.Group4.BT.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class FdCalculatorService {

    public Map<String, Object> calculateFD(double principal, double rate, int tenure, 
                                          String compoundingFrequency) {
        Map<String, Object> result = new HashMap<>();
        
        double annualRate = rate / 100.0;
        int compoundingPerYear = getCompoundingFrequency(compoundingFrequency);
        
        // Compound Interest Formula: A = P(1 + r/n)^(nt)
        double maturityAmount = principal * Math.pow(
            (1 + annualRate / compoundingPerYear), 
            compoundingPerYear * tenure
        );
        
        double interestEarned = maturityAmount - principal;
        
        result.put("principal", principal);
        result.put("rate", rate);
        result.put("tenure", tenure);
        result.put("compoundingFrequency", compoundingFrequency);
        result.put("maturityAmount", Math.round(maturityAmount * 100.0) / 100.0);
        result.put("interestEarned", Math.round(interestEarned * 100.0) / 100.0);
        
        return result;
    }
    
    private int getCompoundingFrequency(String frequency) {
        switch (frequency.toLowerCase()) {
            case "annually": return 1;
            case "semi-annually": return 2;
            case "quarterly": return 4;
            case "monthly": return 12;
            case "daily": return 365;
            default: return 1;
        }
    }
}