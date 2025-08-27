package hzm.xmlViewer;

import java.text.DecimalFormat;

public class Concepto extends tag{
    private final String tipoTag = getClass().getSimpleName();
    private double Cantidad;
    private String ClaveProdServ;
    private String ClaveUnidad;
    private String Descripcion;
    private String Importe;
    private String NoID;
    private String ObjetoImp;
    private String ValorUnitario;
    private String Unidad;

    DecimalFormat df = new DecimalFormat("0.00");


    public Concepto(String Cantidad,
                    String ClaveProdServ,
                    String ClaveUnidad,
                    String Descripcion,
                    String Importe,
                    String NoID,
                    String ObjetoImp,
                    String ValorUnitario,
                    String Unidad){
        
        this.Cantidad = Double.parseDouble(Cantidad);
        this.ClaveProdServ = ClaveProdServ;
        this.ClaveUnidad = ClaveUnidad;
        this.Descripcion = Descripcion;
        this.Importe = df.format(Double.parseDouble(Importe));
        this.NoID = NoID;
        this.ObjetoImp = ObjetoImp;
        this.Unidad = Unidad;
        this.ValorUnitario = df.format(Double.parseDouble(ValorUnitario));
    }

    public void setCantidad(double Cantidad){
        this.Cantidad = Cantidad;
    }

    public double getCantidad(){
        return this.Cantidad;
    }

    public void setClaveProdServ(String ClaveProdServ){
        this.ClaveProdServ = ClaveProdServ;
    }

    public String getClaveProdServ(){
        return this.ClaveProdServ;
    }

    public void setClaveUnidad(String ClaveUnidad){
        this.ClaveUnidad = ClaveUnidad;
    }

    public String getClaveUnidad(){
        return this.ClaveUnidad;
    }

    public void setDescripcion(String Descripcion){
        this.Descripcion = Descripcion;
    }

    public String getDescripcion(){
        return this.Descripcion;
    }

    public void setImporte(String Importe){
        this.Importe = Importe;
    }

    public String getImporte(){
        return this.Importe;
    }

    public void setNoID(String NoID){
        this.NoID = NoID;
    }

    public String getNoID(){
        return this.NoID;
    }

    public void setObjetoImp(String ObjetoImp){
        this.ObjetoImp = ObjetoImp;
    }

    public String getObjetoImp(){
        return this.ObjetoImp;
    }

    public void setValorUnitario(String ValorUnitario){
        this.ValorUnitario = ValorUnitario;
    }

    public String getValorUnitario(){
        return this.ValorUnitario;
    }

    public void setUnidad(String Unidad){
        this.Unidad = Unidad;
    }

    public String getUnidad(){
        return this.Unidad;
    }

    @Override
    public String toString(){
        return "Tag: \n" + this.getClass() + '\n' +
               "Cantidad: " + this.Cantidad + '\n' +
               "ClaveProdServ: " + this.ClaveProdServ + '\n' +
               "ClaveUnidad: " + this.ClaveUnidad + '\n' +
               "Descripcion: " + this.Descripcion + '\n' +
               "Importe: " + this.Importe + '\n' +
               "NoID: " + this.NoID + '\n' +
               "ObjetoImp: " + this.ObjetoImp + '\n' +
               "ValorUnitario: " + this.ValorUnitario + '\n' +
               "Unidad: " + this.Unidad + '\n';
    }

    public String getTipoTag() {
        return tipoTag;
    }
}
