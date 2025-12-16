import entities.Product;

import java.io.*;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Enter the file path: ");
        String strPath = sc.nextLine();

        File path = new File(strPath);
        boolean succes = new File(path.getParent() + "/out").mkdir();
        File outPath = new File(path.getParent()+"/out");
        List<Product> p = new ArrayList<>();
        try(
                BufferedReader br = new BufferedReader(new FileReader(path));
                BufferedWriter bw = new BufferedWriter(new FileWriter(outPath + File.separator + "summary.csv")))
        {
            String line = br.readLine();
            while(line != null)
            {
                String[] conteudo = line.split(",");
                String nome = conteudo[0];
                double valor = Double.parseDouble(conteudo[1]);
                int quantidade = Integer.parseInt(conteudo[2]);
                p.add(new Product(nome, valor, quantidade));
                line = br.readLine();
            }
            for(Product ps : p)
            {
                bw.write(ps.getName() + "," + ps.total());
                bw.newLine();
            }
        }
        catch (Exception e)
        {
            System.out.println("error: " + e.getMessage());
        }

        sc.close();



    }
}