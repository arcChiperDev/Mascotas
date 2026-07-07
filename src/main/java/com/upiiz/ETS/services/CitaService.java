package com.upiiz.ETS.services;

//Extends - Herencia - Heredar las propiedades de otra clase
//Implements - Usar o implementar los metodos de otra clase

import com.upiiz.ETS.models.Cita;
import com.upiiz.ETS.repositories.CitaRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CitaService implements CitaRepository {
    //Requerimos
    //1.- Acceso a una base de datos - Aun no
    //2.- Acceso a un listado en MEMORIA - Este si

    private List<Cita> citas;
    private int lastId = 0;

    public CitaService() {
        //Evitar en NULL pointer Exception
        citas = new ArrayList<Cita>();
        citas.add(new Cita(1,1,1,"2026-07-10","10:00","Revision general"));
        citas.add(new Cita(2,2,2,"2026-07-11","12:30","Vacunacion"));
        citas.add(new Cita(3,3,3,"2026-07-12","16:00","Consulta por alergia"));
        lastId=3;
    }

    @Override
    public void save(Cita cita) {
        lastId++;
        cita.setId(lastId);
        citas.add(cita);
    }

    @Override
    public List<Cita> findAll() {
        return citas;
    }

    //Investigamos programacion FUNCIONAL
    @Override
    public Cita getCita(int id) {
        return citas.stream()
                .filter(c -> c.getId() == id).findFirst().orElse(null);
    }

    @Override
    public void delete(int id) {
        citas.removeIf(c -> c.getId() == id);
    }

    @Override
    public void update(Cita cita) {
        //Como es por referencia, se actualiza en el listado de citas
        Cita c = getCita(cita.getId());
        if (c != null) {
            c.setMascotaId(cita.getMascotaId());
            c.setVeterinarioId(cita.getVeterinarioId());
            c.setFecha(cita.getFecha());
            c.setHora(cita.getHora());
            c.setMotivo(cita.getMotivo());
        }
    }

    //Metodos extras para usar en la API REST
    public Cita saveApi(Cita cita) {
        save(cita);
        return cita;
    }

    public boolean deleteApi(int id) {
        Cita cita = getCita(id);
        if (cita == null) {
            return false;
        }
        delete(id);
        return true;
    }

    public Cita updateApi(Cita cita) {
        Cita citaEncontrada = getCita(cita.getId());
        if (citaEncontrada == null) {
            return null;
        }
        update(cita);
        return getCita(cita.getId());
    }
}
