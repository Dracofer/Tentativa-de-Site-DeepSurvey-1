package com.deepsurvey;

import com.deepsurvey.model.Produto;
import com.deepsurvey.model.Setting;
import com.deepsurvey.repository.ProdutoRepository;
import com.deepsurvey.repository.SettingRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProdutoRepository produtoRepo;
    private final SettingRepository settingRepo;

    public DataLoader(ProdutoRepository produtoRepo, SettingRepository settingRepo) {
        this.produtoRepo = produtoRepo;
        this.settingRepo = settingRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        if (produtoRepo.count() == 0) {
            produtoRepo.save(new Produto("Camiseta Estilosa", 49.90, "https://via.placeholder.com/400x300"));
            produtoRepo.save(new Produto("Boné Premium", 39.90, "https://via.placeholder.com/400x300"));
            produtoRepo.save(new Produto("Chinelo Confort", 29.90, "https://via.placeholder.com/400x300"));
        }
        if (!settingRepo.findById("whatsapp").isPresent()) {
            settingRepo.save(new Setting("whatsapp", "5599999999999"));
        }
    }
}
