package com.tnt.ventaplanes.controllers;

import com.tnt.ventaplanes.models.Compra;
import com.tnt.ventaplanes.models.Plan;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/planes")
public class ComercioController {

    private List<Plan> planes = List.of(
            new Plan(1L, "5 Horas", 175000),
            new Plan(2L, "10 Horas", 325000),
            new Plan(3L, "15 Horas", 480000)
    );
    private List<Compra> historial = new ArrayList<>();
    private Long contadorId = 1L;

    @GetMapping
    public List<Plan> listar() { return planes; }

    @PostMapping("/comprar")
    public Compra comprar(@RequestBody Map<String, Long> request) {
        Plan p = planes.stream().filter(x -> x.getId().equals(request.get("id"))).findFirst().get();

        Compra c = new Compra(contadorId++, p.getNombre(), p.getValor(), "PENDIENTE");
        historial.add(c);

        new RestTemplate().postForObject("http://localhost:8081/api/banco/procesar", c, String.class);

        return c;
    }

    @PostMapping("/callback")
    public void recibirPago(@RequestBody Map<String, Object> respuesta) {
        Long id = Long.valueOf(respuesta.get("id").toString());
        String resultado = respuesta.get("resultado").toString();

        historial.stream()
                .filter(c -> c.getIdCompra().equals(id))
                .forEach(c -> c.setEstado(resultado));

        System.out.println("Compra " + id + " actualizada a: " + resultado);
    }
}