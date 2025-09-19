package ClassPackage;

public class Procesador {

    private String Name;
    private int Age;
    private String Email;

    public Procesador(String _name, int _age, String _email) {
        this.Name = _name;
        this.Age = _age;
        this.Email = _email;
    }

    public String Message() {
        return "Bienvenido " + this.Name
                +", Se ha guardado tu cuenta con el correo: " + this.Email
                +" !Disfruta tu estancia &#128521!";
    }
}
