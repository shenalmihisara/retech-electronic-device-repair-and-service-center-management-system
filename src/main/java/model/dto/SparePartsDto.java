package model.dto;

public class SparePartsDto {

    private String id;
    private String name;
    private String category;
    private String compatibleDevice;
    private String unitPrice;
    private Integer stockQuantity;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCompatibleDevice() {
        return compatibleDevice;
    }

    public void setCompatibleDevice(String compatibleDevice) {
        this.compatibleDevice = compatibleDevice;
    }

    public String getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(String unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public SparePartsDto(String id, String name, String category,
                         String compatibleDevice, String unitPrice, Integer stockQuantity) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.compatibleDevice = compatibleDevice;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
    }

    public SparePartsDto() {
    }

    @Override
    public String toString() {
        return "SparePartsDto{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", compatibleDevice='" + compatibleDevice + '\'' +
                ", unitPrice='" + unitPrice + '\'' +
                ", stockQuantity='" + stockQuantity + '\'' +
                '}';
    }
}
