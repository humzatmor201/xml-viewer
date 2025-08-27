package hzm.xmlViewer;

import java.text.DecimalFormat;

public class Comprobante extends tag{
    private final String tipoTag = getClass().getSimpleName();
    private String Certificado;
    private String CondPago;
    private String Exportacion;
    private String Fecha;
    private String Folio;
    private String FormaPago;
    private String LugarExpedicion;
    private String MetodoPago;
    private String Moneda;
    private String NoCertificado;
    private String Sello;
    private String Serie;
    private String SubTotal;
    private String TipoComp;
    private String Total;
    private String Version;

    DecimalFormat df = new DecimalFormat("0.00");


    public Comprobante(String Certificado,
                       String CondPago,
                       String Exportacion,
                       String Fecha,
                       String Folio,
                       String FormaPago,
                       String LugarExpedicion,
                       String MetodoPago,
                       String Moneda,
                       String NoCertificado,
                       String Sello,
                       String Serie,
                       String SubTotal,
                       String TipoComp,
                       String Total,
                       String Version){
        
        this.Certificado = Certificado;
        this.CondPago = CondPago;
        this.Exportacion = Exportacion;
        this.Fecha = Fecha.replace('T', ' ');
        this.Folio = Folio;
        this.FormaPago = FormaPago;
        this.LugarExpedicion = LugarExpedicion;
        this.MetodoPago = MetodoPago;
        this.Moneda = Moneda;
        this.NoCertificado = NoCertificado;
        this.Sello = Sello;
        this.Serie = Serie;
        this.SubTotal = df.format(Double.parseDouble(SubTotal));
        this.TipoComp = TipoComp;
        this.Total = df.format(Double.parseDouble(Total));
        this.Version = Version;
    }

    public void setCertificado(String Certificado){
        this.Certificado = Certificado;
    }

    public String getCertificado(){
        return this.Certificado;
    }

    public void setCondPago(String CondPago){
        this.CondPago = CondPago;
    }

    public String getCondPago(){
        return this.CondPago;
    }

    public void setExportacion(String Exportacion){
        this.Exportacion = Exportacion;
    }

    public String getExportacion(){
        return this.Exportacion;
    }

    public void setFecha(String Fecha){
        this.Fecha = Fecha;
    }

    public String getFecha(){
        return this.Fecha;
    }

    public void setFolio(String Folio){
        this.Folio = Folio;
    }

    public String getFolio(){
        return this.Folio;
    }

    public void setFormaPago(String FormaPago){
        this.FormaPago = FormaPago;
    }

    public String getFormaPago(){
        return this.FormaPago;
    }

    public void setLugarExpedicion(String LugarExpedicion){
        this.LugarExpedicion = LugarExpedicion;
    }

    public String getLugarExpedicion(){
        return this.LugarExpedicion;
    }

    public void setMetodoPago(String MetodoPago){
        this.MetodoPago = MetodoPago;
    }

    public String getMetodoPago(){
        return this.MetodoPago;
    }

    public void setMoneda(String Moneda){
        this.Moneda = Moneda;
    }

    public String getMoneda(){
        return this.Moneda;
    }

    public void setNoCertificado(String NoCertificado){
        this.NoCertificado = NoCertificado;
    }

    public String getNoCertificado(){
        return this.NoCertificado;
    }

    public void setSello(String Sello){
        this.Sello = Sello;
    }

    public String getSello(){
        return this.Sello;
    }

    public void setSerie(String Serie){
        this.Serie = Serie;
    }

    public String getSerie(){
        return this.Serie;
    }

    public void setSubTotal(String SubTotal){
        this.SubTotal = SubTotal;
    }

    public String getSubTotal(){
        return this.SubTotal;
    }

    public void setTipoComp(String TipoComp){
        this.TipoComp = TipoComp;
    }

    public String getTipoComp(){
        return this.TipoComp;
    }

    public void setTotal(String Total){
        this.Total = Total;
    }

    public String getTotal(){
        return this.Total;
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
               "Certificado: " + this.Certificado + '\n' +
               "CondPago: " + this.CondPago + '\n' +
               "Exportacion: " + this.Exportacion + '\n' +
               "Fecha y hora: " + this.Fecha + '\n' +
               "Folio: " + this.Folio + '\n' +
               "FormaPago: " + this.FormaPago + '\n' +
               "LugarExpedicion: " + this.LugarExpedicion + '\n' +
               "MetodoPago: " + this.MetodoPago + '\n' +
               "Moneda: " + this.Moneda + '\n' +
               "NoCertificado: " + this.NoCertificado + '\n' +
               "Sello: " + this.Sello + '\n' +
               "Serie: " + this.Serie + '\n' +
               "Subtotal: " + this.SubTotal + '\n' +
               "TipoComp: " + this.TipoComp + '\n' +
               "Total: " + this.Total + '\n' +
               "Version: " + this.Version + '\n';
    }

    public String getTipoTag() {
        return tipoTag;
    }
}
