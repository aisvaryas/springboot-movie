package com.example.demo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class Controller {

    List<Movie> list= new ArrayList<>();
    public Controller(){
        list.add(new Movie(1,"Harry Potter 1","Harry",9.2));
        list.add(new Movie (2,"Harry Potter 2","Harry",9.0));
        list.add(new Movie(3,"Harry Potter 3","Harry",8.9));
        list.add(new Movie(4,"Jumanji","Dwayne Johnson",9.2));



    }

    @GetMapping("/movie/all")
    List showmovies(){
        return list;
    }

    @RequestMapping("/movie/{id}")
    Movie search(@PathVariable int id){
        for(Movie m: list){
            if (m.getMovieId()==id){
                return m;
            }
        }
        return null;
    }

    @PutMapping("/movie/update/{id}")
    Movie update(@PathVariable int id, @RequestBody Movie newm ){
        for(Movie m: list){
            if(m.getMovieId()==id){
                m.setMovieName(newm.getMovieName());
                m.setHero(newm.getHero());
                m.setRating(newm.getRating());
                return m;

            }
        }
        return null;
    }

    @PostMapping("/movie/add")
    String add(@RequestBody Movie mo ){
        list.add(mo);
        return "added";

    }

    @DeleteMapping("/movie/delete/{id}")
    String deleted(@PathVariable int id){
        for(Movie m: list){
            if(m.getMovieId()==id){
                list.remove(m);
                return "deleted";

            }
        }
        return null;

    }
    @GetMapping("/movie/top/{hero}")
    Movie top(@PathVariable String hero){
        for(Movie m:list){
            if(m.getHero().equals(hero)){
            return m;
            }

        }
        return null;
    }

    @GetMapping("/movie/dashboard")
    Map<String, Integer> dashboard() {
    Map<String, Integer> data = new HashMap<>();
    data.put("totalMovies", list.size());
    return data;
    }

}
