package model;

public class Funcionario {

    private String nome;
    private String cargo;
    private double salario;
    private int anosExperiencia;

    public Funcionario() {
        this.salario = 1520.00;
        this.cargo = "Auxiliar";
    }

    public Funcionario(String nome) {
        this();
        this.nome = nome;
    }

    public Funcionario(String nome, int anosExperiencia, double salario) {
        this(nome);
        this.nome = nome;
        this.anosExperiencia = anosExperiencia;
    }

    public Funcionario(String nome, int anosExperiencia, double salario, String cargo) {
        this(nome, anosExperiencia, salario);
        this.cargo = cargo;
    }

    private final int QNT_MESES_ANO = 12; // estudo de constante/padronização

    public void apresentar() {
        System.out.println("Nome: " + getNome());
        System.out.println("Cargo: " + getCargo());
        System.out.println("Sálario: " + getSalario());
        System.out.println("Anos experiencia: " + getAnosExperiencia());
        System.out.println("Salario anual: " + calcularSalarioAnual());
    }

    private double calcularSalarioAnual() {
        return salario * QNT_MESES_ANO;
    }

    public void aumentarSalario(double percentual) {
        if (percentual > 0) {
            double indice = percentual / 100;
            salario += (salario * indice);
        } else {
            System.out.println("Não foi possível realizar o aumento salarial!");
        }
    }

    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public int getAnosExperiencia() {
        return anosExperiencia < 0 ? 0 : anosExperiencia;
    }

    public void setAnosExperiencia(int anosExperiencia) {
        this.anosExperiencia = anosExperiencia;
    }
}
