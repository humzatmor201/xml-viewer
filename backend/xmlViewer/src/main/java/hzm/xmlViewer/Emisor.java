package hzm.xmlViewer;


public class Emisor extends tag{
    private final String tipoTag = getClass().getSimpleName();
    private String RFC;
    private String nombre;
    private String regimenFiscal;

    public Emisor(String RFC, String nombre, String regimenFiscal){
        this.RFC = RFC;
        this.nombre = nombre;
        this.regimenFiscal = regimenFiscal;
    }

    //Getter y setter para RFC
    public void setRFC(String RFC){
        this.RFC = RFC;
    }

    public String getRFC(){
        return this.RFC;
    }

    //Getter y setter para nombre
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getNombre(){
        return this.nombre;
    }

    //Getter y setter para regimenFiscal
    public void setRegimenFiscal(String regimenFiscal){
        this.regimenFiscal = regimenFiscal;
    }

    public String getRegimenFiscal(){
        return this.regimenFiscal;
    }

    @Override
    public String toString(){
        return "Tag: \n" + this.getClass() + '\n' +
               "Nombre: " + this.nombre + '\n' +
               "RFC: " + this.RFC + '\n' +
               "RegimenFiscal: " + this.regimenFiscal + '\n';
    }

    public String getTipoTag() {
        return this.tipoTag;
    }
}
