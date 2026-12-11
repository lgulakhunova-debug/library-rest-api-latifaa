package com.example.library.entity;
import jakarta.persistence.*;
@Entity @Table(name="authors")
public class Author {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String fullName;
 private Integer birthYear;
 protected Author() {}
 public Author(String fullName, Integer birthYear) { this.fullName=fullName; this.birthYear=birthYear; }
 public Long getId(){return id;} public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
 public Integer getBirthYear(){return birthYear;} public void setBirthYear(Integer v){birthYear=v;}
}
