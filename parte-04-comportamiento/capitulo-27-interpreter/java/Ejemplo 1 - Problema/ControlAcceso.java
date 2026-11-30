public class ControlAcceso {

    public boolean permitirAcceso(boolean activo, boolean premium, boolean administrador) {
        return activo && (premium || administrador);
    }
}