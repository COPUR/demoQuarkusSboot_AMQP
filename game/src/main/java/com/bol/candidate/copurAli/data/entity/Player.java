package com.bol.candidate.copurAli.data.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.With;
import org.springframework.data.annotation.Id;


@Data
@With

@AllArgsConstructor
@NoArgsConstructor
@Schema
public class Player {

    protected String firstname;
    protected String lastname;
    protected String winningGames;
    @Id
    private String email;
}

