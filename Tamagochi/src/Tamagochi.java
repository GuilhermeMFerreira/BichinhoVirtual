public class Tamagochi {
    @Override
    public String toString() {
        return "----- Tamagochi -----" +
                " \nNome = " + nome +
                " \nFome = " + fome +
                " \nEnergia = " + energia +
                " \nHumor = " + getHumor() +
                " ";
    }

    //atributos
    private String nome;
    private Integer fome;
    private Integer energia;
    private String humor;


    //construtor 1
    public Tamagochi(String nome, Integer fome, Integer energia) {
        this.nome = nome;
        this.fome = 0;
        this.energia = 0;

    }

    public Tamagochi(String nome) {
        this.nome = nome;
    }
//metodo

    //Getters e Setters ---> NOME
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    //Getters e Setters ---> FOME
    public Integer getFome() {
        return fome;
    }

    public void setFome(int Fome) {
        if (Fome < 0) {
            System.out.println("A fome não pode ser menor que zero!");
        } else if (Fome > 100) {
            this.fome = 100;
            System.out.println(this.nome + " está no limite de fome!");
        } else {
            this.fome = Fome;
        }
    }

    //Getters e Setters ---> ENERGIA
    public Integer getEnergia() {
        return energia;
    }

    public void setEnergia(Integer energia) {
        if (energia < 0) {
            System.out.println("A energia não pode ser menor que 0");
        } else if (energia > 100) {
            this.energia = 100;
            System.out.println(this.nome + " está cheio de energia!!");
        } else {
            this.energia = energia;
        }
    }

    //Getters e Setters ---> HUMOR
//    public String getHumor() {
//        if (((fome + energia) / 2) <= 50) {
//            return humor = "está feliz!!";
//        } else if (((fome + energia) / 2) > 50) {
//            return humor = " está Bravo!!";
//        }else{
//            return "nada";
//        }
//    }
    public String getHumor() {
        int media = (fome + energia) /2;
        if (media < 50) {
            return humor = "está feliz!!";
        } else if (media > 50) {
            return humor = " está Bravo!!";
        }else{
            return "nada";
        }
    }



}