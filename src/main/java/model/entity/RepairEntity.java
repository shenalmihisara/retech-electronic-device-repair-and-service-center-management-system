package model.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "repair")
public class RepairEntity {

    @Id
    private String id;
    private String customer;
    private String deviceType;
    private String brand;
    private String deviceModel;
    private String serialNo;
    private String fault;
    private String spareParts;
    private String receivedDate;
    private String estimatedDate;
    private String assignedTechnion;
    private String serviceCharge;
    private String technician;
    private String repairStatus;

    @Column(updatable = false)
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void OnUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getDeviceModel() {
        return deviceModel;
    }

    public void setDeviceModel(String deviceModel) {
        this.deviceModel = deviceModel;
    }

    public String getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo;
    }

    public String getFault() {
        return fault;
    }

    public void setFault(String fault) {
        this.fault = fault;
    }

    public String getSpareParts() {
        return spareParts;
    }

    public void setSpareParts(String spareParts) {
        this.spareParts = spareParts;
    }

    public String getReceivedDate() {
        return receivedDate;
    }

    public void setReceivedDate(String receivedDate) {
        this.receivedDate = receivedDate;
    }

    public String getEstimatedDate() {
        return estimatedDate;
    }

    public void setEstimatedDate(String estimatedDate) {
        this.estimatedDate = estimatedDate;
    }

    public String getAssignedTechnion() {
        return assignedTechnion;
    }

    public void setAssignedTechnion(String assignedTechnion) {
        this.assignedTechnion = assignedTechnion;
    }

    public String getServiceCharge() {
        return serviceCharge;
    }

    public void setServiceCharge(String serviceCharge) {
        this.serviceCharge = serviceCharge;
    }

    public String getTechnician() {
        return technician;
    }

    public void setTechnician(String technician) {
        this.technician = technician;
    }

    public String getRepairStatus() {
        return repairStatus;
    }

    public void setRepairStatus(String repairStatus) {
        this.repairStatus = repairStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public RepairEntity(String id, String customer, String deviceType, String brand, String deviceModel,
                        String serialNo, String fault, String spareParts, String receivedDate,
                        String estimatedDate, String assignedTechnion, String serviceCharge,
                        String technician, String repairStatus, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.customer = customer;
        this.deviceType = deviceType;
        this.brand = brand;
        this.deviceModel = deviceModel;
        this.serialNo = serialNo;
        this.fault = fault;
        this.spareParts = spareParts;
        this.receivedDate = receivedDate;
        this.estimatedDate = estimatedDate;
        this.assignedTechnion = assignedTechnion;
        this.serviceCharge = serviceCharge;
        this.technician = technician;
        this.repairStatus = repairStatus;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public RepairEntity() {
    }

    @Override
    public String toString() {
        return "RepairEntity{" +
                "id='" + id + '\'' +
                ", customer='" + customer + '\'' +
                ", deviceType='" + deviceType + '\'' +
                ", brand='" + brand + '\'' +
                ", deviceModel='" + deviceModel + '\'' +
                ", serialNo='" + serialNo + '\'' +
                ", fault='" + fault + '\'' +
                ", spareParts='" + spareParts + '\'' +
                ", receivedDate='" + receivedDate + '\'' +
                ", estimatedDate='" + estimatedDate + '\'' +
                ", assignedTechnion='" + assignedTechnion + '\'' +
                ", serviceCharge='" + serviceCharge + '\'' +
                ", technician='" + technician + '\'' +
                ", repairStatus='" + repairStatus + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}