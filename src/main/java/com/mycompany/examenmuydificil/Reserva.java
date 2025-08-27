package com.mycompany.examenmuydificil;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reserva {

    private String huesped;
    private int numeroHabitacion;
    private LocalDate entrada;
    private LocalDate salida; 

    public Reserva() {
    }

    public Reserva(String huesped, int numeroHabitacion, LocalDate entrada, LocalDate salida) {
        this.huesped = huesped;
        this.numeroHabitacion = numeroHabitacion;
        this.entrada = entrada;
        this.salida = salida;
    }

    public String getHuesped() { return huesped; }
    public void setHuesped(String huesped) { this.huesped = huesped; }

    public int getNumeroHabitacion() { return numeroHabitacion; }
    public void setNumeroHabitacion(int numeroHabitacion) { this.numeroHabitacion = numeroHabitacion; }

    public LocalDate getEntrada() { return entrada; }
    public void setEntrada(LocalDate entrada) { this.entrada = entrada; }

    public LocalDate getSalida() { return salida; }
    public void setSalida(LocalDate salida) { this.salida = salida; }

    public long diasReservados() {
        if (entrada == null || salida == null) return 0;
        return ChronoUnit.DAYS.between(entrada, salida);
    }

    public String resumen() {
        return "Reserva de " + huesped + " | hab=" + numeroHabitacion
                + " | entrada=" + entrada + " | salida=" + salida;
    }

    
    public static void main(String[] args) {
        Reserva r = new Reserva(
                "Fernando López",
                204,
                LocalDate.of(2025, 9, 1),
                LocalDate.of(2025, 9, 5)
        );

        System.out.println(r.resumen());
        System.out.println("Noches: " + r.diasReservados());
    }
}
