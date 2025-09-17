package com.PL.PlayerStatus_FC.Player;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

//Use for CRUD operations
@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {

    void deleteByName(String PlayerName);

   //Optional -  To handle cases where a value might be missing (null)

   Optional<Player> findByName(String name);
   Optional<Player> findById(Long id);  // already provided by JpaRepository

    List<Player> findByTeamIgnoreCase(String team);
    List<Player> findByNameContainingIgnoreCase(String name);
    List<Player> findByPosContainingIgnoreCase(String pos);
    List<Player> findByNationContainingIgnoreCase(String nation);
    List<Player> findByTeamIgnoreCaseAndPosIgnoreCase(String team,String pos);

}
