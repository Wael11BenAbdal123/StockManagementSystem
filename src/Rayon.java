import java.awt.*;
import javax.swing.*;

public class Rayon extends JFrame {
    public Rayon() {
        this.setBounds(100, 20, 1200, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Gestion des Rayons");

        JLabel l1 = new JLabel("Gestion des Rayons");
        JLabel l2 = new JLabel("Numéro Rayon :");
        JLabel l3 = new JLabel("Adresse :");
        JLabel l4 = new JLabel("Surface (m²) :");
        JLabel l5 = new JLabel("Est Actif :");
        JLabel l6 = new JLabel("Capacité Max :");
        JLabel l7 = new JLabel("Étage :");

        JTextField t1 = new JTextField(10); // Pour NumRayon
        JTextField t2 = new JTextField(20); // Pour Adresse
        JTextField t3 = new JTextField(8);  // Pour Surface
        String[] actifOptions = {"Oui", "Non"};
        JComboBox t4 = new JComboBox(actifOptions); // Pour EstActif
        JTextField t5 = new JTextField(8);  // Pour CapaciteMax
        JTextField t6 = new JTextField(15); // Pour Etage

        JButton b1 = new JButton("Ajouter");
        JButton b2 = new JButton("Modifier");
        JButton b3 = new JButton("Supprimer");

        JPanel p1 = new JPanel();
        p1.setLayout(new FlowLayout());
        p1.add(l1);

        JPanel p2 = new JPanel();
        p2.setLayout(new FlowLayout(FlowLayout.RIGHT));
        p2.add(l2);

        JPanel p3 = new JPanel();
        p3.setLayout(new FlowLayout(FlowLayout.LEFT));
        p3.add(t1);

        JPanel p4 = new JPanel();
        p4.setLayout(new FlowLayout(FlowLayout.RIGHT));
        p4.add(l3);

        JPanel p5 = new JPanel();
        p5.setLayout(new FlowLayout(FlowLayout.LEFT));
        p5.add(t2);

        JPanel p6 = new JPanel();
        p6.setLayout(new FlowLayout(FlowLayout.RIGHT));
        p6.add(l4);

        JPanel p7 = new JPanel();
        p7.setLayout(new FlowLayout(FlowLayout.LEFT));
        p7.add(t3);

        JPanel p8 = new JPanel();
        p8.setLayout(new FlowLayout(FlowLayout.RIGHT));
        p8.add(l5);

        JPanel p9 = new JPanel();
        p9.setLayout(new FlowLayout(FlowLayout.LEFT));
        p9.add(t4);

        JPanel p10 = new JPanel();
        p10.setLayout(new FlowLayout(FlowLayout.RIGHT));
        p10.add(l6);

        JPanel p11 = new JPanel();
        p11.setLayout(new FlowLayout(FlowLayout.LEFT));
        p11.add(t5);

        JPanel p12 = new JPanel();
        p12.setLayout(new FlowLayout(FlowLayout.RIGHT));
        p12.add(l7);

        JPanel p13 = new JPanel();
        p13.setLayout(new FlowLayout(FlowLayout.LEFT));
        p13.add(t6);

        JPanel p14 = new JPanel();
        p14.setLayout(new FlowLayout());
        p14.add(b1);

        JPanel p15 = new JPanel();
        p15.setLayout(new FlowLayout());
        p15.add(b2);

        JPanel p16 = new JPanel();
        p16.setLayout(new FlowLayout());
        p16.add(b3);

        JPanel p17 = new JPanel();
        p17.setLayout(new GridLayout(6, 2, 10, 10)); // 6 champs maintenant
        p17.add(p2);
        p17.add(p3);
        p17.add(p4);
        p17.add(p5);
        p17.add(p6);
        p17.add(p7);
        p17.add(p8);
        p17.add(p9);
        p17.add(p10);
        p17.add(p11);
        p17.add(p12);
        p17.add(p13);

        JPanel p18 = new JPanel();
        p18.setLayout(new GridLayout(1, 3, 10, 10)); // Boutons
        p18.add(p14);
        p18.add(p15);
        p18.add(p16);

        JPanel p19 = new JPanel();
        p19.setLayout(new GridLayout(3, 1, 0, 20)); // Espacement vertical
        p19.add(p1);
        p19.add(p17);
        p19.add(p18);

        this.setLayout(new FlowLayout());
        this.add(p19);
        this.show();
    }
}