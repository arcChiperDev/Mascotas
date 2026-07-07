package com.upiiz.ETS.repositories;

import com.upiiz.ETS.models.Veterinario;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VeterinarioRepository {
    public List<Veterinario> findAll();
    public Veterinario getVeterinario(int id);
    public void save(Veterinario veterinario);
    public void delete(int id);
    public void update(Veterinario veterinario);
}
