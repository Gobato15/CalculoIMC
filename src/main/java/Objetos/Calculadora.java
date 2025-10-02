/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Objetos;

/**
 *
 * @author mauricio.rgobato
 */
public class Calculadora {

    private double peso;
    private double altura;
    private double imc;
    private String situacao;

    public Calculadora(double peso, double altura) {
        setPeso(peso);
        setAltura(altura);
        calculaIMC();
    }

    private void calculaIMC() {
        imc = this.peso / (this.altura * this.altura);
        defineSituacao();
    }
    private void defineSituacao() {
        if (imc < 17) {
            situacao = ("Muito Abaixo do Peso");
        } else if (imc > 17 && imc <= 18.49){
            situacao = ("Abaixo do Peso");
        }else if (imc > 18.49 && imc <= 24.99){
            situacao = ("Peso Normal");
        }else if (imc >= 25 && imc <= 29.99){
            situacao = ("Acima do Peso");
        }else if (imc >= 30 && imc <= 34.99){
            situacao = ("Obesidade I");
        }else if (imc >= 35 && imc <= 39.99){
            situacao = ("Obesidade II");
        }else if (imc > 40){
            situacao = ("Obesidade III");
        }
}
    /**
     * @return the peso
     */
    public double getPeso() {
        return peso;
    }

    /**
     * @param peso the peso to set
     */
    public void setPeso(double peso) {
        this.peso = peso;
    }

    /**
     * @return the altura
     */
    public double getAltura() {
        return altura;
    }

    /**
     * @param altura the altura to set
     */
    public void setAltura(double altura) {
        this.altura = altura;
    }

    /**
     * @return the imc
     */
    public double getImc() {
        return imc;
    }

    /**
     * @param imc the imc to set
     */
    public void setImc(double imc) {
        this.imc = imc;
    }

    /**
     * @return the situação
     */
    public String getSituação() {
        return situacao;
    }

    /**
     * @param situação the situação to set
     */
    public void setSituação(String situação) {
        this.situacao = situação;
    }

}
