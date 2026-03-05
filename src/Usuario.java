import java.io.Serializable;

public class Usuario implements Serializable {

    String usuario;
    String senha;

    public Usuario(String usuario, String senha){
        this.usuario = usuario;
        this.senha = senha;
    }
}