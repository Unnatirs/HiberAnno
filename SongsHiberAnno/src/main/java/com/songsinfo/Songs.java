package com.songsinfo;
// if your class is related to database it is also called as Entity Class.

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="song_details")
public class Songs 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="Song_Name")
	private String name;
	@Column(name="Song_Singer")
	private String singer;
	@Column(name="Song_Movie")
	private String movie;
	
	public Songs() {
		
	}

	public Songs(String name, String singer, String movie) {
		super();
		this.name = name;
		this.singer = singer;
		this.movie = movie;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSinger() {
		return singer;
	}

	public void setSinger(String singer) {
		this.singer = singer;
	}

	public String getMovie() {
		return movie;
	}

	public void setMovie(String movie) {
		this.movie = movie;
	}
	
	
}
