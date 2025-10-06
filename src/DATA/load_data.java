


package DATA;

import CODE.read_csv;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;


/**
 *
 * @author khaviya
 */
public class load_data {
    
    public static List<read_csv> loadcsv(File file){
        List<read_csv> super_market = new ArrayList<>();
        try{
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            boolean headskip = false;
            while ((line = reader.readLine()) != null) {
                if (headskip) {
                    headskip = true;
                    continue;
                    
                }
                String[] parts = line.split(",");
                if (parts.length >= 8) {
                    read_csv pro = new read_csv(parts[0],parts[1],parts[2],parts[3],parts[4], parts[5],parts[6],parts[7],parts[8]);
                    super_market.add(pro);
                    
                    
                }
                
            }
            reader.close();
            
        }catch (Exception e ){
            JOptionPane.showConfirmDialog(null, e);
            
        }
    
    
        return super_market;
    
}
}
