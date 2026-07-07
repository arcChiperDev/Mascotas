package com.upiiz.ETS.repositories;

import com.upiiz.ETS.models.Cita;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CitaRepository {
    public List<Cita> findAll();
    public Cita getCita(int id);
    public void save(Cita cita);
    public void delete(int id);
    public void update(Cita cita);
}
