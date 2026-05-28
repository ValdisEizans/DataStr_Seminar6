package model;

public class City {
	private String title;
	private float area;
	private String postalCode;
	private Country country;
	
	
	public String getTitle() {
		return title;
	}
	public float getArea() {
		return area;
	}
	public String getPostalCode() {
		return postalCode;
	}
	public Country getCountry() {
		return country;
	}

	
	public void setTitle(String title) {
		this.title = title;
	}
	public void setArea(float area) {
		this.area = area;
	}
	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}
	public void setCountry(Country country) {
		this.country = country;
	}
	
	public City() {}
	public City (String title, float area, String postalCode, Country country) {
		setTitle(title);
		setArea(area);
		setPostalCode(postalCode);
		setCountry(country);
	}
	
	public String toString() {
		return title + " - " + country + " - " + area + " km2 " + postalCode;
	}

}
