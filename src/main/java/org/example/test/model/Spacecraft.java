package org.example.test.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@Entity
@Table(name = "spacecraft")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter

public class Spacecraft {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank(message = "Tên không được để trống")
    @Pattern(regexp = "^[a-zA-Z0-9\\s]+$", message = "Tên chỉ được chứa chữ cái, số và khoảng trắng")
    private String name;

    @NotBlank(message = "Nhà sản xuất không được để trống")
    @Pattern(regexp = "^[a-zA-Z0-9\\s]+$", message = "Nhà sản xuất chỉ được chứa chữ cái, số và khoảng trắng")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private String manufacturer;


    @NotNull(message = "Ngày phóng không được để trống")
    @PastOrPresent(message = "Ngày phóng không được ở tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;
}
