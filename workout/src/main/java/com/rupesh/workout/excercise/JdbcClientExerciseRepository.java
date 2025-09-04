package com.rupesh.workout.excercise;


import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.Assert;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcClientExerciseRepository {

    private static final Logger log = LoggerFactory.getLogger(JdbcClientExerciseRepository.class);
    private final JdbcClient jdbcClient;

    public JdbcClientExerciseRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public List<Excercise> findall() {
        return jdbcClient.sql("select * from EXERCISE")
                .query((rs, rowNum) -> new Excercise(
                        rs.getInt("id"),
                        rs.getTimestamp("startedon").toLocalDateTime(),
                        rs.getTimestamp("completedon").toLocalDateTime(),
                        rs.getInt("setsforchest"),
                        rs.getInt("setsforback"),
                        rs.getInt("setsforshoulders"),
                        rs.getInt("setsforbiceps"),
                        rs.getInt("setsfortriceps"),
                        rs.getInt("setsforquads"),
                        rs.getInt("setsforhams"),
                        Location.valueOf(rs.getString("location")),
                        rs.getInt("version")
                ))
                .list();

    }

    public Optional<Excercise> findbyid(Integer id) {
        return jdbcClient.sql("SELECT id,started_on,completed_on,sets_for_chest,sets_for_back,sets_for_shoulders,sets_for_biceps,sets_for_triceps,sets_for_quads,sets_for_hams,location FROM EXERCISE WHERE id = :id")
                .param("id", id)
                .query((rs, rowNum) -> new Excercise(
                        rs.getInt("id"),
                        rs.getTimestamp("startedon").toLocalDateTime(),
                        rs.getTimestamp("completedon").toLocalDateTime(),
                        rs.getInt("setsforchest"),
                        rs.getInt("setsforback"),
                        rs.getInt("setsforshoulders"),
                        rs.getInt("setsforbiceps"),
                        rs.getInt("setsfortriceps"),
                        rs.getInt("setsforquads"),
                        rs.getInt("setsforhams"),
                        Location.valueOf(rs.getString("location")),
                        rs.getInt("version")
                ))
                .optional();


    }

    public void create(Excercise excercise) {
        var updated = jdbcClient.sql("INSERT INTO EXERCISE(id, startedon, completedon, setsforchest, setsforback, setsforshoulders, setsforbiceps, setsfortriceps, setsforquads, setsforhams, location) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)")
                .params(Arrays.asList(
                        excercise.id(),
                        excercise.startedon(),
                        excercise.completedon(),
                        excercise.setsforchest(),
                        excercise.setsforback(),
                        excercise.setsforshoulders(),
                        excercise.setsforbiceps(),
                        excercise.setsfortriceps(),
                        excercise.setsforquads(),
                        excercise.setsforhams(),
                        excercise.location().toString()
                ))
                .update();
        Assert.state(updated==1,"Failed to create EXERCISE");
    }

    public void update(Excercise excercise, Integer id) {
        var updated = jdbcClient.sql("UPDATE EXERCISE SET startedon = ?, completedon = ?, setsforchest = ?, setsforback = ?, setsforshoulders = ?, setsforbiceps = ?, setsfortriceps = ?, setsforquads = ?, setsforhams = ?, location = ? WHERE id = ?")
                .params(Arrays.asList(
                        excercise.startedon(),
                        excercise.completedon(),
                        excercise.setsforchest(),
                        excercise.setsforback(),
                        excercise.setsforshoulders(),
                        excercise.setsforbiceps(),
                        excercise.setsfortriceps(),
                        excercise.setsforquads(),
                        excercise.setsforhams(),
                        excercise.location().toString(),
                        id
                ))
                .update();

        Assert.state(updated==1,"Failed to update EXERCISE");
    }

    public void delete(Integer id) {
        var updated = jdbcClient.sql("DELETE FROM EXERCISE WHERE id = :id")
                .param("id", id)
                .update();

        Assert.state(updated==1,"Failed to delete EXERCISE");
    }

    public int count() {
        return jdbcClient.sql("SELECT * FROM EXERCISE").query().listOfRows().size();
    }

    public void saveall(List<Excercise> excercises){
        excercises.stream().forEach(this::create);
    }


//    private List<Excercise> excercises=new ArrayList<>();
//    List<Excercise> findall(){
//        return excercises;
//    }
//
//    Optional<Excercise> findbyid(Integer id){
//        return excercises.stream()
//                .filter(exercise->exercise.id()==id)
//                .findFirst();
//    }
//
//    void create(Excercise excercise){
//        excercises.add(excercise);
//    }
//
//    void update(Excercise excercise,Integer id){
//        Optional<Excercise> existingexcercise=findbyid(id);
//        if(existingexcercise.isPresent()){
//            Excercise actualExercise = existingexcercise.get();
//            int index = excercises.indexOf(actualExercise);
//            excercises.set(index, excercise);
//        }
//
//    }
//
//    void delete(Integer id){
//        excercises.removeIf(excercise->excercise.id()==id);
//    }
}
