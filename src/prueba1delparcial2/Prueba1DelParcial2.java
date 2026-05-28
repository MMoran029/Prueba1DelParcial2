/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prueba1delparcial2;

import javax.swing.*;
import java.awt.*;
import java.io.File;
/**
 *
 * @author mjosu
 */
public class Prueba1DelParcial2 {

    static int txt = 0;
    static int java = 0; 
    static int pdf = 0;
    static int otros = 0;

    public static void main(String[] args) {
        
        JFrame frame = new JFrame("Analizador de Archivos");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800,600);
        frame.setLayout(new BorderLayout(10,10));
        JPanel panelInputs = new JPanel(new GridBagLayout());
        panelInputs.setBorder(BorderFactory.createEmptyBorder(10,10,5,10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JTextField campoRuta = new JTextField();
        JTextField campoBusqueda = new JTextField();
        JButton btnExaminar = new JButton("Examinar...");
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panelInputs.add(new JLabel("Directorio raiz:"),gbc);
        JPanel panelRuta = new JPanel(new BorderLayout(5, 0));
        panelRuta.add(campoRuta, BorderLayout.CENTER);
        panelRuta.add(btnExaminar, BorderLayout.EAST);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        panelInputs.add(panelRuta,gbc);
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panelInputs.add(new JLabel("Texto de busqueda:"),gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        panelInputs.add(campoBusqueda, gbc);

        JButton btnAnalizar = new JButton("Analizar");
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1.0;
        panelInputs.add(btnAnalizar, gbc);

        JTextArea areaResultados = new JTextArea();
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font("Monospaced",Font.PLAIN,13));
        JScrollPane scroll = new JScrollPane(areaResultados);
        frame.add(panelInputs, BorderLayout.NORTH);
        frame.add(scroll, BorderLayout.CENTER);

        btnExaminar.addActionListener(e ->{
            JFileChooser chooser = new JFileChooser();
            chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            chooser.setCurrentDirectory(new File(System.getProperty("user.home")));
            if (chooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
                campoRuta.setText(chooser.getSelectedFile().getAbsolutePath());
            }
        });

        btnAnalizar.addActionListener(e ->{
            String ruta =campoRuta.getText().trim();
            String busqueda = campoBusqueda.getText().trim();
            
            File directorio=new File(ruta);
            if (!directorio.exists()){
                JOptionPane.showMessageDialog(frame,"La ruta no existe.","Error",JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!directorio.isDirectory()){
                JOptionPane.showMessageDialog(frame,"La ruta no es un directorio.","Error",JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            txt = 0;
            java = 0;
            pdf = 0;
            otros = 0;
            
            
            StringBuilder sb = new StringBuilder();
            contarArchivos(directorio);
            sb.append("=== CONTEO POR EXTENSION ===\n");
            sb.append("TXT:   ").append(txt).append(" archivos\n");
            sb.append("JAVA:  ").append(java).append(" archivos\n");
            sb.append("PDF:   ").append(pdf).append(" archivos\n");
            sb.append("OTROS: ").append(otros).append(" archivos\n\n");
            sb.append("=== BUSQUEDA: \"").append(busqueda).append("\" ===\n");
            if (busqueda.isEmpty()) {
                sb.append("(No ingresaste texto de búsqueda)\n");
            } else {
                StringBuilder resultados = new StringBuilder();
                buscarArchivos(directorio, busqueda, resultados);
                if (resultados.length() == 0) {
                    sb.append("No se encontraron archivos que coincidan con los criterios.\n");
                } else {
                    sb.append(resultados);
                }
            }

            areaResultados.setText(sb.toString());
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static void contarArchivos(File dir){
        File[] contenido=dir.listFiles();
        if (contenido==null){
            return;
        }

        for (File f:contenido){
            if (f.isDirectory()){
                contarArchivos(f);
            } 
            else {
                String nombre = f.getName().toLowerCase();
                if (nombre.endsWith(".txt")){
                    txt++;
                }
                else if (nombre.endsWith(".java")){
                    java++;
                }
                else if (nombre.endsWith(".pdf")){
                    pdf++;
                }
                else{
                    otros++;
                }
            }
        }
    }

    static void buscarArchivos(File dir, String texto, StringBuilder resultado){
        File[] contenido = dir.listFiles();
        if (contenido == null) return;

        for (File f : contenido) {
            if (f.isDirectory()){
                buscarArchivos(f, texto, resultado);
            } 
            else{
                if (f.getName().toLowerCase().contains(texto.toLowerCase())){
                    resultado.append(f.getAbsolutePath()).append("\n");
                }
            }
        }
    }
}