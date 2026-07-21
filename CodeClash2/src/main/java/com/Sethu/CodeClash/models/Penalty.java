package com.Sethu.CodeClash.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity(name = "penalty")
@Data
public class Penalty {
    @Id
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "user_penalty")
    private Integer Penalty;
}
