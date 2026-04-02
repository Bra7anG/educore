package com.example.educore.service;

import com.example.educore.model.Registro;
import com.example.educore.repository.RegistroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RegistroService {
    private final RegistroRepository repo;

    public RegistroService(RegistroRepository repo) {

        this.repo = repo;
    }
    public List<Registro> obtenerRegistros(){

        return repo.findAll();
    }
    public Registro buscaPorId(Integer id){
        Optional<Registro> registro = repo.findById(id);
        return registro.orElse(null);
    }
    public Registro guardarRegistro(Registro reg){

        return repo.save(reg);
    }
    public Registro actualizarRegistro(Registro reg){
        if(reg.getId()!=null&& repo.existsById(reg.getId())){
            return repo.save(reg);
        }
        return null;

    }
    public boolean existePorId(Integer id){

        return repo.existsById(id);
    }
    public void eliminar(Integer id){

        repo.deleteById(id);
    }

}
