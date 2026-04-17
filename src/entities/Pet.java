package entities;

import enums.Sexo;
import enums.Tipo;
import exceptions.ValidationException;
import util.Constantes;

public class Pet {

    private String name;
    private Tipo tipo;
    private String sexo;
    private String endereco;
    private Double idade;
    private Double peso;
    private String raca;
    private String caminhoArquivo;

    public Pet() {
    }

    public Pet(String name, Tipo tipo, Sexo sexo, String endereco, Double idade, Double peso, String raca) {
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("Nome nao pode ser vazio.");
        }
        String nomeLimpo = name.trim();

        String[] partes = nomeLimpo.split(" ");
        if (partes.length < 2) {
            throw new ValidationException("O nome deve conter nome e sobronome.");
        }

        if (!nomeLimpo.matches("[A-Za-z ]+")) {
            throw new ValidationException("O nome deve conter apenas letras.");
        }
        if (peso != null && (peso > 60 || peso < 0.5)) {
            throw new ValidationException("Peso invalido! O peso deve estar entre 0.5kg e 60kg.");
        }
        if (idade != null && (idade > 20 || idade < 0)) {
            throw new ValidationException("Idade invalida! A idade nao deve passar de 20 anos ou menor que 0.");
        }
        if (!raca.matches("[A-Za-z ]+")) {
            throw new ValidationException("A raca deve conter apenas letras.");
        }

        this.name = padronizarNome(nomeLimpo);
        this.tipo = tipo;
        if (sexo == Sexo.F) {
            this.sexo = "Femea";
        }
        if (sexo == Sexo.M) {
            this.sexo = "Macho";
        }
        this.endereco = endereco;
        this.idade = idade;
        this.peso = peso;
        this.raca = (raca.equals(Constantes.NAO_INFORMADO)) ? raca : padronizarNome(raca);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("Nome nao pode ser vazio.");
        }
        String nomeLimpo = name.trim();

        String[] partes = nomeLimpo.split(" ");
        if (partes.length < 2) {
            throw new ValidationException("O nome deve conter nome e sobronome.");
        }

        if (!nomeLimpo.matches("[A-Za-z ]+")) {
            throw new ValidationException("O nome deve conter apenas letras.");
        }
        this.name = padronizarNome(nomeLimpo);
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        if (sexo == Sexo.F) {
            this.sexo = "Femea";
        }
        if (sexo == Sexo.M) {
            this.sexo = "Macho";
        }
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Double getIdade() {
        return idade;
    }

    public void setIdade(Double idade) {
        if (idade != null && (idade > 20 || idade < 0)) {
            throw new ValidationException("Idade invalida! A idade nao deve passar de 20 anos ou menor que 0.");
        }
        this.idade = idade;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        if (peso != null && (peso > 60 || peso < 0.5)) {
            throw new ValidationException("Peso invalido! O peso deve estar entre 0.5kg e 60kg.");
        }
        this.peso = peso;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        if (!raca.matches("[A-Za-z ]+")) {
            throw new ValidationException("Error: A raca deve conter apenas letras ");
        }
        this.raca = padronizarNome(raca);
    }

    public String getCaminhoArquivo() {
        return caminhoArquivo;
    }

    public void setCaminhoArquivo(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
    }

    public String padronizarNome(String nome) {
        String[] partes = nome.toLowerCase().split("\\s+");
        StringBuilder resultado = new StringBuilder();

        for (String parte : partes) {
            if (!parte.isEmpty()) {
                resultado.append(parte.substring(0, 1).toUpperCase() + parte.substring(1)).append(" ");
            }
        }
        return resultado.toString().trim();
    }

    @Override
    public String toString() {
        return name
                + " - " + tipo
                + " - " + sexo
                + " - " + endereco
                + " - " + (idade == null ? Constantes.NAO_INFORMADO : idade + " anos")
                + " - " + (peso == null ? Constantes.NAO_INFORMADO : peso + "kg")
                + " - " + raca;
    }
}