package common;

import dao.InvertoryUtils;
import java.io.File;
import javax.swing.JOptionPane;

public class OpenPdf {

    public static void openById(String id) {

        try {

            File pdfFile = new File(InvertoryUtils.billPath + id + ".pdf");

            if (pdfFile.exists()) {

                Runtime.getRuntime().exec(
                        "rundll32 url.dll,FileProtocolHandler " 
                        + pdfFile.getAbsolutePath()
                );

            } else {

                JOptionPane.showMessageDialog(null, "File does not exist");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, e);

        }
    }
}