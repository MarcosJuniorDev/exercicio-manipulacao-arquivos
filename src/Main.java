import entities.Product;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.nio.file.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Enter the file path: ");
        String strPath = sc.nextLine();
        try
        {
            handleFiles(strPath);
        } catch (Exception e)
        {
            System.out.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }


        sc.close();



    }
    public static void handleFiles(String strPath)
    {
        Path userPath = Paths.get(strPath);
        Path outPath = Paths.get(userPath.getParent().toString(), "out");
        try
        {
            Files.createDirectories(outPath);
            System.out.println("Directory created: " + outPath.toString());
        }
        catch (IOException e)
        {
            System.out.println("Error creating directory: " + e.getMessage());
        }


        try(
                BufferedReader br = Files.newBufferedReader(userPath);
                BufferedWriter bw = Files.newBufferedWriter(outPath.resolve("summary.csv"), StandardCharsets.UTF_8))
        {
            List<Product> p = new ArrayList<>();
            String line = br.readLine();
            while(line != null)
            {
                System.out.println(line);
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
    }

}