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
@RequestMapping("visualizador-xml") //http://localhost:8080/visualizador-xml/tags
@CrossOrigin(value = "http://localhost:4200")
public class controlador {
    String nombreArchivo;

    @PostMapping("/tags")
    public void  cacharArchivo(@RequestBody Map<String, String> payload) {
        nombreArchivo = payload.get("nombreArchivo");
    }

    @GetMapping("/tags")
    public ArrayList<tag> obtenerListaTags() throws IOException{
        test handler = new test();
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();

            SAXParser parser = factory.newSAXParser();

            if(!(nombreArchivo == null)){
                parser.parse("C:\\xml_viewer\\xml_viewer\\xml\\" + nombreArchivo, handler);
                nombreArchivo = null;
            }
            
            
        } catch (ParserConfigurationException | SAXException ex) {
            System.out.println(ex.getMessage());
        }

        return (ArrayList<tag>) handler.getTagBuffer();
    }
    
}
