package com.sesmos.hff.mapper;

import com.sesmos.hff.dto.request.*;
import com.sesmos.hff.dto.response.*;
import com.sesmos.hff.entity.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ModelMapper {

    // User mappings
    public UserResponse toResponse(User user) {
        if (user == null) return null;

        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .accountNonLocked(user.isAccountNonLocked())
                .createdAt(user.getCreatedAt())
                .build();
    }

    public User toEntity(UserRequest request) {
        if (request == null) return null;

        return User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword()) // Will be encoded in service
                .role(request.getRole())
                .accountNonLocked(true)
                .failedAttempts(0)
                .build();
    }

    // Product mappings
    public ProductResponse toResponse(Product product) {
        if (product == null) return null;

        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .category(product.getCategory())
                .createdAt(product.getCreatedAt())
                .build();
    }

    public Product toEntity(ProductRequest request) {
        if (request == null) return null;

        return Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .category(request.getCategory())
                .build();
    }

    public void updateEntity(Product existing, ProductRequest request) {
        if (existing == null || request == null) return;

        existing.setName(request.getName());
        existing.setDescription(request.getDescription());
        existing.setPrice(request.getPrice());
        existing.setCategory(request.getCategory());
    }

    // Region mappings
    public RegionResponse toResponse(Region region) {
        if (region == null) return null;

        return RegionResponse.builder()
                .id(region.getId())
                .name(region.getName())
                .country(region.getCountry())
                .latitude(region.getLatitude())
                .longitude(region.getLongitude())
                .build();
    }

    // Sale mappings
    public SaleResponse toResponse(Sale sale) {
        if (sale == null) return null;

        return SaleResponse.builder()
                .id(sale.getId())
                .date(sale.getDate())
                .quantity(sale.getQuantity())
                .unitPrice(sale.getUnitPrice())
                .totalPrice(sale.getTotalPrice())
                .user(toResponse(sale.getUser()))
                .product(toResponse(sale.getProduct()))
                .region(toResponse(sale.getRegion()))
                .build();
    }

    public Sale toEntity(SaleRequest request, User user, Product product, Region region) {
        if (request == null) return null;

        Sale sale = Sale.builder()
                .date(request.getDate())
                .quantity(request.getQuantity())
                .unitPrice(request.getUnitPrice())
                .user(user)
                .product(product)
                .region(region)
                .build();

        sale.calculateTotalPrice();
        return sale;
    }

    // Equipment mappings
    public EquipmentResponse toResponse(Equipment equipment) {
        if (equipment == null) return null;

        return EquipmentResponse.builder()
                .id(equipment.getId())
                .name(equipment.getName())
                .serialNumber(equipment.getSerialNumber())
                .status(equipment.getStatus())
                .product(toResponse(equipment.getProduct()))
                .region(toResponse(equipment.getRegion()))
                .createdAt(equipment.getCreatedAt())
                .updatedAt(equipment.getUpdatedAt())
                .build();
    }

    public Equipment toEntity(EquipmentRequest request, Product product, Region region) {
        if (request == null) return null;

        return Equipment.builder()
                .name(request.getName())
                .serialNumber(request.getSerialNumber())
                .status(request.getStatus())
                .product(product)
                .region(region)
                .build();
    }

    public void updateEntity(Equipment existing, EquipmentRequest request, Product product, Region region) {
        if (existing == null || request == null) return;

        existing.setName(request.getName());
        existing.setSerialNumber(request.getSerialNumber());
        existing.setStatus(request.getStatus());
        existing.setProduct(product);
        existing.setRegion(region);
    }

    // Stock mappings
    public StockResponse toResponse(Stock stock) {
        if (stock == null) return null;

        return StockResponse.builder()
                .id(stock.getId())
                .quantity(stock.getQuantity())
                .threshold(stock.getThreshold())
                .isCritical(stock.getQuantity() <= stock.getThreshold())
                .product(toResponse(stock.getProduct()))
                .updatedAt(stock.getUpdatedAt())
                .build();
    }

    public void updateStockEntity(Stock stock, StockRequest request) {
        if (stock == null || request == null) return;

        stock.setQuantity(request.getQuantity());
        stock.setThreshold(request.getThreshold());
    }

    // Maintenance mappings
    public MaintenanceResponse toResponse(Maintenance maintenance) {
        if (maintenance == null) return null;

        return MaintenanceResponse.builder()
                .id(maintenance.getId())
                .type(maintenance.getType())
                .description(maintenance.getDescription())
                .status(maintenance.getStatus())
                .startDate(maintenance.getStartDate())
                .endDate(maintenance.getEndDate())
                .equipment(toResponse(maintenance.getEquipment()))
                .technician(toResponse(maintenance.getTechnician()))
                .createdAt(maintenance.getCreatedAt())
                .build();
    }

    public Maintenance toEntity(MaintenanceRequest request, Equipment equipment, User technician) {
        if (request == null) return null;

        return Maintenance.builder()
                .type(request.getType())
                .description(request.getDescription())
                .status(request.getStatus())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .equipment(equipment)
                .technician(technician)
                .build();
    }

    public void updateEntity(Maintenance existing, MaintenanceRequest request, Equipment equipment, User technician) {
        if (existing == null || request == null) return;

        existing.setType(request.getType());
        existing.setDescription(request.getDescription());
        existing.setStatus(request.getStatus());
        existing.setStartDate(request.getStartDate());
        existing.setEndDate(request.getEndDate());
        existing.setEquipment(equipment);
        existing.setTechnician(technician);
    }

    // Notification mappings
    public NotificationResponse toResponse(Notification notification) {
        if (notification == null) return null;

        return NotificationResponse.builder()
                .id(notification.getId())
                .message(notification.getMessage())
                .type(notification.getType())
                .isRead(notification.isRead())
                .createdAt(notification.getCreatedAt())
                .build();
    }

    // List mappings
    public List<UserResponse> toUserResponseList(List<User> users) {
        if (users == null) return null;
        return users.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<ProductResponse> toProductResponseList(List<Product> products) {
        if (products == null) return null;
        return products.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<SaleResponse> toSaleResponseList(List<Sale> sales) {
        if (sales == null) return null;
        return sales.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<EquipmentResponse> toEquipmentResponseList(List<Equipment> equipments) {
        if (equipments == null) return null;
        return equipments.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<MaintenanceResponse> toMaintenanceResponseList(List<Maintenance> maintenances) {
        if (maintenances == null) return null;
        return maintenances.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<NotificationResponse> toNotificationResponseList(List<Notification> notifications) {
        if (notifications == null) return null;
        return notifications.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}