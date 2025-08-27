package hzm.xmlViewer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.xml.sax.SAXException;

@RestController
//Endpoint que recibirá información del frontend
@RequestMapping("visualizador-xml") //http://localhost:8080/visualizador-xml/tags
//CrossOrigin que definirá de qué otros lugares recibirá requests
@CrossOrigin(value = "http://localhost:4200")
public class controlador {
    String nombreArchivo;

    //Endpoint POST que recibirá del frontend el nombre del archivo para su análisis
    @PostMapping("/tags")
    public void  cacharArchivo(@RequestBody Map<String, String> payload) {
        //Extraerá el nombre del archivo del JSON (interpretará la entidad que reciba como una dupla key-value)
        nombreArchivo = payload.get("nombreArchivo");
    }

    //Endpoint GET que procesará la información del archivo y la devolverá al frontend en formato JSON
    @GetMapping("/tags")
    public ArrayList<tag> obtenerListaTags() throws IOException{
        //Instancia de test, para analizar archivos XML
        test handler = new test();
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();

            SAXParser parser = factory.newSAXParser();

            //Condicionante que verifica si se recibió un nombre de archivo no nulo:
            //si recibe un nombre nulo, solo se salta la sentencia,
            //sino, añade el nombre al path indicado abajo para que SAX pueda acceder a él
            if(!(nombreArchivo == null)){
                //IMPORTANTE: Cambiar path si el proyecto se cambia de locación
                parser.parse("C:\\git\\xml_viewer\\xml\\" + nombreArchivo, handler);
                //Limpia el nombre del archivo recibido para evitar errores
                nombreArchivo = null;
            }
            
            
        } catch (ParserConfigurationException | SAXException ex) {
            System.out.println(ex.getMessage());
        }

        //Finalmente, devolverá al frontend todas las clases instanciadas en JSON
        return (ArrayList<tag>) handler.getTagBuffer();
    }
    
}
