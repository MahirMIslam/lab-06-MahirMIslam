package com.example.listycity;

/**
 * This is a class that defines a City.
 * A City has a name and a province and can be compared with other cities.
 */
public class City implements Comparable<City> {

    /** The name of the city */
    private String city;

    /** The province where the city is located */
    private String province;

    /**
     * Constructs a new City with the specified name and province
     * @param city The name of the city
     * @param province The province where the city is located
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city
     * @return The city name as a String
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Returns the name of the province
     * @return The province name as a String
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * Compares this city with another city based on city name lexicographically
     * @param o The city object to compare with
     * @return A negative integer, zero, or a positive integer as this city's name
     *         is less than, equal to, or greater than the specified city's name
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    /**
     * Indicates whether some other object is "equal to" this city.
     * Two cities are equal if they have the same city name and province name.
     * @param o The reference object with which to compare
     * @return true if this city is the same as the obj argument; false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City otherCity = (City) o;
        return city.equals(otherCity.city) && province.equals(otherCity.province);
    }

    /**
     * Returns a hash code value for the city.
     * @return A hash code value for this city
     */
    @Override
    public int hashCode() {
        return city.hashCode();
    }
}