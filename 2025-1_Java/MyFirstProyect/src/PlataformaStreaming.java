import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PlataformaStreaming {
    private ArrayList<Suscripcion> suscripciones;
    private ArrayList<Usuario>usuarios;
    private List<CanalStreaming> canales;
    private Scanner arch;

    public PlataformaStreaming(String nombre)throws FileNotFoundException {
        suscripciones=new ArrayList<>();
        usuarios=new ArrayList<>();
        canales=new ArrayList<>();
        arch=new Scanner(new File(nombre));
    }

    public void cargarDatos(){
        cargarCanales();
        cargarUsuarios();
        cargarSuscriciones();
    }

    private void cargarCanales() {
        while (arch.hasNext()) {
            CanalStreaming canal = new CanalStreaming();
            if (!canal.leer(arch)) {
                arch.next();
                break;
            }
            canales.add(canal);
        }
    }
    private void cargarUsuarios(){
        while(true){
            Usuario aux=new Usuario();
            if(!aux.leer(arch)) break;
            usuarios.add(aux);
        }
    }

    private void cargarSuscriciones(){
        while(arch.hasNext()){
            Suscripcion aux;
            String tipo=arch.next();
            if(tipo.compareTo("BASICA")==0)
                aux=new SuscripcionBasica();
            else
                if(tipo.compareTo("PREMIUM")==0)
                    aux=new SuscripcionPremium();
                else
                    aux= new SuscripcionVip();
            aux.leer(arch);
            suscripciones.add(aux);
        }
    }
    private Usuario buscarUsuario(int id) {
        for (Usuario usuario : this.usuarios) {
            if (usuario.getId() == id) {
                return usuario;
            }
        }

        return null;
    }
    public void imprimirReporte() {
        System.out.println("==============================================================================================================================");
        System.out.println("                                                          REPORTE DE USUARIOS");
        System.out.println("==============================================================================================================================");

        System.out.printf(
                "%-4s %-20s %-10s %-4s %-12s %-12s %-12s %-25s %-20s\n", "ID", "Nombre Completo", "DNI", "Edad", "Ciudad",
                "F. Nac", "Teléfono", "Email", "Ocupación" );
        System.out.println("------------------------------------------------------------------------------------------------------------------------------");
        for (Usuario u : usuarios) {
            u.imprimir();
        }
        System.out.println("==============================================================================================================================");
    }


}
