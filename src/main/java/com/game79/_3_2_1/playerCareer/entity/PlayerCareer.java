package com.game79._3_2_1.playerCareer.entity;


import com.game79._3_2_1.player.entity.Player;
import com.game79._3_2_1.team.entity.Team;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name= "playerCareers")
public class PlayerCareer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "player_id")
    private Player player;

    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team team;
}
