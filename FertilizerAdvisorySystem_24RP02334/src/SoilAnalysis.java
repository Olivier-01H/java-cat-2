public class SoilAnalysis {
    private String farmerId;
    private String districtName;
    private double nitrogenLevel;
    private double phosphorusLevel;
    private double potassiumLevel;
    private String cropType;

    public SoilAnalysis(String farmerId, String districtName, double nitrogenLevel, double phosphorusLevel, double potassiumLevel, String cropType) {
        this.farmerId = farmerId;
        this.districtName = districtName;
        this.nitrogenLevel = nitrogenLevel;
        this.phosphorusLevel = phosphorusLevel;
        this.potassiumLevel = potassiumLevel;
        this.cropType = cropType;
    }

    public String getFarmerId() { return farmerId; }
    public String getDistrictName() { return districtName; }
    public double getNitrogenLevel() { return nitrogenLevel; }
    public double getPhosphorusLevel() { return phosphorusLevel; }
    public double getPotassiumLevel() { return potassiumLevel; }
    public String getCropType() { return cropType; }

    public boolean isBalanced() {
        return (nitrogenLevel >= 20 && nitrogenLevel <= 100) &&
                (phosphorusLevel >= 20 && phosphorusLevel <= 100) &&
                (potassiumLevel >= 20 && potassiumLevel <= 100);
    }

    public String calculateFertilizerNeeded() {
        if (nitrogenLevel <= 0 || phosphorusLevel <= 0 || potassiumLevel <= 0) {
            throw new IllegalArgumentException("Invalid nutrient reading");
        }

        StringBuilder advisory = new StringBuilder();
        if (isBalanced()) {
            advisory.append("OPTIMAL - Maintenance fertilizer only");
        } else {
            boolean isDeficient = false, isExcess = false;
            StringBuilder nutrients = new StringBuilder();

            if (nitrogenLevel < 20) { isDeficient = true; nutrients.append("Nitrogen "); }
            if (phosphorusLevel < 20) { isDeficient = true; nutrients.append("Phosphorus "); }
            if (potassiumLevel < 20) { isDeficient = true; nutrients.append("Potassium "); }

            if (isDeficient) {
                advisory.append("DEFICIENT - High application needed for [")
                        .append(nutrients.toString().trim())
                        .append("]");
            } else {
                nutrients.setLength(0);
                if (nitrogenLevel > 100) { isExcess = true; nutrients.append("Nitrogen "); }
                if (phosphorusLevel > 100) { isExcess = true; nutrients.append("Phosphorus "); }
                if (potassiumLevel > 100) { isExcess = true; nutrients.append("Potassium "); }
                if (isExcess) {
                    advisory.append("EXCESS - Reduce [")
                            .append(nutrients.toString().trim())
                            .append("] application");
                }
            }
        }
        return advisory.toString();
    }
}
