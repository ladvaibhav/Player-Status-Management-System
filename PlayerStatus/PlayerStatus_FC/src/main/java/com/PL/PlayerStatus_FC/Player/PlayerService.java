package com.PL.PlayerStatus_FC.Player;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class PlayerService {

    final private PlayerRepository playerRepository;

    @Autowired // Use of Autowired Find the PlayerRepository bean and inject it here.
    public PlayerService(PlayerRepository playerRepository){
        this.playerRepository = playerRepository;
    }

    public Player getPlayerById(Long id){
       return playerRepository.findById(id)
          .orElseThrow(()-> new EntityNotFoundException("Player with id"+id+"Not found"));
    }

    public List<Player> getPlayers(){
        return playerRepository.findAll();
    }

    public List<Player> getPlayersFromTeams(String teamName) {
        return playerRepository.findByTeamIgnoreCase(teamName);
    }

    public List<Player> getPlayersByName(String searchText) {
        return playerRepository.findByNameContainingIgnoreCase(searchText);
    }

    public List<Player> getPlayersByPos(String searchText) {
        return playerRepository.findByPosContainingIgnoreCase(searchText);
    }

    public List<Player> getPlayerByNation(String searchText){
        return playerRepository.findByNationContainingIgnoreCase(searchText);
    }

    public List<Player> getPlayerByTeamPos(String team, String position){
        return playerRepository.findByTeamIgnoreCaseAndPosIgnoreCase(team, position);
    }

    public Player addPlayer(Player player){
        playerRepository.save(player);
        return player;
    }

    @Transactional
    public Player updatePlayer(@NotNull Player updateplayer){
        Player PlayerToUpdate = playerRepository.findById(updateplayer.getId())
            .orElseThrow(()-> new EntityNotFoundException("Player with Id "+updateplayer.getId()+"NotFound"));

            PlayerToUpdate.setName(updateplayer.getName());
            PlayerToUpdate.setTeam(updateplayer.getTeam());
            PlayerToUpdate.setPos(updateplayer.getPos());
            PlayerToUpdate.setNation(updateplayer.getNation());
            PlayerToUpdate.setAge(updateplayer.getAge());

            playerRepository.save(PlayerToUpdate);
            return PlayerToUpdate;

    }
    @Transactional
    public void  deletePlayer(Long id){
        if(playerRepository.existsById(id)){
            playerRepository.deleteById(id);
        }else{
            throw new EntityNotFoundException("Player with Id" + id + "Not found");
        }
    }

    //    public List<Player> getPlayersFromTeams(String teamName) {
//        return playerRepository.findAll().stream()
//                .filter(player -> teamName.equals(player.getTeam()))
//                .collect(Collectors.toList());
//    }
//
//    public List<Player> getPlayersByName(String searchText) {
//        return playerRepository.findAll().stream()
//                .filter(player -> player.getName().toLowerCase().contains(searchText.toLowerCase()))
//                .collect(Collectors.toList());
//    }

}

