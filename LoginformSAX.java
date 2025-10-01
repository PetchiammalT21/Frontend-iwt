import java.io.File;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class LoginformSAX {

    public static void main(String[] args) {
        try{
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser saxParser = factory.newSAXParser();
            DefaultHandler handler = new DefaultHandler() {
                boolean isName = false;
                boolean isEmail = false;
                boolean isPassword = false;
                boolean isAge = false;
                boolean isGender = false;
                boolean isFavourite = false;
                boolean isState = false;
                StringBuilder userData = new StringBuilder();
                StringBuilder favList = new StringBuilder();

                @Override
                public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
                    if (qName.equalsIgnoreCase("name")) {
                        isName = true;
                    } else if (qName.equalsIgnoreCase("email")) {
                        isEmail = true;
                    } else if (qName.equalsIgnoreCase("password")) {
                        isPassword = true;
                    } else if (qName.equalsIgnoreCase("age")) {
                        isAge = true;
                    } else if (qName.equalsIgnoreCase("gender")) {
                        isGender = true;
                    } else if (qName.equalsIgnoreCase("item")) {
                        isFavourite = true;
                    } else if (qName.equalsIgnoreCase("state")) {
                        isState = true;
                    }
                }

                @Override
                public void characters(char[] ch, int start, int length) throws SAXException {
                    if (isName) {
                        userData.append("Name: ").append(new String(ch, start, length)).append("\n");
                        isName = false;
                    } else if (isEmail) {
                        userData.append("Email: ").append(new String(ch, start, length)).append("\n");
                        isEmail = false;
                    } else if (isPassword) {
                        userData.append("Password: ").append(new String(ch, start, length)).append("\n");
                        isPassword = false;
                    } else if (isAge) {
                        userData.append("Age: ").append(new String(ch, start, length)).append("\n");
                        isAge = false;
                    } else if (isGender) {
                        userData.append("Gender: ").append(new String(ch, start, length)).append("\n");
                        isGender = false;
                    } else if (isFavourite) {
                        favList.append(new String(ch, start, length)).append(", ");
                        isFavourite = false;
                    } else if (isState) {
                        userData.append("Favourites: ").append(favList.toString().replaceAll(", $", "")).append("\n");
                        userData.append("State: ").append(new String(ch, start, length)).append("\n");
                        System.out.println(userData.toString().trim());
                        userData.setLength(0);  
                        favList.setLength(0);  
                        System.out.println(); 
                        isState = false;
                    }
                }
            };
            File inputFile = new File("loginform.xml");
            saxParser.parse(inputFile, handler);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
