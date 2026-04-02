package com.example.educore.controller;

import com.example.educore.model.Registro;
import com.example.educore.service.RegistroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/registros")
public class RegistroController {
    private final RegistroService repos;

    public RegistroController(RegistroService repos) {

        this.repos = repos;
    }
    @GetMapping
    public ResponseEntity<?> listarRegistros(){
        try{
            List<Registro> registro= repos.obtenerRegistros();
            return ResponseEntity.ok(registro);

        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("error al listar registro");
        }
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@Valid @PathVariable Integer id){
        try{
            Registro registro = repos.buscaPorId(id);
            if(registro==null){
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("registro no encontrado");

            }
            return ResponseEntity.ok(registro);

        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("error al buscar el registro");
        }
    }
    @PostMapping
    public ResponseEntity<?> guardarRegistro(@Valid @RequestBody Registro reg){
        try{
            if(reg.getId()==null|| reg.getNombre()==null|| reg.getRut()==null|| reg.getNivel()==null ||reg.getEstado()==null || reg.getRol()==null || reg.getFecha()==null){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("error asegurese de que los datos no esten vacios");
            }
            if(repos.existePorId(reg.getId())){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("error el id del registro ya existe");
            }
            Registro registroNuevo = repos.guardarRegistro(reg);
            return ResponseEntity.status(HttpStatus.CREATED).body("nuevo registro creado");

        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("error al actualizar el registro");
        }

    }
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarRegistro( @PathVariable Integer id, @Valid @RequestBody  Registro re){
        try{
            if(re.getId()==null||re.getRut()==null||re.getNombre()==null||re.getFecha()==null||re.getRol()==null||re.getEstado()==null||re.getNivel()==null){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("error asegurese de que los campos no esten vacios");
            }
            if(repos.existePorId(id)){
                repos.actualizarRegistro(re);
                return ResponseEntity.ok("Registro actualizado");
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("id de registro no encontrado");

        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("error al actualizar el registro");
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarRegistro( @PathVariable Integer id){
        try{
            if(!repos.existePorId(id)){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("error el registro no existe");
            }
            repos.eliminar(id);
            return ResponseEntity.ok("registro eliminado");

        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("error al eliminar producto");
        }
    }
}
