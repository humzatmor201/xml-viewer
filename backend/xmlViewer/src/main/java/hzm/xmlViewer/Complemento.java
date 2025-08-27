package hzm.xmlViewer;

public class Complemento extends tag{
    private final String tipoTag = getClass().getSimpleName();
    private String FechaTimbrado;
    private String NoCertSAT;
    private String RFCProvCert;
    private String SelloCFD;
    private String SelloSAT;
    private String UUID;
    private String Version;


    public Complemento(String FechaTimbrado,
                       String NoCertSAT,
                       String RFCProvCert,
                       String SelloCFD,
                       String SelloSAT,
                       String UUID,
                       String Version){
        
        this.FechaTimbrado = FechaTimbrado.replace('T',' ');
        this.NoCertSAT = NoCertSAT;
        this.RFCProvCert = RFCProvCert;
        this.SelloCFD = SelloCFD;
        this.SelloSAT = SelloSAT;
        this.UUID = UUID;
        this.Version = Version;
    }

    public void setFechaTimbrado(String FechaTimbrado){
        this.FechaTimbrado = FechaTimbrado.replace('T',' ');
    }

    public String getFechaTimbrado(){
        return this.FechaTimbrado;
    }

    public void setNoCertSAT(String NoCertSAT){
        this.NoCertSAT = NoCertSAT;
    }

    public String getNoCertSAT(){
        return this.NoCertSAT;
    }

    public void setRFCProvCert(String RFCProvCert){
        this.RFCProvCert = RFCProvCert;
    }

    public String getRFCProvCert(){
        return this.RFCProvCert;
    }

    public void setSelloCFD(String SelloCFD){
        this.SelloCFD = SelloCFD;
    }

    public String getSelloCFD(){
        return this.SelloCFD;
    }

    public void setSelloSAT(String SelloSAT){
        this.SelloSAT = SelloSAT;
    }

    public String getSelloSAT(){
        return this.SelloSAT;
    }

    public void setUUID(String UUID){
        this.UUID = UUID;
    }

    public String getUUID(){
        return this.UUID;
    }

    public void setVersion(String Version){
        this.Version = Version;
    }

    public String getVersion(){
        return this.Version;
    }

    @Override
    public String toString(){
        return "Tag: \n" + this.getClass() + '\n' + 
               "Fecha de timbrado: " + this.FechaTimbrado + '\n' +
               "No. de certificado del SAT: " + this.NoCertSAT + '\n' +
               "RFCProvCert: " + this.RFCProvCert + '\n' +
               "Sello CFD: " + this.SelloCFD + '\n' +
               "Sello SAT: " + this.SelloSAT + '\n' +
               "UUID: " + this.UUID + '\n' +
               "Version: " + this.Version + '\n';
    }

    public String getTipoTag() {
        return tipoTag;
    }
}
