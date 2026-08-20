package com.fooddelivery.dao;

import java.util.List;
import com.fooddelivery.model.Menu;

public interface MenuDAO {

    int addMenu(Menu menu);

    Menu getMenu(int menuId);

    List<Menu> getAllMenus();

    int updateMenu(Menu menu);

    int deleteMenu(int menuId);
    
    List<Menu> getMenusByRestaurantId(int restaurantId);
}