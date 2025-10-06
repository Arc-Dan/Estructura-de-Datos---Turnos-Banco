/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.edejercicios.edejercicios;

/**
 *
 * @author dag13
 */
public class Turno {
    
    //Número de turno: A001
    public String numero;
    //Nombre del cliente: Jose Alvarez
    public String cliente;

    //Constructor vacío
    public Turno(){}
    //Constructor
    public Turno(String numero, String cliente) {
        this.numero = numero;
        this.cliente = cliente;
    }
    
    //Se sobreescribe el método "toString"
    @Override
    public String toString() {
        return "Turno{" + "numero=" + numero + ", cliente=" + cliente + '}';
    }
    /**
     * @return the numero
     */
    public String getNumero() {
        return numero;
    }

    /**
     * @param numero the numero to set
     */
    public void setNumero(String numero) {
        this.numero = numero;
    }

    /**
     * @return the cliente
     */
    public String getCliente() {
        return cliente;
    }

    /**
     * @param cliente the cliente to set
     */
    public void setCliente(String cliente) {
        this.cliente = cliente;
    }    
}
