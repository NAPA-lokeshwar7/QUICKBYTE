package com.fooddelivery.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.fooddelivery.connection.DBConnection;
import com.fooddelivery.dao.MenuDAO;
import com.fooddelivery.model.Menu;

public class MenuDAOImpl implements MenuDAO {

    private static final String INSERT_MENU =
            "INSERT INTO menu(RestaurantID,ItemName,Description,Price,IsAvailable,ImagePath) VALUES(?,?,?,?,?,?)";

    private static final String GET_MENU =
            "SELECT * FROM menu WHERE MenuID=?";

    private static final String GET_ALL_MENUS =
            "SELECT * FROM menu";

    private static final String UPDATE_MENU =
            "UPDATE menu SET RestaurantID=?,ItemName=?,Description=?,Price=?,IsAvailable=?,ImagePath=? WHERE MenuID=?";

    private static final String DELETE_MENU =
            "DELETE FROM menu WHERE MenuID=?";
    
    private static final String GET_MENU_BY_RESTAURANT =
    		"SELECT * FROM menu WHERE RestaurantID=?";

    @Override
    public int addMenu(Menu menu) {

        int status = 0;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(INSERT_MENU);

            pstmt.setInt(1, menu.getRestaurantId());
            pstmt.setString(2, menu.getItemName());
            pstmt.setString(3, menu.getDescription());
            pstmt.setDouble(4, menu.getPrice());
            pstmt.setBoolean(5, menu.isAvailable());
            pstmt.setString(6, menu.getImagePath());

            status = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public Menu getMenu(int menuId) {

        Menu menu = null;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(GET_MENU);

            pstmt.setInt(1, menuId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                menu = new Menu();

                menu.setMenuId(rs.getInt("MenuID"));
                menu.setRestaurantId(rs.getInt("RestaurantID"));
                menu.setItemName(rs.getString("ItemName"));
                menu.setDescription(rs.getString("Description"));
                menu.setPrice(rs.getDouble("Price"));
                menu.setAvailable(rs.getBoolean("IsAvailable"));
                menu.setImagePath(rs.getString("ImagePath"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return menu;
    }

    @Override
    public List<Menu> getAllMenus() {

        List<Menu> menus = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(GET_ALL_MENUS);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Menu menu = new Menu();

                menu.setMenuId(rs.getInt("MenuID"));
                menu.setRestaurantId(rs.getInt("RestaurantID"));
                menu.setItemName(rs.getString("ItemName"));
                menu.setDescription(rs.getString("Description"));
                menu.setPrice(rs.getDouble("Price"));
                menu.setAvailable(rs.getBoolean("IsAvailable"));
                menu.setImagePath(rs.getString("ImagePath"));

                menus.add(menu);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return menus;
    }

    @Override
    public int updateMenu(Menu menu) {

        int status = 0;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(UPDATE_MENU);

            pstmt.setInt(1, menu.getRestaurantId());
            pstmt.setString(2, menu.getItemName());
            pstmt.setString(3, menu.getDescription());
            pstmt.setDouble(4, menu.getPrice());
            pstmt.setBoolean(5, menu.isAvailable());
            pstmt.setString(6, menu.getImagePath());
            pstmt.setInt(7, menu.getMenuId());

            status = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public int deleteMenu(int menuId) {

        int status = 0;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(DELETE_MENU);

            pstmt.setInt(1, menuId);

            status = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    
    @Override
    public List<Menu> getMenusByRestaurantId(int restaurantId) {

    	List<Menu> menus = new ArrayList<>();

    	try {

    		Connection con = DBConnection.getConnection();

    		PreparedStatement pstmt =
    				con.prepareStatement(GET_MENU_BY_RESTAURANT);

    		pstmt.setInt(1, restaurantId);

    		ResultSet rs = pstmt.executeQuery();

    		while (rs.next()) {

    			Menu menu = new Menu();

    			menu.setMenuId(rs.getInt("MenuID"));
    			menu.setRestaurantId(rs.getInt("RestaurantID"));
    			menu.setItemName(rs.getString("ItemName"));
    			menu.setDescription(rs.getString("Description"));
    			menu.setPrice(rs.getDouble("Price"));
    			menu.setAvailable(rs.getBoolean("IsAvailable"));
    			menu.setImagePath(rs.getString("ImagePath"));

    			menus.add(menu);
    		}

    	} catch (Exception e) {
    		e.printStackTrace();
    	}

    	return menus;
    }
}