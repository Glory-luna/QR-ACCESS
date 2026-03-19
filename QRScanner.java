import com.github.sarxos.webcam.Webcam;
import java.awt.image.BufferedImage;
import com.google.zxing.*;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;
import java.io.*;

public class QRScanner {

    public static void main(String[] args) {

        Webcam webcam = Webcam.getDefault();
        webcam.open();

        System.out.println("📷 Show QR to camera...");

        while (true) {
            try {
                BufferedImage image = webcam.getImage();
                if (image == null) continue;

                LuminanceSource source =
                        new BufferedImageLuminanceSource(image);

                BinaryBitmap bitmap =
                        new BinaryBitmap(new HybridBinarizer(source));

                Result result =
                        new MultiFormatReader().decode(bitmap);

                String scannedData = result.getText();

                System.out.println("Scanned: " + scannedData);

                checkAccess(scannedData);
                break;

            } catch (Exception e) {
                // keeps scanning until QR detected
            }
        }
    }

    public static void checkAccess(String scannedData) {

        try {
            BufferedReader br = new BufferedReader(new FileReader("employees.txt"));
            String line;
            boolean allowed = false;

            while ((line = br.readLine()) != null) {
                if (line.equals(scannedData)) {
                    allowed = true;
                    break;
                }
            }

            br.close();

            if (allowed) {
                System.out.println("✅ ENTRY ALLOWED");
                System.out.println("Welcome to Office");

                VideoPlayer.playVideo();   // animation call

            } else {
                System.out.println("❌ ENTRY NOT ALLOWED");
                System.out.println("Contact Manager");
            }

        } catch (Exception e) {
            System.out.println("Error reading employee file");
        }
    }
}