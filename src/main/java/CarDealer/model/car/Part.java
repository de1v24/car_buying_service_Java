package CarDealer.model.car;

import java.util.Set;

public class Part {
    private final Long id;
    private final String name;
    private final String category;
    private final long extraPrice;
    private final Set<String> compatibleModels;

    public Part(Long id, String name, String category, long extraPrice, Set<String> compatibleModels) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.extraPrice = extraPrice;
        this.compatibleModels = compatibleModels;
    }

    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getCategory() {
        return category;
    }
    public long getExtraPrice() {
        return extraPrice;
    }
    public Set<String> getCompatibleModels() {
        return compatibleModels;
    }

    public boolean isCompatibleWith(String modelName) {
        return compatibleModels.contains(modelName);
    }
}
