package com.desafiofullstack.backend.config;

import com.desafiofullstack.backend.entity.SuperpoderEntity;
import com.desafiofullstack.backend.repository.SuperpoderRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final SuperpoderRepository superpoderRepository;

    public DataLoader(SuperpoderRepository superpoderRepository) {
        this.superpoderRepository = superpoderRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (superpoderRepository.count() == 0) {
            superpoderRepository.save(new SuperpoderEntity("Força sobre-humana", "Força além da capacidade humana normal"));
            superpoderRepository.save(new SuperpoderEntity("Voo", "Capacidade de voar pelos céus livremente"));
            superpoderRepository.save(new SuperpoderEntity("Velocidade sobre-humana", "Movimento e reflexos extremamente rápidos"));
            superpoderRepository.save(new SuperpoderEntity("Invisibilidade", "Capacidade de desaparecer à vontade"));
            superpoderRepository.save(new SuperpoderEntity("Telepatia", "Ler e influenciar pensamentos alheios"));
            superpoderRepository.save(new SuperpoderEntity("Regeneração rápida", "Cura acelerada de ferimentos e doenças"));
            superpoderRepository.save(new SuperpoderEntity("Manipulação de fogo", "Criar e controlar chamas"));
            superpoderRepository.save(new SuperpoderEntity("Gelo e frio extremo", "Criar gelo e congelar objetos ou ambientes"));
            superpoderRepository.save(new SuperpoderEntity("Superinteligência", "Habilidade mental e lógica acima do normal"));
            superpoderRepository.save(new SuperpoderEntity("Telecinese", "Mover objetos apenas com o poder da mente"));
            System.out.println("Superpoderes carregados no banco H2!");
        }
    }

}
