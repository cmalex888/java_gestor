/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeloGestor2;

/**
 *
 * @author acamacho
 */
public class Productos {
    private int iditem;
    private String Referencia;
    private String Descripcion;
    private String Unidad_medida;
    private int Valor_uni;


    public Productos(){}

    public Productos(int iditem, String referencia, String descripcion, String unidad_medida, int valor_uni){
        this.iditem = iditem;
        this.Referencia = referencia;
        this.Descripcion = descripcion;
        this.Unidad_medida = unidad_medida;
        this.Valor_uni = valor_uni;

    }

    public int getIditem() {
        return iditem;
    }

    public void setIditem(int iditem) {
        this.iditem = iditem;
    }

    public String getReferencia() {
        return Referencia;
    }

    public void setReferencia(String Referencia) {
        this.Referencia = Referencia;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String Descripcion) {
        this.Descripcion = Descripcion;
    }

    public String getUnidad_medida() {
        return Unidad_medida;
    }

    public void setUnidad_medida(String Unidad_medida) {
        this.Unidad_medida = Unidad_medida;
    }

    public int getValor_uni() {
        return Valor_uni;
    }

    public void setValor_uni(int Valor_uni) {
        this.Valor_uni = Valor_uni;
    }

    @Override
    public String toString() {
        return "Productos{" + "iditem=" + iditem + ", Referencia=" + Referencia + ", Descripcion=" + Descripcion + ", Unidad_medida=" + Unidad_medida + ", Valor_uni=" + Valor_uni + '}';
    }

   
}
