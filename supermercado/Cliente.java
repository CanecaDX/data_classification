package supermercado;

public class Cliente {
    private String name;
    private String CPF;

    public Cliente(String name, String CPF) {
        this.name = name;
        this.CPF = CPF;
    }

    public String getName(){
        return name; 
    }

    public String getCPF(){
        return CPF; 
    }
}
