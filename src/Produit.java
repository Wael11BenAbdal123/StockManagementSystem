import java.awt.*;
import javax.swing.*;

public class Produit extends JFrame {
    public Produit() {
        this.setBounds(100, 20, 1200, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Gestion des Produits");

        JLabel l1 = new JLabel("Gestion des Produits");
        JLabel l2 = new JLabel("Numéro Produit :");
        JLabel l3 = new JLabel("Description :");
        JLabel l4 = new JLabel("Couleur :");
        JLabel l5 = new JLabel("Poids (g) :");
        JLabel l6 = new JLabel("Quantité Stock :");
        JLabel l7 = new JLabel("Numéro Rayon :"); // Mise à jour de l'étiquette
        JLabel l8 = new JLabel("Taille :");
        JLabel l9 = new JLabel("En Promotion :");
        JLabel l10 = new JLabel("Prix (€) :");

        JTextField t1 = new JTextField(10); // Pour NumProd
        JTextField t2 = new JTextField(15); // Pour DesProd
        JTextField t3 = new JTextField(10); // Pour Couleur
        JTextField t4 = new JTextField(8);  // Pour Poids
        JTextField t5 = new JTextField(8);  // Pour Qte_Stk
        JTextField t6 = new JTextField(10); // Remplacement du JComboBox par JTextField pour NumRayon
        JTextField t7 = new JTextField(8);  // Pour Taille
        JCheckBox t8 = new JCheckBox();     // Remplacement du JComboBox par JCheckBox pour EnPromotion
        JTextField t9 = new JTextField(8);  // Pour Prix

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
        p14.setLayout(new FlowLayout(FlowLayout.RIGHT));
        p14.add(l8);

        JPanel p15 = new JPanel();
        p15.setLayout(new FlowLayout(FlowLayout.LEFT));
        p15.add(t7);

        JPanel p16 = new JPanel();
        p16.setLayout(new FlowLayout(FlowLayout.RIGHT));
        p16.add(l9);

        JPanel p17 = new JPanel();
        p17.setLayout(new FlowLayout(FlowLayout.LEFT));
        p17.add(t8);

        JPanel p18 = new JPanel();
        p18.setLayout(new FlowLayout(FlowLayout.RIGHT));
        p18.add(l10);

        JPanel p19 = new JPanel();
        p19.setLayout(new FlowLayout(FlowLayout.LEFT));
        p19.add(t9);

        JPanel p20 = new JPanel();
        p20.setLayout(new FlowLayout());
        p20.add(b1);

        JPanel p21 = new JPanel();
        p21.setLayout(new FlowLayout());
        p21.add(b2);

        JPanel p22 = new JPanel();
        p22.setLayout(new FlowLayout());
        p22.add(b3);

        JPanel p23 = new JPanel();
        p23.setLayout(new GridLayout(9, 2, 10, 10)); // Toujours 9 champs
        p23.add(p2);
        p23.add(p3);
        p23.add(p4);
        p23.add(p5);
        p23.add(p6);
        p23.add(p7);
        p23.add(p8);
        p23.add(p9);
        p23.add(p10);
        p23.add(p11);
        p23.add(p12);
        p23.add(p13);
        p23.add(p14);
        p23.add(p15);
        p23.add(p16);
        p23.add(p17);
        p23.add(p18);
        p23.add(p19);

        JPanel p24 = new JPanel();
        p24.setLayout(new GridLayout(1, 3, 10, 10));
        p24.add(p20);
        p24.add(p21);
        p24.add(p22);

        JPanel p25 = new JPanel();
        p25.setLayout(new GridLayout(3, 1, 0, 20));
        p25.add(p1);
        p25.add(p23);
        p25.add(p24);

        this.setLayout(new FlowLayout());
        this.add(p25);
        this.show();
    }
}