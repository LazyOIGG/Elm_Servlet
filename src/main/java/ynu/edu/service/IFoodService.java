package ynu.edu.service;

import ynu.edu.entity.Food;

import java.util.List;

public interface IFoodService {
    List<Food> listFoodByBusinessId(Integer businessId);
}