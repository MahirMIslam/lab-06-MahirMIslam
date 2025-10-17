package com.example.listycity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for CityList
 * Tests all methods including add, delete, hasCity, countCities, and getCities
 */
class CityListTest {

    /**
     * Creates a mock CityList with one city
     * @return A CityList containing one mock city
     */
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    /**
     * Creates a mock City object
     * @return A City object with Edmonton, Alberta
     */
    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    /**
     * Test adding cities to the list
     */
    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());

        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);

        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    /**
     * Test that adding a duplicate city throws an exception
     */
    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    /**
     * Test that getCities returns a sorted list
     */
    @Test
    void testGetCities() {
        CityList cityList = mockCityList();

        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));

        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);

        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    /**
     * Test hasCity method returns true when city exists
     */
    @Test
    void testHasCity() {
        CityList cityList = mockCityList();
        City city = mockCity();

        // City should be in the list
        assertTrue(cityList.hasCity(city));
    }

    /**
     * Test delete method removes a city from the list
     */
    @Test
    void testDelete() {
        CityList cityList = mockCityList();
        City city = mockCity();

        // Initially city should be in the list
        assertTrue(cityList.hasCity(city));
        assertEquals(1, cityList.countCities());

        // Delete the city
        cityList.delete(city);

        // City should no longer be in the list
        assertFalse(cityList.hasCity(city));
        assertEquals(0, cityList.countCities());
    }

    /**
     * Test delete method throws exception when city doesn't exist
     */
    @Test
    void testDeleteException() {
        CityList cityList = mockCityList();
        City city = new City("Vancouver", "British Columbia");

        // Trying to delete a city that doesn't exist should throw exception
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(city);
        });
    }

    /**
     * Test countCities returns correct number of cities
     */
    @Test
    void testCountCities() {
        CityList cityList = new CityList();

        // Initially should be 0
        assertEquals(0, cityList.countCities());

        // Add one city
        cityList.add(mockCity());
        assertEquals(1, cityList.countCities());

        // Add another city
        City city = new City("Toronto", "Ontario");
        cityList.add(city);
        assertEquals(2, cityList.countCities());
    }
}