package ucu.edu.ua.lab8.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import ucu.edu.ua.lab8.model.Flower;
import ucu.edu.ua.lab8.service.FlowerService;

@RestController
public class FlowerController {
    private FlowerService flowerService;
    @Autowired
    private FlowerController(FlowerService flowerService){
        this.flowerService = flowerService;
    }
    @GetMapping("/flowers")
    public List<Flower> getFlowers(){
        return flowerService.getFlowers();

    }
    @PostMapping("/flowers")
    public Flower createFlower(Flower flower){
        return flowerService.createFlower(flower);
    }
}
