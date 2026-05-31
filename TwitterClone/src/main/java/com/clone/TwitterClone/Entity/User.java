package com.clone.TwitterClone.Entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Table(name = "users")
public class User {
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Long id;
	private String fullName;
	private String location;
	private String website;
	private String birthDate;
	private String email;
	private String passward;
	private String mobile;
	private String image;
	private String backgroundImage;
	private String  bio;
	private boolean req_user;
	private boolean login_with_google;	
	
	@OneToMany(cascade=CascadeType.ALL)
	private List<Twit> twit=new ArrayList<>();
	
	@OneToMany(cascade=CascadeType.ALL)
	private List<Likes> likes=new ArrayList<>();
	
	@Embedded
	private Verification varification;
	
	@ManyToMany()
	private List<User> followers=new ArrayList<>();
	
	@ManyToMany()
	private List<User> followings=new ArrayList<>();
	
	

}
