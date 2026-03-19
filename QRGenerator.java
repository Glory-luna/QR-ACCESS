import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;
import com.google.zxing.*;
import com.google.zxing.client.j2se.*;
import com.google.zxing.common.*;

public class QRGenerator {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {

            System.out.println("\nEmployee " + i);

            System.out.print("Enter Employee ID: ");
            String empId = sc.nextLine();

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            String data = empId + "-" + name;

            generateQR(data);

            // ✅ ADD THIS PART HERE
            FileWriter fw = new FileWriter("employees.txt", true);
            fw.write(data + "\n");
            fw.close();

            System.out.println("QR Generated & Saved for " + name);
        }

        sc.close();
    }

    public static void generateQR(String data) throws Exception {

        BitMatrix matrix = new MultiFormatWriter()
                .encode(data, BarcodeFormat.QR_CODE, 300, 300);

        File file = new File("qr_" + data + ".png");

        MatrixToImageWriter.writeToPath(matrix, "PNG", file.toPath());
    }
}
