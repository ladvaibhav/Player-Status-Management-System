package com.PL.PlayerStatus_FC.Player;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/players")
public class PlayerController {

    final private PlayerService  playerservice;

    @Autowired
    public PlayerController(PlayerService playerservice) {
        this.playerservice = playerservice;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Player> getPlayerById(@PathVariable Long id){
         Player player = playerservice.getPlayerById(id);
         return ResponseEntity.ok(player);
    }

    @GetMapping
    public List<Player> getPlayer(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String nation,
            @RequestParam(required = false) String position,
            @RequestParam(required = false) String team){
        if (team!=null && position!=null) {
            return playerservice.getPlayerByTeamPos(team, position);
        } else if (name!=null) {
            return playerservice.getPlayersByName(name);
        } else if (nation!=null) {
            return playerservice.getPlayerByNation(nation);
        } else if (position!=null) {
            return playerservice.getPlayersByPos(position);
        } else if (team!=null) {
            return playerservice.getPlayersFromTeams(team);
        } else{
            return playerservice.getPlayers();
        }
    }

    @PostMapping
    public ResponseEntity<Player> addPlayer(@RequestBody Player player){
        Player createdPlayer = playerservice.addPlayer(player);
        return new ResponseEntity<>(createdPlayer, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<Player> updatePlayer(@RequestBody Player player){
        Player resultPlayer = playerservice.updatePlayer(player);
        if (resultPlayer!=null){
            return new ResponseEntity<>(resultPlayer, HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Long> deletePlayer(@PathVariable Long id){
        playerservice.deletePlayer(id);
        return new ResponseEntity<>(id, HttpStatus.OK);
    }
}
