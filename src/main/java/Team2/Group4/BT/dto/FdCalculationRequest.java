package Team2.Group4.BT.dto;

public class FdCalculationRequest {
    private double principal;
    private double rate;
    private int tenure;
    private String compoundingFrequency;

    // Getters and Setters
    public double getPrincipal() { return principal; }
    public void setPrincipal(double principal) { this.principal = principal; }

    public double getRate() { return rate; }
    public void setRate(double rate) { this.rate = rate; }

    public int getTenure() { return tenure; }
    public void setTenure(int tenure) { this.tenure = tenure; }

    public String getCompoundingFrequency() { return compoundingFrequency; }
    public void setCompoundingFrequency(String compoundingFrequency) { 
        this.compoundingFrequency = compoundingFrequency; 
    }
}