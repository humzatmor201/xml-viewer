package hzm.xmlViewer;

import java.util.ArrayList;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class test extends DefaultHandler{

    ArrayList<tag> tagBuffer = new ArrayList<>();

    @Override
    public void startElement(String uri, String localName,
            String qName, Attributes attributes)
            throws SAXException {

        switch(qName){
            case "cfdi:Comprobante" -> tagBuffer.add(new Comprobante(attributes.getValue("Certificado"),
                                                                     attributes.getValue("CondicionesDePago"),
                                                                     attributes.getValue("Exportacion"),
                                                                     attributes.getValue("Fecha"),
                                                                     attributes.getValue("Folio"),
                                                                     attributes.getValue("FormaPago"),
                                                                     attributes.getValue("LugarExpedicion"),
                                                                     attributes.getValue("MetodoPago"),
                                                                     attributes.getValue("Moneda"),
                                                                     attributes.getValue("NoCertificado"),
                                                                     attributes.getValue("Sello"),
                                                                     attributes.getValue("Serie"),
                                                                     attributes.getValue("SubTotal"),
                                                                     attributes.getValue("TipoDeComprobante"),
                                                                     attributes.getValue("Total"),
                                                                     attributes.getValue("Version")));

            case "cfdi:Emisor" -> tagBuffer.add(new Emisor(attributes.getValue("Rfc"),
                                                           attributes.getValue("Nombre"),
                                                           attributes.getValue("RegimenFiscal")));

            case "cfdi:Receptor" -> tagBuffer.add(new Receptor(attributes.getValue("Rfc"),
                                                               attributes.getValue("Nombre"),
                                                               attributes.getValue("RegimenFiscal"),
                                                               attributes.getValue("UsoCFDI"),
                                                               attributes.getValue("DomicilioFiscalReceptor")));

            case "cfdi:Concepto" -> tagBuffer.add(new Concepto(attributes.getValue("Cantidad"),
                                                               attributes.getValue("ClaveProdServ"),
                                                               attributes.getValue("ClaveUnidad"),
                                                               attributes.getValue("Descripcion"),
                                                               attributes.getValue("Importe"),
                                                               attributes.getValue("NoIdentificacion"),
                                                               attributes.getValue("ObjetoImp"),
                                                               attributes.getValue("ValorUnitario"),
                                                               attributes.getValue("Unidad")));

            case "cfdi:Traslado" -> tagBuffer.add(new Traslados(attributes.getValue("Base"),
                                                                attributes.getValue("Importe"),
                                                                attributes.getValue("Impuesto"),
                                                                attributes.getValue("TasaOCuota"),
                                                                attributes.getValue("TipoFactor")));

            case "tfd:TimbreFiscalDigital" -> tagBuffer.add(new Complemento(attributes.getValue("FechaTimbrado"),
                                                                            attributes.getValue("NoCertificadoSAT"),
                                                                            attributes.getValue("RfcProvCertif"),
                                                                            attributes.getValue("SelloCFD"),
                                                                            attributes.getValue("SelloSAT"),
                                                                            attributes.getValue("UUID"),
                                                                            attributes.getValue("Version")));
        }
    }

    public ArrayList<tag> getTagBuffer(){
            return this.tagBuffer;
        }
}