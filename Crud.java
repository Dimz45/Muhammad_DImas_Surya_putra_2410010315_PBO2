package Crud;
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class Crud {
    private Connection koneksidb;
    private String username = "root";
    private String password = "";
    // Database dari file SQL (XAMPP / Apache)
    private String Urldatabase = "jdbc:mysql://localhost:3306/2410010315_masyarakat";
    public String[] VAR_DATA = null; // isi kolom setelah id, dipakai saat data duplikasi
    public boolean DUPLIKASIDATA = true;
    
    public Crud(){
        try {
            // Driver otomatis terdaftar (JDBC 4), cukup tambah library MySQL JDBC Driver di project
            this.koneksidb = DriverManager.getConnection(Urldatabase,username,password);
            System.out.print("Database Berhasil Dikoneksi!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    private void isiVarData(ResultSet data, int jumlah) throws Exception {
        this.VAR_DATA = new String[jumlah];
        for (int i = 0; i < jumlah; i++) {
            this.VAR_DATA[i] = data.getString(i + 2);
        }
    }
    
    public void simpanCategories(String id, String name){
            try {
             String simpan = "insert into categories(`id`,`name`) "+
                    "values (?,?)";
             
             String duplikasi = "SELECT*FROM categories WHERE id=?";
             PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
             cekduplikasi.setString(1, id);
             ResultSet data = cekduplikasi.executeQuery();
             
             if (data.next()){
                 isiVarData(data, 1);
                 this.DUPLIKASIDATA = true;
                 JOptionPane.showMessageDialog(null, "Data Duplikasi");
             } else {
                 //area simpan data
             this.DUPLIKASIDATA = false; // <-- Reset status duplikasi
             PreparedStatement perintah = this.koneksidb.prepareStatement(simpan);
             perintah.setString(1, id);
             perintah.setString(2, name);
             perintah.executeUpdate();
             JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan!");  
             }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
    }
    
    public void hapusCategories(String id) {
        try {
            String hapus = "DELETE FROM categories WHERE id = ?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(hapus);
            perintah.setString(1, id);

            int result = perintah.executeUpdate();
            if (result > 0) {
                JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus!");
            } else {
                JOptionPane.showMessageDialog(null, "ID tidak ditemukan!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error SQL: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public void ubahCategories(String id, String name){
            try {
             String ubah = "UPDATE categories SET `name`=? WHERE id=?";
             
             PreparedStatement perintah = this.koneksidb.prepareStatement(ubah);
             perintah.setString(1, name);
             perintah.setString(2, id);
             int result = perintah.executeUpdate();
             if (result > 0) {
                 JOptionPane.showMessageDialog(null, "Data Berhasil Diubah!");
             } else {
                 JOptionPane.showMessageDialog(null, "ID tidak ditemukan!");
             }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
    }
    
    public void simpanKategoriPengajuan(String id, String name, String desc, String date){
            try {
             String simpan = "insert into kategori_pengajuan(`id`,`name`,`desc`,`date`) "+
                    "values (?,?,?,?)";
             
             String duplikasi = "SELECT*FROM kategori_pengajuan WHERE id=?";
             PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
             cekduplikasi.setString(1, id);
             ResultSet data = cekduplikasi.executeQuery();
             
             if (data.next()){
                 isiVarData(data, 3);
                 this.DUPLIKASIDATA = true;
                 JOptionPane.showMessageDialog(null, "Data Duplikasi");
             } else {
                 //area simpan data
             this.DUPLIKASIDATA = false; // <-- Reset status duplikasi
             PreparedStatement perintah = this.koneksidb.prepareStatement(simpan);
             perintah.setString(1, id);
             perintah.setString(2, name);
             perintah.setString(3, desc);
             perintah.setString(4, date);
             perintah.executeUpdate();
             JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan!");  
             }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
    }
    
    public void hapusKategoriPengajuan(String id) {
        try {
            String hapus = "DELETE FROM kategori_pengajuan WHERE id = ?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(hapus);
            perintah.setString(1, id);

            int result = perintah.executeUpdate();
            if (result > 0) {
                JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus!");
            } else {
                JOptionPane.showMessageDialog(null, "ID tidak ditemukan!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error SQL: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public void ubahKategoriPengajuan(String id, String name, String desc, String date){
            try {
             String ubah = "UPDATE kategori_pengajuan SET `name`=?,`desc`=?,`date`=? WHERE id=?";
             
             PreparedStatement perintah = this.koneksidb.prepareStatement(ubah);
             perintah.setString(1, name);
             perintah.setString(2, desc);
             perintah.setString(3, date);
             perintah.setString(4, id);
             int result = perintah.executeUpdate();
             if (result > 0) {
                 JOptionPane.showMessageDialog(null, "Data Berhasil Diubah!");
             } else {
                 JOptionPane.showMessageDialog(null, "ID tidak ditemukan!");
             }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
    }
    
    public void simpanMessages(String id, String categoryId, String userId, String title, String desc, String file){
            try {
             String simpan = "insert into messages(`id`,`category_id`,`user_id`,`title`,`desc`,`file`) "+
                    "values (?,?,?,?,?,?)";
             
             String duplikasi = "SELECT*FROM messages WHERE id=?";
             PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
             cekduplikasi.setString(1, id);
             ResultSet data = cekduplikasi.executeQuery();
             
             if (data.next()){
                 isiVarData(data, 5);
                 this.DUPLIKASIDATA = true;
                 JOptionPane.showMessageDialog(null, "Data Duplikasi");
             } else {
                 //area simpan data
             this.DUPLIKASIDATA = false; // <-- Reset status duplikasi
             PreparedStatement perintah = this.koneksidb.prepareStatement(simpan);
             perintah.setString(1, id);
             perintah.setString(2, categoryId);
             perintah.setString(3, userId);
             perintah.setString(4, title);
             perintah.setString(5, desc);
             perintah.setString(6, file);
             perintah.executeUpdate();
             JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan!");  
             }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
    }
    
    public void hapusMessages(String id) {
        try {
            String hapus = "DELETE FROM messages WHERE id = ?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(hapus);
            perintah.setString(1, id);

            int result = perintah.executeUpdate();
            if (result > 0) {
                JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus!");
            } else {
                JOptionPane.showMessageDialog(null, "ID tidak ditemukan!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error SQL: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public void ubahMessages(String id, String categoryId, String userId, String title, String desc, String file){
            try {
             String ubah = "UPDATE messages SET `category_id`=?,`user_id`=?,`title`=?,`desc`=?,`file`=? WHERE id=?";
             
             PreparedStatement perintah = this.koneksidb.prepareStatement(ubah);
             perintah.setString(1, categoryId);
             perintah.setString(2, userId);
             perintah.setString(3, title);
             perintah.setString(4, desc);
             perintah.setString(5, file);
             perintah.setString(6, id);
             int result = perintah.executeUpdate();
             if (result > 0) {
                 JOptionPane.showMessageDialog(null, "Data Berhasil Diubah!");
             } else {
                 JOptionPane.showMessageDialog(null, "ID tidak ditemukan!");
             }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
    }
    
    public void simpanPengajuanSurat(String id, String categoryId, String userId, String nik, String name, String dob, String fileKtp, String fileKk){
            try {
             String simpan = "insert into pengajuan_surat(`id`,`category_id`,`user_id`,`nik`,`name`,`dob`,`file_ktp`,`file_kk`) "+
                    "values (?,?,?,?,?,?,?,?)";
             
             String duplikasi = "SELECT*FROM pengajuan_surat WHERE id=?";
             PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
             cekduplikasi.setString(1, id);
             ResultSet data = cekduplikasi.executeQuery();
             
             if (data.next()){
                 isiVarData(data, 7);
                 this.DUPLIKASIDATA = true;
                 JOptionPane.showMessageDialog(null, "Data Duplikasi");
             } else {
                 //area simpan data
             this.DUPLIKASIDATA = false; // <-- Reset status duplikasi
             PreparedStatement perintah = this.koneksidb.prepareStatement(simpan);
             perintah.setString(1, id);
             perintah.setString(2, categoryId);
             perintah.setString(3, userId);
             perintah.setString(4, nik);
             perintah.setString(5, name);
             perintah.setString(6, dob);
             perintah.setString(7, fileKtp);
             perintah.setString(8, fileKk);
             perintah.executeUpdate();
             JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan!");  
             }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
    }
    
    public void hapusPengajuanSurat(String id) {
        try {
            String hapus = "DELETE FROM pengajuan_surat WHERE id = ?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(hapus);
            perintah.setString(1, id);

            int result = perintah.executeUpdate();
            if (result > 0) {
                JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus!");
            } else {
                JOptionPane.showMessageDialog(null, "ID tidak ditemukan!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error SQL: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public void ubahPengajuanSurat(String id, String categoryId, String userId, String nik, String name, String dob, String fileKtp, String fileKk){
            try {
             String ubah = "UPDATE pengajuan_surat SET `category_id`=?,`user_id`=?,`nik`=?,`name`=?,`dob`=?,`file_ktp`=?,`file_kk`=? WHERE id=?";
             
             PreparedStatement perintah = this.koneksidb.prepareStatement(ubah);
             perintah.setString(1, categoryId);
             perintah.setString(2, userId);
             perintah.setString(3, nik);
             perintah.setString(4, name);
             perintah.setString(5, dob);
             perintah.setString(6, fileKtp);
             perintah.setString(7, fileKk);
             perintah.setString(8, id);
             int result = perintah.executeUpdate();
             if (result > 0) {
                 JOptionPane.showMessageDialog(null, "Data Berhasil Diubah!");
             } else {
                 JOptionPane.showMessageDialog(null, "ID tidak ditemukan!");
             }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
    }
    
    public void simpanUsers(String id, String name, String email, String password, String role, String phone, String status){
            try {
             String simpan = "insert into users(`id`,`name`,`email`,`password`,`role`,`phone`,`status`) "+
                    "values (?,?,?,?,?,?,?)";
             
             String duplikasi = "SELECT*FROM users WHERE id=?";
             PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
             cekduplikasi.setString(1, id);
             ResultSet data = cekduplikasi.executeQuery();
             
             if (data.next()){
                 isiVarData(data, 6);
                 this.DUPLIKASIDATA = true;
                 JOptionPane.showMessageDialog(null, "Data Duplikasi");
             } else {
                 //area simpan data
             this.DUPLIKASIDATA = false; // <-- Reset status duplikasi
             PreparedStatement perintah = this.koneksidb.prepareStatement(simpan);
             perintah.setString(1, id);
             perintah.setString(2, name);
             perintah.setString(3, email);
             perintah.setString(4, password);
             perintah.setString(5, role);
             perintah.setString(6, phone);
             perintah.setString(7, status);
             perintah.executeUpdate();
             JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan!");  
             }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
    }
    
    public void hapusUsers(String id) {
        try {
            String hapus = "DELETE FROM users WHERE id = ?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(hapus);
            perintah.setString(1, id);

            int result = perintah.executeUpdate();
            if (result > 0) {
                JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus!");
            } else {
                JOptionPane.showMessageDialog(null, "ID tidak ditemukan!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error SQL: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public void ubahUsers(String id, String name, String email, String password, String role, String phone, String status){
            try {
             String ubah = "UPDATE users SET `name`=?,`email`=?,`password`=?,`role`=?,`phone`=?,`status`=? WHERE id=?";
             
             PreparedStatement perintah = this.koneksidb.prepareStatement(ubah);
             perintah.setString(1, name);
             perintah.setString(2, email);
             perintah.setString(3, password);
             perintah.setString(4, role);
             perintah.setString(5, phone);
             perintah.setString(6, status);
             perintah.setString(7, id);
             int result = perintah.executeUpdate();
             if (result > 0) {
                 JOptionPane.showMessageDialog(null, "Data Berhasil Diubah!");
             } else {
                 JOptionPane.showMessageDialog(null, "ID tidak ditemukan!");
             }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
    }
    
}
