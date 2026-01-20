package com.classbook.demo // <--- ¡ESTA ES LA CLAVE! Debe coincidir con tu DemoApplication

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class PruebaController {

    @GetMapping("/saludo")
    fun saludar(): String {
        return "¡Hola! Ahora sí nos conectamos correctamente."
    }
}