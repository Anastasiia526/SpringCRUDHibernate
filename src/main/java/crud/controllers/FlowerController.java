package crud.controllers;


import crud.dao.FlowerDao;
import crud.models.Flower;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/flowers")
public class FlowerController {

    private final FlowerDao flowerDao;

    @Autowired
    public FlowerController(FlowerDao flowerDao) {
        this.flowerDao = flowerDao;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("flowers", flowerDao.index());
        return "flowers/index";
    }

    @GetMapping("/{id}")
    public String showFlower(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("flower", flowerDao.show(id));
        return "flowers/show";
    }

    @GetMapping("/new")
    public String createNewFlower(@ModelAttribute ("flower") Flower flower) {
        return "flowers/new";
    }

    @PostMapping
    public String create(@ModelAttribute("flower") @Valid Flower flower, BindingResult bindingResult) {
        if(bindingResult.hasErrors()) {
            return "flowers/new";
        }
        flowerDao.save(flower);
        return "redirect:/flowers";
    }

@GetMapping("/{id}/edit")
    public String edit(Model model, @PathVariable("id") Integer id){
        model.addAttribute("flower", flowerDao.show(id));
        return "flowers/edit";
}


@PatchMapping("/{id}")
public String update(@ModelAttribute("flower") @Valid Flower flower, BindingResult bindingResult, @PathVariable("id") Integer id) {
        if(bindingResult.hasErrors()) {
            return "flowers/edit";
        }
        flowerDao.update(id,  flower);
        return "redirect:/flowers";
}
@DeleteMapping("/{id}")
public String delete(@PathVariable("id") Integer id) {
        flowerDao.delete(id);
        return "redirect:/flowers";
}


}
