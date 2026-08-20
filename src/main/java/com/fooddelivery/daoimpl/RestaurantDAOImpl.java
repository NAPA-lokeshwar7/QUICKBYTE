package com.fooddelivery.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.fooddelivery.connection.DBConnection;
import com.fooddelivery.dao.RestaurantDAO;
import com.fooddelivery.model.Restaurant;

public class RestaurantDAOImpl implements RestaurantDAO {

    private static final String INSERT_RESTAURANT =
            "INSERT INTO restaurant(Name,CuisineType,DeliveryTime,Address,AdminUserID,Rating,IsActive,ImagePath) VALUES(?,?,?,?,?,?,?,?)";

    private static final String GET_RESTAURANT =
            "SELECT * FROM restaurant WHERE RestaurantID=?";

    private static final String GET_ALL_RESTAURANTS =
            "SELECT * FROM restaurant";

    private static final String UPDATE_RESTAURANT =
            "UPDATE restaurant SET Name=?,CuisineType=?,DeliveryTime=?,Address=?,AdminUserID=?,Rating=?,IsActive=?,ImagePath=? WHERE RestaurantID=?";

    private static final String DELETE_RESTAURANT =
            "DELETE FROM restaurant WHERE RestaurantID=?";

    @Override
    public int addRestaurant(Restaurant restaurant) {

        int status = 0;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(INSERT_RESTAURANT);

            pstmt.setString(1, restaurant.getName());
            pstmt.setString(2, restaurant.getCuisineType());
            pstmt.setInt(3, restaurant.getDeliveryTime());
            pstmt.setString(4, restaurant.getAddress());
            pstmt.setInt(5, restaurant.getAdminUserId());
            pstmt.setDouble(6, restaurant.getRating());
            pstmt.setBoolean(7, restaurant.isActive());
            pstmt.setString(8, restaurant.getImagePath());

            status = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public Restaurant getRestaurant(int restaurantId) {

        Restaurant restaurant = null;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(GET_RESTAURANT);

            pstmt.setInt(1, restaurantId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                restaurant = new Restaurant();

                restaurant.setRestaurantId(rs.getInt("RestaurantID"));
                restaurant.setName(rs.getString("Name"));
                restaurant.setCuisineType(rs.getString("CuisineType"));
                restaurant.setDeliveryTime(rs.getInt("DeliveryTime"));
                restaurant.setAddress(rs.getString("Address"));
                restaurant.setAdminUserId(rs.getInt("AdminUserID"));
                restaurant.setRating(rs.getDouble("Rating"));
                restaurant.setActive(rs.getBoolean("IsActive"));
                restaurant.setImagePath(rs.getString("ImagePath"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return restaurant;
    }

    @Override
    public List<Restaurant> getAllRestaurants() {

        List<Restaurant> restaurants = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(GET_ALL_RESTAURANTS);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Restaurant restaurant = new Restaurant();

                restaurant.setRestaurantId(rs.getInt("RestaurantID"));
                restaurant.setName(rs.getString("Name"));
                restaurant.setCuisineType(rs.getString("CuisineType"));
                restaurant.setDeliveryTime(rs.getInt("DeliveryTime"));
                restaurant.setAddress(rs.getString("Address"));
                restaurant.setAdminUserId(rs.getInt("AdminUserID"));
                restaurant.setRating(rs.getDouble("Rating"));
                restaurant.setActive(rs.getBoolean("IsActive"));
                restaurant.setImagePath(rs.getString("ImagePath"));

                restaurants.add(restaurant);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return restaurants;
    }

    @Override
    public int updateRestaurant(Restaurant restaurant) {

        int status = 0;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(UPDATE_RESTAURANT);

            pstmt.setString(1, restaurant.getName());
            pstmt.setString(2, restaurant.getCuisineType());
            pstmt.setInt(3, restaurant.getDeliveryTime());
            pstmt.setString(4, restaurant.getAddress());
            pstmt.setInt(5, restaurant.getAdminUserId());
            pstmt.setDouble(6, restaurant.getRating());
            pstmt.setBoolean(7, restaurant.isActive());
            pstmt.setString(8, restaurant.getImagePath());
            pstmt.setInt(9, restaurant.getRestaurantId());

            status = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public int deleteRestaurant(int restaurantId) {

        int status = 0;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(DELETE_RESTAURANT);

            pstmt.setInt(1, restaurantId);

            status = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}