package br.com.fiap.cp1.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;


@Entity
@DiscriminatorValue("ESTAGIARIO")
public class FuncionarioEstagiario extends Funcionario {

    @Column(name = "VL_AUXILIO_TRANSPORTE")
    private double auxilioTransporte;

    @Column(name = "NM_CURSO")
    private String curso;


    public FuncionarioEstagiario() {}

    public FuncionarioEstagiario(String nome, double horasTrabalhadas, double valorHora,
                                  double auxilioTransporte, String curso) {
        super(nome, horasTrabalhadas, valorHora);
        this.auxilioTransporte = auxilioTransporte;
        this.curso = curso;
    }

    @Override
    public double calcularSalario() {
        return super.calcularSalario() + auxilioTransporte;
    }

    @Override
    public void imprimirInformacao() {
        System.out.println("====================================");
        System.out.println("  INFORMAÇÕES - ESTAGIÁRIO");
        System.out.println("====================================");
        System.out.println("  Nome              : " + getNome());
        System.out.println("  Curso             : " + curso);
        System.out.println("  Horas Trabalhadas : " + getHorasTrabalhadas() + "h");
        System.out.println("  Valor por Hora    : R$ " + String.format("%.2f", getValorHora()));
        System.out.println("  Auxílio Transporte: R$ " + String.format("%.2f", auxilioTransporte));
        System.out.println("  Salário Final     : R$ " + String.format("%.2f", calcularSalario()));
        System.out.println("====================================");
    }

    public double getAuxilioTransporte() { return auxilioTransporte; }
    public void setAuxilioTransporte(double auxilioTransporte) { this.auxilioTransporte = auxilioTransporte; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
}
