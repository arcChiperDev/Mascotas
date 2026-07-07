package com.upiiz.ETS.repositories;

import com.upiiz.ETS.models.Mascota;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MascotaRepository {
    public List<Mascota> findAll();
    public Mascota getMascota(int id);
    public void save(Mascota mascota);
    public void delete(int id);
    public void update(Mascota mascota);
}
