package Utilis;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class propertyFileReder {
    public static String PropertyReader(String filepath, String key)   {
        String value=null;
       try(FileInputStream input= new FileInputStream(filepath)){
          // load a propertirs file
           Properties prop= new Properties();
           prop.load(input);
           value=prop.getProperty(key);
       } catch (IOException ex) {
           ex.printStackTrace();
       }

return value;
    }
}
