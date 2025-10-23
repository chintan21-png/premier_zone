package com.pl.premier_zone.player;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/player")
public class PlayerController {

    private final PlayerService playerService;

    @Autowired
    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @GetMapping
    public ResponseEntity<List<Player>> getPlayers(
            @RequestParam(required = false) String team,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String position,
            @RequestParam(required = false) String nation
    ) {
        try {
            List<Player> players;

            if (team != null && position != null) {
                players = playerService.getPlayersByTeamAndPosition(team, position);
            } else if (team != null) {
                players = playerService.getPlayersFromTeam(team);
            } else if (name != null) {
                players = playerService.getPlayersByName(name);
            } else if (position != null) {
                players = playerService.getPlayersByPos(position); // Service must be null-safe
            } else if (nation != null) {
                players = playerService.getPlayersByNation(nation);
            } else {
                players = playerService.getPlayers();
            }

            return new ResponseEntity<>(players, HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace(); // log exact error
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping
    public ResponseEntity<Player> addPlayer(@RequestBody Player player) {
        try {
            Player createdPlayer = playerService.addPlayer(player);
            return new ResponseEntity<>(createdPlayer, HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping
    public ResponseEntity<Player> updatePlayer(@RequestBody Player player) {
        try {
            Player updatedPlayer = playerService.updatePlayer(player);
            if (updatedPlayer != null) {
                return new ResponseEntity<>(updatedPlayer, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{playerName}")
    public ResponseEntity<String> deletePlayer(@PathVariable String playerName) {
        try {
            playerService.deletePlayer(playerName);
            return new ResponseEntity<>("Player deleted successfully", HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
