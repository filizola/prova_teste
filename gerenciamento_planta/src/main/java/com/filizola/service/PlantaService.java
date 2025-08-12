package com.filizola.service;


import com.filizola.entity.Planta;
import com.filizola.repository.PlantaRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PlantaService {

    private final PlantaRepository plantaRepository;

    public PlantaService(PlantaRepository plantaRepository) {
        this.plantaRepository = plantaRepository;
    }

    public Planta criarPlanta(Planta planta) {
        if (plantaRepository.existsByCodigo(planta.getCodigo())) {
            throw new RuntimeException("Código de planta já existe");
        }
        return plantaRepository.save(planta);
    }

    public Planta atualizarPlanta(Long id, Planta plantaAtualizada) {
        Planta planta = plantaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Planta não encontrada"));

        if (!planta.getCodigo().equals(plantaAtualizada.getCodigo())
                && plantaRepository.existsByCodigo(plantaAtualizada.getCodigo())) {
            throw new RuntimeException("Código de planta já existe");
        }

        planta.setCodigo(plantaAtualizada.getCodigo());
        planta.setDescricao(plantaAtualizada.getDescricao());
        return plantaRepository.save(planta);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void excluirPlanta(Long id) {
        if (!plantaRepository.existsById(id)) {
            throw new RuntimeException("Planta não encontrada");
        }
        plantaRepository.deleteById(id);
    }

    public Optional<Planta> buscarPorCodigo(String codigo) {
        return plantaRepository.findByCodigo(codigo);
    }

    public List<Planta> listarTodas() {
        return plantaRepository.findAll();
    }
}
