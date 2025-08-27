package hzm.xmlViewer;

import java.text.DecimalFormat;

public class Traslados extends tag{
    private final String tipoTag = getClass().getSimpleName();
    private String Base;
    private String Importe;
    private String Impuesto;
    private String TasaOCuota;
    private String TipoFactor;

    DecimalFormat df = new DecimalFormat("0.00");

    public Traslados(String Base,
                     String Importe,
                     String Impuesto,
                     String TasaOCuota,
                     String TipoFactor){
        
        this.Base = df.format(Double.parseDouble(Base));
        this.Importe = df.format(Double.parseDouble(Importe));
        this.Impuesto = Impuesto;
        this.TasaOCuota = df.format(Double.parseDouble(TasaOCuota) * 100);
        this.TipoFactor = TipoFactor;
    }

    public void setBase(String Base){
        this.Base = Base;
    }

    public String getBase(){
        return this.Base;
    }

    public void setImporte(String Importe){
        this.Importe = Importe;
    }

    public String getImporte(){
        return this.Importe;
    }

    public void setImpuesto(String Impuesto){
        this.Impuesto = Impuesto;
    }

    public String getImpuesto(){
        return this.Impuesto;
    }

    public void setTasaOCuota(String TasaOCuota){
        this.TasaOCuota = TasaOCuota;
    }

    public String getTasaOCuota(){
        return this.TasaOCuota;
    }

    public void setTipoFactor(String TipoFactor){
        this.TipoFactor = TipoFactor;
    }

    public String getTipoFactor(){
        return this.TipoFactor;
    }

    @Override
    public String toString(){
        return "Tag: \n" + this.getClass() + '\n' +
               "Base: " + this.Base + '\n' +
               "Importe: " + this.Importe + '\n' +
               "Impuesto: " + this.Impuesto + '\n' +
               "TasaOCuota: " + this.TasaOCuota + '\n' +
               "TipoFactor: " + this.TipoFactor + '\n';
    }

    public String getTipoTag() {
        return tipoTag;
    }
}
