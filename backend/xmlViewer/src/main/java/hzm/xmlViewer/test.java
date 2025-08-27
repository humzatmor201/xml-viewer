package hzm.xmlViewer;

import java.util.ArrayList;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

//Clase no estática test, para extraer la información de los XML en instancias de clase
public class test extends DefaultHandler{

    //ArrayList que almacenará todos los tags instanciados más adelante
    ArrayList<tag> tagBuffer = new ArrayList<>();

    //Sobreescritura de método usado de la librería SAX para extraer la información de las tags XML
    //e instanciar las correspondientes clases
    @Override
    public void startElement(String uri, String localName,
            String qName, Attributes attributes)
            throws SAXException {
        
        //Sentencia switch para detectar el nombre de la tag que vaya inspeccionando el código
        //SAX puede extraer información tanto de los atributos de las tags, como del contenido de las mismas.
        //En este caso, se analizaron los XMLs y se extrajeron los atributos más importantes de cada uno:
        switch(qName){
            //Se instancia la clase Comprobante si SAX detecta una tag del mismo tipo, y dicha instancia de añade a la lista tagBuffer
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
            //Lo mismo con Emisor
            case "cfdi:Emisor" -> tagBuffer.add(new Emisor(attributes.getValue("Rfc"),
                                                           attributes.getValue("Nombre"),
                                                           attributes.getValue("RegimenFiscal")));
            //Receptor
            case "cfdi:Receptor" -> tagBuffer.add(new Receptor(attributes.getValue("Rfc"),
                                                               attributes.getValue("Nombre"),
                                                               attributes.getValue("RegimenFiscal"),
                                                               attributes.getValue("UsoCFDI"),
                                                               attributes.getValue("DomicilioFiscalReceptor")));
            //Concepto
            case "cfdi:Concepto" -> tagBuffer.add(new Concepto(attributes.getValue("Cantidad"),
                                                               attributes.getValue("ClaveProdServ"),
                                                               attributes.getValue("ClaveUnidad"),
                                                               attributes.getValue("Descripcion"),
                                                               attributes.getValue("Importe"),
                                                               attributes.getValue("NoIdentificacion"),
                                                               attributes.getValue("ObjetoImp"),
                                                               attributes.getValue("ValorUnitario"),
                                                               attributes.getValue("Unidad")));
            //Traslado
            case "cfdi:Traslado" -> tagBuffer.add(new Traslados(attributes.getValue("Base"),
                                                                attributes.getValue("Importe"),
                                                                attributes.getValue("Impuesto"),
                                                                attributes.getValue("TasaOCuota"),
                                                                attributes.getValue("TipoFactor")));
            // y Timbre Fiscal Digital
            case "tfd:TimbreFiscalDigital" -> tagBuffer.add(new Complemento(attributes.getValue("FechaTimbrado"),
                                                                            attributes.getValue("NoCertificadoSAT"),
                                                                            attributes.getValue("RfcProvCertif"),
                                                                            attributes.getValue("SelloCFD"),
                                                                            attributes.getValue("SelloSAT"),
                                                                            attributes.getValue("UUID"),
                                                                            attributes.getValue("Version")));
        }
    }

    //Método getter para proporcionar el ArrayList tagBuffer ya con la información filtrada
    public ArrayList<tag> getTagBuffer(){
            return this.tagBuffer;
        }
}