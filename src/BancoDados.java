import java.util.ArrayList;
import java.io.*;

public class BancoDados {

    public static ArrayList<Produto> produtos = new ArrayList<>();
    public static ArrayList<Funcionario> funcionarios = new ArrayList<>();
    public static ArrayList<Usuario> usuarios = new ArrayList<>();

    static String arquivoProdutos = "produtos.dat";
    static String arquivoFuncionarios = "funcionarios.dat";
    static String arquivoUsuarios = "usuarios.dat";

    // CARREGAR DADOS
    public static void carregar(){

        try{
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivoProdutos));
            produtos = (ArrayList<Produto>) ois.readObject();
            ois.close();
        }catch(Exception e){}

        try{
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivoFuncionarios));
            funcionarios = (ArrayList<Funcionario>) ois.readObject();
            ois.close();
        }catch(Exception e){}

        try{
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivoUsuarios));
            usuarios = (ArrayList<Usuario>) ois.readObject();
            ois.close();
        }catch(Exception e){

            usuarios.add(new Usuario("admin","123"));
        }
    }

    public static void salvar(){

        try{
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivoProdutos));
            oos.writeObject(produtos);
            oos.close();
        }catch(Exception e){}

        try{
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivoFuncionarios));
            oos.writeObject(funcionarios);
            oos.close();
        }catch(Exception e){}

        try{
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivoUsuarios));
            oos.writeObject(usuarios);
            oos.close();
        }catch(Exception e){}
    }
}