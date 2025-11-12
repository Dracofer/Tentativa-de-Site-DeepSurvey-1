package com.deepsurvey.controller;

import com.deepsurvey.model.Produto;
import com.deepsurvey.model.Setting;
import com.deepsurvey.repository.ProdutoRepository;
import com.deepsurvey.repository.SettingRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ProdutoRepository produtoRepo;
    private final SettingRepository settingRepo;

    public AdminController(ProdutoRepository produtoRepo, SettingRepository settingRepo) {
        this.produtoRepo = produtoRepo;
        this.settingRepo = settingRepo;
    }

    @GetMapping
    public String adminHome(Model model) {
        List<Produto> produtos = produtoRepo.findAll();
        model.addAttribute("produtos", produtos);
        String whatsapp = settingRepo.findById("whatsapp").map(Setting::getValue).orElse("");
        model.addAttribute("whatsapp", whatsapp);
        model.addAttribute("novoProduto", new Produto());
        return "admin";
    }

    @PostMapping("/produto")
    public String salvarProduto(@ModelAttribute Produto produto) {
        produtoRepo.save(produto);
        return "redirect:/admin";
    }

    @PostMapping("/produto/delete")
    public String deletarProduto(@RequestParam Long id) {
        produtoRepo.deleteById(id);
        return "redirect:/admin";
    }

    @PostMapping("/settings")
    public String salvarSettings(@RequestParam String whatsapp) {
        Setting s = new Setting("whatsapp", whatsapp);
        settingRepo.save(s);
        return "redirect:/admin";
    }
}
