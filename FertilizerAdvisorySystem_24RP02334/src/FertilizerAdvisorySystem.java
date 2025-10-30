public class FertilizerAdvisorySystem {
    public static void processSamples(SoilAnalysis[] samples) {
        for (SoilAnalysis s : samples) {
            System.out.println("Farmer ID: " + s.getFarmerId());
            System.out.println("District: " + s.getDistrictName());
            System.out.println("Crop: " + s.getCropType());
            try {
                System.out.println("Recommendation: " + s.calculateFertilizerNeeded());
            } catch (IllegalArgumentException ex) {
                System.out.println("Recommendation: " + ex.getMessage());
            }
            System.out.println("Balanced: " + s.isBalanced());
            System.out.println("-------------------------------------------");
        }
    }

    public static void main(String[] args) {
        SoilAnalysis[] samples = {
                new SoilAnalysis("F001", "Kirehe", 50, 70, 80, "Maize"),
                new SoilAnalysis("F002", "Bugesera", 10, 45, 60, "Rice"),
                new SoilAnalysis("F003", "Nyagatare", 110, 90, 85, "Beans"),
                new SoilAnalysis("F004", "Gatsibo", -5, 40, 80, "Maize"),
                new SoilAnalysis("F005", "Huye", 15, 15, 18, "Rice")
        };
        processSamples(samples);
    }
}
