package CarDealer.model.car;

import java.util.Map;

public class CarConfiguration {
    private final CarModel model;
    private final Map<String, Part> selectedParts;

    public CarConfiguration(CarModel model, Map<String, Part> selectedParts) {
        this.model = model;
        this.selectedParts = selectedParts;
    }

    public long getTotalPrice() {
        long total = model.getBasePrice();
        for (Part part : selectedParts.values()) {
            total += part.getExtraPrice();
        }
        return total;
    }
    public CarModel getModel() {
        return model;
    }
}
