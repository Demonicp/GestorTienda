/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.modelo;

/**
 *
 * @author Juan David
 */
public class Cliente extends Persona {

    private String email;

    public Cliente(String email, long identificacion, String nombres, String apellidos, String telefono) {
        super(identificacion, nombres, apellidos, telefono);
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

}
