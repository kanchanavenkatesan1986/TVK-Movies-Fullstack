package com.tvkmovies.main;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="movies")
public class Movies {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

    private String title;
    private String image;
    
    private String releasedate;
    private String language;
    private String year;
    private String category;
    private String duration;
    private String director;
    private String starring;
    private String story;

    private String p460;

    private String p720;

    private String p1080;

	public Movies(String title, String image, String releasedate, String language, String year, String category,
			String duration, String director, String starring, String story, String p460, String p720, String p1080) {
		super();
		this.title = title;
		this.image = image;
		this.releasedate = releasedate;
		this.language = language;
		this.year = year;
		this.category = category;
		this.duration = duration;
		this.director = director;
		this.starring = starring;
		this.story = story;
		this.p460 = p460;
		this.p720 = p720;
		this.p1080 = p1080;
	}
	
	

	public Movies() {
		super();
	}



	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public String getRelease() {
		return releasedate;
	}

	public void setRelease(String release) {
		this.releasedate = release;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public String getDirector() {
		return director;
	}

	public void setDirector(String director) {
		this.director = director;
	}

	public String getStarring() {
		return starring;
	}

	public void setStarring(String starring) {
		this.starring = starring;
	}

	public String getStory() {
		return story;
	}

	public void setStory(String story) {
		this.story = story;
	}

	public String getP460() {
		return p460;
	}

	public void setP460(String p460) {
		this.p460 = p460;
	}

	public String getP720() {
		return p720;
	}

	public void setP720(String p720) {
		this.p720 = p720;
	}

	public String getP1080() {
		return p1080;
	}

	public void setP1080(String p1080) {
		this.p1080 = p1080;
	}
    
    
	
	
	
	

}
