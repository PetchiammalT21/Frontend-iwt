import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.*;

public class LoginformDOM {
    public static void main(String[] args) {
        try {
            
            File xmlFile = new File("loginform.xml");
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(xmlFile);
            
         
            doc.getDocumentElement().normalize();
            
           
            NodeList users = doc.getElementsByTagName("user");

            
            String targetName = "Shreya";

            
            for (int i = 0; i < users.getLength(); i++) {
                Node userNode = users.item(i);

                if (userNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element userElement = (Element) userNode;

                    String name = userElement.getElementsByTagName("name").item(0).getTextContent();

                    if (name.equals(targetName)) {
                        String email = userElement.getElementsByTagName("email").item(0).getTextContent();
                        String password = userElement.getElementsByTagName("password").item(0).getTextContent();
                        String age = userElement.getElementsByTagName("age").item(0).getTextContent();
                        String gender = userElement.getElementsByTagName("gender").item(0).getTextContent();
                        NodeList favourites = userElement.getElementsByTagName("favourites").item(0).getChildNodes();

                        StringBuilder favList = new StringBuilder();
                        for (int j = 0; j < favourites.getLength(); j++) {
                            if (favourites.item(j).getNodeType() == Node.ELEMENT_NODE) {
                                favList.append(favourites.item(j).getTextContent()).append(" ");
                            }
                        }

                        String state = userElement.getElementsByTagName("state").item(0).getTextContent();

                        System.out.println("User Information for " + targetName + ":");
                        System.out.println("Name: " + name);
                        System.out.println("Email: " + email);
                        System.out.println("Password: " + password);
                        System.out.println("Age: " + age);
                        System.out.println("Gender: " + gender);
                        System.out.println("Favourites: " + favList.toString().trim());
                        System.out.println("State: " + state);
                        break; 
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
