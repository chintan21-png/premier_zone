package com.pl.premier_zone.player;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class PlayerService {

    private final PlayerRepository playerRepository;

    @Autowired
    public PlayerService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    // Get all players
    public List<Player> getPlayers() {
        return playerRepository.findAll();
    }

    // Get players from a specific team
    public List<Player> getPlayersFromTeam(String teamName) {
        return playerRepository.findAll().stream()
                .filter(player -> player.getTeam() != null && player.getTeam().equalsIgnoreCase(teamName))
                .collect(Collectors.toList());
    }

    // Get players by name (contains search, case-insensitive)
    public List<Player> getPlayersByName(String searchText) {
        return playerRepository.findAll().stream()
                .filter(player -> player.getName() != null && player.getName().toLowerCase().contains(searchText.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Get players by position (handles null and multiple positions like "FW,MF")
    public List<Player> getPlayersByPos(String searchText) {
        return playerRepository.findAll().stream()
                .filter(player -> {
                    if (player.getPos() == null) return false;
                    String[] positions = player.getPos().split(",");
                    return Arrays.stream(positions)
                            .anyMatch(p -> p.trim().equalsIgnoreCase(searchText));
                })
                .collect(Collectors.toList());
    }

    // Get players by nation
    public List<Player> getPlayersByNation(String searchText) {
        return playerRepository.findAll().stream()
                .filter(player -> player.getNation() != null && player.getNation().toLowerCase().contains(searchText.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Get players by team AND position
    public List<Player> getPlayersByTeamAndPosition(String team, String position) {
        return playerRepository.findAll().stream()
                .filter(player -> player.getTeam() != null && player.getTeam().equalsIgnoreCase(team)
                        && player.getPos() != null && Arrays.stream(player.getPos().split(","))
                        .anyMatch(p -> p.trim().equalsIgnoreCase(position)))
                .collect(Collectors.toList());
    }

    // Add new player
    public Player addPlayer(Player player) {
        playerRepository.save(player);
        return player;
    }

    // Update existing player
    public Player updatePlayer(Player updatePlayer) {
        Optional<Player> existingPlayer = playerRepository.findByName(updatePlayer.getName());

        if (existingPlayer.isPresent()) {
            Player playerToUpdate = existingPlayer.get();
            playerToUpdate.setName(updatePlayer.getName());
            playerToUpdate.setTeam(updatePlayer.getTeam());
            playerToUpdate.setPos(updatePlayer.getPos());
            playerToUpdate.setNation(updatePlayer.getNation());

            playerRepository.save(playerToUpdate);
            return playerToUpdate;
        }
        return null;
    }

    // Delete player by name
    @Transactional
    public void deletePlayer(String playerName) {
        playerRepository.deleteByName(playerName);
    }
}
