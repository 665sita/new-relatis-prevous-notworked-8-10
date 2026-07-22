package com.relatis.admin.infrastructure.database.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@Entity
@Table(name="relatis_tokendetails")
public class TokenDetails implements java.io.Serializable {

	public static int OBJECTTYPE = 45;
	public static String OBJECTTYPESTR = "Token";
	
	private int id;
	private String token;
	private Timestamp createdDate;
	private Boolean expiryStatus;
	private Timestamp expiryDateTime;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	@Column(name = "token",length=5000)
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	@Column(name = "createddate")
	public Timestamp getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(Timestamp createdDate) {
		this.createdDate = createdDate;
	}
	@Column(name = "expirystatus")
	public Boolean getExpiryStatus() {
		return expiryStatus;
	}
	public void setExpiryStatus(Boolean expiryStatus) {
		this.expiryStatus = expiryStatus;
	}
	@Column(name = "expirydatetime")
	public Timestamp getExpiryDateTime() {
		return expiryDateTime;
	}
	public void setExpiryDateTime(Timestamp expiryDateTime) {
		this.expiryDateTime = expiryDateTime;
	}
	
	
}
