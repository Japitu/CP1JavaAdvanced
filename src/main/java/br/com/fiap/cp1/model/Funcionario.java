package br.com.fiap.cp1.model;

import br.com.fiap.cp1.annotation.Coluna;
import br.com.fiap.cp1.annotation.Descricao;
import jakarta.persistence.*;


@Entity
@Table(name = "T_FUNCIONARIO")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "TIPO_FUNCIONARIO", discriminatorType = DiscriminatorType.STRING)
@DiscriminatorValue("FUNCIONARIO")
@Descricao(descricao = "Tabela que armazena todos os funcionários da empresa")
public class Funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_funcionario")
    @SequenceGenerator(name = "seq_funcionario", sequenceName = "SEQ_FUNCIONARIO",
            allocationSize = 1)
    @Column(name = "ID_FUNCIONARIO")
    private Long id;

    @Coluna(nome = "NM_FUNCIONARIO", tipo = "VARCHAR2(100)", obrigatorio = true)
    @Column(name = "NM_FUNCIONARIO", nullable = false, length = 100)
    private String nome;

    @Coluna(nome = "NR_HORAS_TRABALHADAS", tipo = "NUMBER(10,2)", obrigatorio = true)
    @Column(name = "NR_HORAS_TRABALHADAS", nullable = false)
    private double horasTrabalhadas;

    @Coluna(nome = "VL_HORA", tipo = "NUMBER(10,2)", obrigatorio = true)
    @Column(name = "VL_HORA", nullable = false)
    private double valorHora;



    public Funcionario() {}

    public Funcionario(String nome, double horasTrabalhadas, double valorHora) {
        this.nome = nome;
        this.horasTrabalhadas = horasTrabalhadas;
        this.valorHora = valorHora;
    }


    public double calcularSalario() {
        return horasTrabalhadas * valorHora;
    }

    public void imprimirInformacao() {
        System.out.println("====================================");
        System.out.println("  INFORMAÇÕES DO FUNCIONÁRIO");
        System.out.println("====================================");
        System.out.println("  Nome              : " + nome);
        System.out.println("  Horas Trabalhadas : " + horasTrabalhadas + "h");
        System.out.println("  Valor por Hora    : R$ " + String.format("%.2f", valorHora));
        System.out.println("  Salário Final     : R$ " + String.format("%.2f", calcularSalario()));
        System.out.println("====================================");
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getHorasTrabalhadas() { return horasTrabalhadas; }
    public void setHorasTrabalhadas(double horasTrabalhadas) { this.horasTrabalhadas = horasTrabalhadas; }

    public double getValorHora() { return valorHora; }
    public void setValorHora(double valorHora) { this.valorHora = valorHora; }

    @Override
    public String toString() {
        return "Funcionario{id=" + id + ", nome='" + nome + "', salario=R$"
                + String.format("%.2f", calcularSalario()) + "}";
    }
}
