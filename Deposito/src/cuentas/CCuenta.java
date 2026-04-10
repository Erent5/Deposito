package cuentas;
/**
*Clase que representa una cuenta bancaria.
*Permite consultar el saldo, ingresar dinero y retirar dinero.
*
*@author Estephania
*/
public class CCuenta {


    private String nombre;
    private String cuenta;
    private double saldo;
    private double tipoInterés;
/**
 * Constructor sin parámetros.
 */
    public CCuenta()
    {
    }
/**
 * Constructor con parámetros para crear uan cuenta.
 * @param nom Nombre del titular.
 * @param cue Número de cuenta.
 * @param sal Saldo inicial.
 * @param tipo Tipo de interés.
 */
    public CCuenta(String nom, String cue, double sal, double tipo)
    {
        nombre =nom;
        cuenta=cue;
        saldo=sal;
    }
/**
 * Devuelve el saldo a actual de la cuenta.
 * 
 * @return saldo actual
 */
    public double estado()
    {
        return saldo;
    }
/**
 * Permite ingresar uan cantidad en la cuenta.
 * 
 * @param cantidad cantidad a ingresar.
 * @throws Exception se lanza si la cantidad es negativa.
 */
    public void ingresar(double cantidad) throws Exception
    {
        if (cantidad<0)
            throw new Exception("No se puede ingresar una cantidad negativa");
        saldo = saldo + cantidad;
    }
/**
 * Permite retirar una cantidad en la cuenta.
 * 
 * @param cantidad cantidad a retirar.
 * @throws Exception se lanza si al cantidad es negativa o el saldo es insuficiente.
 */
    public void retirar(double cantidad) throws Exception
    {
        if (cantidad <= 0)
            throw new Exception ("No se puede retirar una cantidad negativa");
        if (estado()< cantidad)
            throw new Exception ("No se hay suficiente saldo");
        saldo = saldo - cantidad;
    }
    public String getNombre() {
    return nombre;
    }
    public void setNombre(String nombre) {
    this.nombre = nombre;
    }
    public String getCuenta() {
    return cuenta;
    }
    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }
    public double getSaldo() {
    return saldo;
    }
    public void setSaldo(double saldo) {
    this.saldo = saldo;
    }
    public double getTipoInterés() {
    return tipoInterés;
    }
    public void setTipoInterés(double tipoInterés) {
    this.tipoInterés = tipoInterés;
    }
}



