
package com.mycompany.aplikasikasir;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;


class Barang {

    private String namaBarang;
    private int hargaBarang;
    private int jumlah;

    public Barang(String namaBarang, int hargaBarang, int jumlah) {
        this.namaBarang = namaBarang;
        this.hargaBarang = hargaBarang;
        this.jumlah = jumlah;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public int getHargaBarang() {
        return hargaBarang;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double hitungDiskon() {
        return 0;
    }

    public double totalBayar() {
        return (hargaBarang * jumlah) - hitungDiskon();
    }
}


class Makanan extends Barang {

    public Makanan(String namaBarang, int hargaBarang, int jumlah) {
        super(namaBarang, hargaBarang, jumlah);
    }

    @Override
    public double hitungDiskon() {
        return (getHargaBarang() * getJumlah()) * 0.10;
    }
}

class Minuman extends Barang {

    public Minuman(String namaBarang, int hargaBarang, int jumlah) {
        super(namaBarang, hargaBarang, jumlah);
    }

    @Override
    public double hitungDiskon() {
        return (getHargaBarang() * getJumlah()) * 0.05;
    }
}


public class Aplikasikasir extends JFrame {

    JLabel lblNama = new JLabel("Nama Barang");
    JLabel lblHarga = new JLabel("Harga");
    JLabel lblJumlah = new JLabel("Jumlah");
    JLabel lblJenis = new JLabel("Jenis");

    JTextField txtNama = new JTextField();
    JTextField txtHarga = new JTextField();
    JTextField txtJumlah = new JTextField();

    String[] jenis = {"Makanan", "Minuman"};
    JComboBox cmbJenis = new JComboBox(jenis);

    JButton btnTambah = new JButton("Tambah");
    JButton btnTotal = new JButton("Hitung Total");

    JTable table;
    DefaultTableModel model;

    JLabel lblTotal = new JLabel("Total Bayar : Rp 0");

    double grandTotal = 0;

    public Aplikasikasir() {

        setTitle("Aplikasi Kasir");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        lblNama.setBounds(20, 20, 120, 25);
        txtNama.setBounds(150, 20, 150, 25);

        lblHarga.setBounds(20, 60, 120, 25);
        txtHarga.setBounds(150, 60, 150, 25);

        lblJumlah.setBounds(20, 100, 120, 25);
        txtJumlah.setBounds(150, 100, 150, 25);

        lblJenis.setBounds(20, 140, 120, 25);
        cmbJenis.setBounds(150, 140, 150, 25);

        btnTambah.setBounds(20, 190, 120, 30);
        btnTotal.setBounds(160, 190, 140, 30);

        model = new DefaultTableModel();

        model.addColumn("Nama");
        model.addColumn("Jenis");
        model.addColumn("Harga");
        model.addColumn("Jumlah");
        model.addColumn("Diskon");
        model.addColumn("Total");

        table = new JTable(model);

        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(20, 240, 680, 180);

        lblTotal.setBounds(20, 450, 300, 30);

        add(lblNama);
        add(txtNama);

        add(lblHarga);
        add(txtHarga);

        add(lblJumlah);
        add(txtJumlah);

        add(lblJenis);
        add(cmbJenis);

        add(btnTambah);
        add(btnTotal);

        add(pane);
        add(lblTotal);

        btnTambah.addActionListener(e -> tambahData());

        btnTotal.addActionListener(e -> {

            lblTotal.setText("Total Bayar : Rp " + grandTotal);

            String struk = "===== STRUK PEMBAYARAN =====\n\n";

            for (int i = 0; i < model.getRowCount(); i++) {

                struk += "Nama Barang : " + model.getValueAt(i, 0) + "\n";
                struk += "Jenis : " + model.getValueAt(i, 1) + "\n";
                struk += "Harga : Rp " + model.getValueAt(i, 2) + "\n";
                struk += "Jumlah : " + model.getValueAt(i, 3) + "\n";
                struk += "Diskon : Rp " + model.getValueAt(i, 4) + "\n";
                struk += "Total : Rp " + model.getValueAt(i, 5) + "\n";
                struk += "-------------------------\n";
            }

            struk += "\nGrand Total : Rp " + grandTotal;
            struk += "\nTerima Kasih Telah Berbelanja";

            JOptionPane.showMessageDialog(this, struk);
        });
        
        
setVisible(true);

        setVisible(true);
    }

    private void tambahData() {

        String namaBarang = txtNama.getText();
        int hargaBarang = Integer.parseInt(txtHarga.getText());
        int jumlah = Integer.parseInt(txtJumlah.getText());

        Barang barang;

        if (cmbJenis.getSelectedItem().equals("Makanan")) {

            barang = new Makanan(
                    namaBarang,
                    hargaBarang,
                    jumlah
            );

        } else {

            barang = new Minuman(
                    namaBarang,
                    hargaBarang,
                    jumlah
            );
        }

        double diskon = barang.hitungDiskon();
        double total = barang.totalBayar();
        
        

        grandTotal += total;

        model.addRow(new Object[]{
            barang.getNamaBarang(),
            cmbJenis.getSelectedItem(),
            barang.getHargaBarang(),
            barang.getJumlah(),
            diskon,
            total
        });

        txtNama.setText("");
        txtHarga.setText("");
        txtJumlah.setText("");
    }

    public static void main(String[] args) {
        new Aplikasikasir();
    }
}