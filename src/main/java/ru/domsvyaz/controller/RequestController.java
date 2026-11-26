package ru.domsvyaz.controller;

import ru.domsvyaz.dto.RequestForm;
import ru.domsvyaz.model.ResidentRequest;
import ru.domsvyaz.service.RequestService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class RequestController {
    private final RequestService requestService;

    public RequestController(RequestService requestService) {
        this.requestService = requestService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/requests";
    }

    @GetMapping("/requests")
    public String listRequests(Model model) {
        model.addAttribute("requests", requestService.getAllRequests());
        return "requests";
    }

    @GetMapping("/requests/new")
    public String newRequest(Model model) {
        model.addAttribute("requestForm", new RequestForm());
        model.addAttribute("categories", categories());
        return "request-form";
    }

    @PostMapping("/requests")
    public String createRequest(@Valid @ModelAttribute("requestForm") RequestForm form,
                               BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", categories());
            return "request-form";
        }
        ResidentRequest created = requestService.register(form);
        return "redirect:/requests/" + created.getId() + "/success";
    }

    @GetMapping("/requests/{id}/success")
    public String success(@PathVariable Long id, Model model) {
        model.addAttribute("request", requestService.getById(id));
        return "request-success";
    }

    private String[] categories() {
        return new String[]{"Сантехника", "Электрика", "Отопление", "Уборка", "Домофон", "Другое"};
    }
}
