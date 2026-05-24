package com.Codiiing.ParadShop.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Blob;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Image {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String name;
    private String fileName;
    private String fileType;

    @Lob
    private Blob Image;
    private String downloadURL;

    @ManyToOne
    @JoinColumn(name = "product_Id")
    private Product product;

}
