package ynu.edu.entity;

import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
public class Business {
    private Integer businessId;
    private String businessName;
    private String businessAddress;
    private String businessExplain;
    private String businessImg;
    private Integer orderTypeId;
    private Double starPrice;
    private Double deliveryPrice;
    private String remarks;
    private List<Food> foodList = new ArrayList<>();
}