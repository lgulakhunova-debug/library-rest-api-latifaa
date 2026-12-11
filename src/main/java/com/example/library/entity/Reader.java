package com.example.library.entity;
import jakarta.persistence.*;
@Entity @Table(name="readers", uniqueConstraints=@UniqueConstraint(columnNames="email"))
public class Reader {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String fullName;
 @Column(nullable=false, unique=true) private String email;
 private String phone;
 protected Reader() {}
 public Reader(String fullName,String email,String phone){this.fullName=fullName;this.email=email;this.phone=phone;}
 public Long getId(){return id;} public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;} public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
}
