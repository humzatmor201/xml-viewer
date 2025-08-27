package hzm.xmlViewer;


public class Receptor extends tag{
    private final String tipoTag = getClass().getSimpleName();
    private String nombre;
    private String RFC;
    private String regimenFiscal;
    private String usoCFDI;
    private String domicilioFiscal;

    public Receptor(String RFC, String nombre, String regimenFiscal, String usoCFDI, String domicilioFiscal){
        this.nombre = nombre;
        this.RFC = RFC;
        this.regimenFiscal = regimenFiscal;
        this.domicilioFiscal = domicilioFiscal;
        this.usoCFDI = usoCFDI;
    }

    //Getter y setter para usoCFDI
    public void setUsoCFDI(String usoCFDI){
        this.usoCFDI = usoCFDI;
    }

    public String getUsoCFDI(){
        return this.usoCFDI;
    }

    //Getter y setter para domicilioFiscal
    public void setDomicilioFiscal(String domicilioFiscal){
        this.domicilioFiscal = domicilioFiscal;
    }

    public String getDomicilioFiscal(){
        return this.domicilioFiscal;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRFC() {
        return this.RFC;
    }

    public void setRFC(String RFC) {
        this.RFC = RFC;
    }

    public String getRegimenFiscal() {
        return this.regimenFiscal;
    }

    public void setRegimenFiscal(String regimenFiscal) {
        this.regimenFiscal = regimenFiscal;
    }

    @Override
    public String toString(){
        return "Tag: " + this.getClass() + '\n' +
               "Nombre: " + this.nombre + '\n' +
               "RFC: " + this.RFC + '\n' +
               "RegimenFiscal: " + this.regimenFiscal + '\n' +
               "UsoCFDI: " + this.usoCFDI + '\n' +
               "DomicilioFiscal: " + this.domicilioFiscal + '\n';
    }

    public String getTipoTag() {
        return this.tipoTag;
    }
}
