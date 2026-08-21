package com.java8.sorting;

public class Movie implements Comparable<Movie>{

	private double rating;
    private String name;
    private int year;
    
    public Movie(String nm, double rt, int yr)
    {
        this.name = nm;
        this.rating = rt;
        this.year = yr;
    }

    // Getter methods for accessing private data
    public double getRating() { return rating; }
    public String getName()   {  return name; }
    public int getYear()      {  return year;  }

	@Override
	public int compareTo(Movie movie) {		
		return this.year - movie.year;
	}
}

/*
 * A comparable object is capable of comparing itself with another object. The
 * class itself must implements the java.lang.Comparable interface to compare
 * its instances. Consider a Movie class that has members like, rating, name,
 * year. Suppose we wish to sort a list of Movies based on year of release. We
 * can implement the Comparable interface with the Movie class, and we override
 * the method compareTo() of Comparable interface.
 * 
 * Now, suppose we want to sort movies by their rating and names as well. When we make a collection element 
 * comparable(by having it implement Comparable), we get only one chance to implement the compareTo() method. 
 * The solution is using Comparator. Comparator gives us an opportunity to compare one or more fields of a class
 * 
 */