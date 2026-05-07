package com.utn.ejercicio9;

import com.utn.ejercicio9.entities.*;
import com.utn.ejercicio9.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.ArrayList;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProductorRepository productorRepository;
    private final CultivoRepository cultivoRepository;

    public DataInitializer(ProductorRepository productorRepository, CultivoRepository cultivoRepository) {
        this.productorRepository = productorRepository;
        this.cultivoRepository = cultivoRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // 1. Crear Perfil
        PerfilProductor perfil = new PerfilProductor();
        perfil.setContactoEmergencia("2634-112233");
        perfil.setObservaciones("Productor zona centro");

        // 2. Crear Productor
        Productor productor = new Productor();
        productor.setNombre("Elias");
        productor.setCuit("20-12345678-9");
        productor.setPerfil(perfil);

        // 3. Crear Campo
        Campo campo = new Campo();
        campo.setNombre("Establecimiento El Sol");
        campo.setHectareasTotales(200.0);
        campo.setProductor(productor);
        
        // Inicializar lista si es necesario y agregar
        if (productor.getCampos() == null) productor.setCampos(new ArrayList<>());
        productor.getCampos().add(campo);

        // 4. Crear Cultivo y Siembra
        Cultivo soja = new Cultivo();
        soja.setNombre("Soja");
        soja.setTipoGrano("Oleaginosa");
        cultivoRepository.save(soja);

        Suelo suelo = new Suelo();
        suelo.setTipo("Franco");
        suelo.setPh(6.5);

        Lote lote = new Lote();
        lote.setNumero(1);
        lote.setSuperficie(50.0);
        lote.setCampo(campo);
        lote.setSuelo(suelo);

        Siembra siembra = new Siembra();
        siembra.setFechaInicio(LocalDate.now());
        siembra.setEstado("En curso");
        siembra.setLote(lote);
        siembra.setCultivo(soja);

        if (lote.getSiembras() == null) lote.setSiembras(new ArrayList<>());
        lote.getSiembras().add(siembra);
        
        if (campo.getLotes() == null) campo.setLotes(new ArrayList<>());
        campo.getLotes().add(lote);

        // 5. Guardar todo
        productorRepository.save(productor);
        
        System.out.println("--------------------------------------------");
        System.out.println("¡SISTEMA LISTO Y DATOS CARGADOS!");
        System.out.println("--------------------------------------------");
    }
}