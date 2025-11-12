package com.deepsurvey.controller;

import com.deepsurvey.model.Produto;
import com.deepsurvey.model.Setting;
import com.deepsurvey.repository.ProdutoRepository;
import com.deepsurvey.repository.SettingRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class LojaController {

    private final ProdutoRepository produtoRepo;
    private final SettingRepository settingRepo;

    public LojaController(ProdutoRepository produtoRepo, SettingRepository settingRepo) {
        this.produtoRepo = produtoRepo;
        this.settingRepo = settingRepo;
    }

    @GetMapping("/")
    public String index(Model model) {
        List<Produto> produtos = produtoRepo.findAll();
        model.addAttribute("produtos", produtos);
        return "index";
    }

    @PostMapping("/checkout")
    public String checkout(@RequestParam List<Long> produtos, @RequestParam String regiao, Model model) {
        List<Produto> lista = produtoRepo.findAllById(produtos);
        double subtotal = lista.stream().mapToDouble(Produto::getPreco).sum();
        double frete = switch (regiao) {
            case "norte" -> 20;
            case "sul" -> 10;
            default -> 15;
        };
        double total = subtotal + frete;

        String mensagem = "🛒 *Novo pedido*%0A" +
                lista.stream().map(p -> "- " + p.getNome() + " R$" + p.getPreco())
                        .collect(Collectors.joining("%0A")) +
                "%0A📦 Frete: R$" + frete +
                "%0A💰 Total: R$" + total;

        // get whatsapp from settings, if not set use placeholder
        String whatsapp = settingRepo.findById("whatsapp").map(Setting::getValue).orElse("5599999999999");
        String encoded = URLEncoder.encode(mensagem, StandardCharsets.UTF_8);
        String linkWhats = "https://wa.me/" + whatsapp + "?text=" + encoded;

        model.addAttribute("lista", lista);
        model.addAttribute("frete", frete);
        model.addAttribute("total", total);
        model.addAttribute("link", linkWhats);
        return "checkout";
    }
}
