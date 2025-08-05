package com.crudspringbootdemo.model;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Setter
@Getter
@Table(name="titu",uniqueConstraints ={
        @UniqueConstraint(columnNames = {"mobileNo"}),
                @UniqueConstraint(columnNames = {"emailId"})})

public class Titu {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)

    private int id;
    private String name;
    private String address;
    private int age;
    @Column(unique = true)
    private int mobileNo;
    private double salary;
    @Column(unique = true)
    private String emailId;
    private String tituName;

}
