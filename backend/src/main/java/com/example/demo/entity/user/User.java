package com.example.demo.entity.user;


import com.example.demo.entity.base.BaseEntity;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class User extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(nullable = false , length = 100)
	private String name;

	@Column(nullable = false)
	private Integer age;

	@Column(length = 30)
	private String gender;

	@Column(length = 30)
	private String martialStatus;

	@Column(length = 100)
	private String city;

	@ElementCollection
	@CollectionTable(
			name = "user_language",
			joinColumns = @JoinColumn(name = "user_id")
	)
	@Column(name = "language", nullable = false, length = 50)
	private List<String> preferredLanguages = new ArrayList<>();

	protected User(){}

	public User(String name, Integer age, String gender, String martialStatus, String city, List<String> preferredLanguages) {
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.martialStatus = martialStatus;
		this.city = city;
		if (preferredLanguages != null) {
			this.preferredLanguages.addAll(preferredLanguages);
		}
	}

	public Integer getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public Integer getAge() {
		return age;
	}

	public String getGender() {
		return gender;
	}

	public String getMartialStatus() {
		return martialStatus;
	}

	public String getCity() {
		return city;
	}

	public List<String> getPreferredLanguages() {
		return  List.copyOf(preferredLanguages);
	}

}
