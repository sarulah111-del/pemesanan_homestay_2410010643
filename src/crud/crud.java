/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package crud;
//import java.sql.Connection;
//import java.sql.Driver;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//import java.sql.PreparedStatement;
//import java.sql.Statement;
//import java.sql.ResultSet;
import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * @author Sarulah
 */
public class crud {
    
    private String username ="root";
    private String password ="";
    private String urlDatabase ="jdbc:mysql://localhost:3306/pemesanan_homestay_2410010643";
    public Connection koneksidb;
    public String VAR_NAMA,VAR_USERNAME,VAR_PASSWORD,VAR_ROLE,VAR_EMAIL,VAR_NO_HP,VAR_ID_USER,VAR_NAMA_ADMIN,VAR_NAMA_KATEGORI,VAR_DESKRIPSI,VAR_ID_KATEGORI,VAR_ID_PENGURUS,VAR_NAMA_HOMESTAY,VAR_ALAMAT,VAR_HARGA_PER_MALAM,VAR_FOTO,VAR_STATUS,VAR_ID_HOMESTAY,VAR_NAMA_KAMAR,VAR_JUMLAH_KAMAR,VAR_KAPASITAS,VAR_HARGA,VAR_NAMA_FASILITAS,VAR_PERTANYAAN,VAR_JAWABAN,VAR_ID_KAMAR,VAR_TANGGAL_CHECKIN,VAR_TANGGAL_CHECKOUT,VAR_JUMLAH_TAMU,VAR_TOTAL_HARGA,VAR_ID_PEMESANAN,VAR_TANGGAL_PEMBAYARAN,VAR_METODE_PEMBAYARAN,VAR_JUMLAH_BAYAR,VAR_BUKTI_PEMBAYARAN=null;
    public boolean DUPLIKASIDATA=false;
    
    public crud(){
        try {
             //Driver driverku = new com.mysql.cj.jdbc.Driver();
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, this.username, this.password);
            System.out.print("database terkoneksi");
        } catch (SQLException e) {
            String msg = (e.getMessage() != null) ? e.getMessage() : e.toString();
    JOptionPane.showMessageDialog(null, msg);
        }
    }
    
    public crud(String username, String password){
          try {
            //Driver driverku = new com.mysql.cj.jdbc.Driver();
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, username, password);
            System.out.print("database terkoneksi");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void simpanUsers(int kode,String nama,String username,String password,String role,String email,String noHp){
        
        try {
            String sqlSimpan ="insert into users (id_user,nama,username,password,role,email,no_hp)"
                    + "value(?,?,?,?,?,?,?)";
            
            String duplikasi="SELECT*FROM users WHERE id_user=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, kode);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_NAMA=data.getString("nama");
                this.VAR_USERNAME=data.getString("username");
                this.VAR_PASSWORD=data.getString("password");
                this.VAR_ROLE=data.getString("role");
                this.VAR_EMAIL=data.getString("email");
                this.VAR_NO_HP=data.getString("no_hp");
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, kode);
                perintah.setString(2, nama);
                perintah.setString(3, username);
                perintah.setString(4, password);
                perintah.setString(5, role);
                if (email == null || email.isEmpty()) {
                    perintah.setNull(6, Types.VARCHAR);
                } else {
                    perintah.setString(6, email);
                }
                if (noHp == null || noHp.isEmpty()) {
                    perintah.setNull(7, Types.VARCHAR);
                } else {
                    perintah.setString(7, noHp);
                }
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    
    public void hapusUsers(int kode){
        
        try {
            String sqlHapus ="delete from users where id_user = ?";
               
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, kode);
        
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
       
        
    }
    
    
    public void ubahUsers(int kode,String nama,String username,String password,String role,String email,String noHp){
        try {
            String sqlUbah ="UPDATE users SET nama=?, username=?, password=?, role=?, email=?, no_hp=? WHERE id_user=?";
                   
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(7, kode);
            perintah.setString(1, nama);
            perintah.setString(2, username);
            perintah.setString(3, password);
            perintah.setString(4, role);
            if (email == null || email.isEmpty()) {
                perintah.setNull(5, Types.VARCHAR);
            } else {
                perintah.setString(5, email);
            }
            if (noHp == null || noHp.isEmpty()) {
                perintah.setNull(6, Types.VARCHAR);
            } else {
                perintah.setString(6, noHp);
            }
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

    public void simpanAdmin(int kode,int idUser,String namaAdmin){
        
        try {
            String sqlSimpan ="insert into admin (id_admin,id_user,nama_admin)"
                    + "value(?,?,?)";
            
            String duplikasi="SELECT*FROM admin WHERE id_admin=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, kode);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_ID_USER=data.getString("id_user");
                this.VAR_NAMA_ADMIN=data.getString("nama_admin");
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, kode);
                perintah.setInt(2, idUser);
                perintah.setString(3, namaAdmin);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    
    public void hapusAdmin(int kode){
        
        try {
            String sqlHapus ="delete from admin where id_admin = ?";
               
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, kode);
        
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
       
        
    }
    
    
    public void ubahAdmin(int kode,int idUser,String namaAdmin){
        try {
            String sqlUbah ="UPDATE admin SET id_user=?, nama_admin=? WHERE id_admin=?";
                   
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(3, kode);
            perintah.setInt(1, idUser);
            perintah.setString(2, namaAdmin);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

    public void simpanKategori(int kode,String namaKategori,String deskripsi){
        
        try {
            String sqlSimpan ="insert into kategori_homestay (id_kategori,nama_kategori,deskripsi)"
                    + "value(?,?,?)";
            
            String duplikasi="SELECT*FROM kategori_homestay WHERE id_kategori=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, kode);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_NAMA_KATEGORI=data.getString("nama_kategori");
                this.VAR_DESKRIPSI=data.getString("deskripsi");
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, kode);
                perintah.setString(2, namaKategori);
                if (deskripsi == null || deskripsi.isEmpty()) {
                    perintah.setNull(3, Types.VARCHAR);
                } else {
                    perintah.setString(3, deskripsi);
                }
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    
    public void hapusKategori(int kode){
        
        try {
            String sqlHapus ="delete from kategori_homestay where id_kategori = ?";
               
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, kode);
        
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
       
        
    }
    
    
    public void ubahKategori(int kode,String namaKategori,String deskripsi){
        try {
            String sqlUbah ="UPDATE kategori_homestay SET nama_kategori=?, deskripsi=? WHERE id_kategori=?";
                   
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(3, kode);
            perintah.setString(1, namaKategori);
            if (deskripsi == null || deskripsi.isEmpty()) {
                perintah.setNull(2, Types.VARCHAR);
            } else {
                perintah.setString(2, deskripsi);
            }
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

    public void simpanHomestay(int kode,int idKategori,int idPengurus,String namaHomestay,String alamat,String deskripsi,double hargaPerMalam,String foto,String status){
        
        try {
            String sqlSimpan ="insert into homestay (id_homestay,id_kategori,id_pengurus,nama_homestay,alamat,deskripsi,harga_per_malam,foto,status)"
                    + "value(?,?,?,?,?,?,?,?,?)";
            
            String duplikasi="SELECT*FROM homestay WHERE id_homestay=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, kode);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_ID_KATEGORI=data.getString("id_kategori");
                this.VAR_ID_PENGURUS=data.getString("id_pengurus");
                this.VAR_NAMA_HOMESTAY=data.getString("nama_homestay");
                this.VAR_ALAMAT=data.getString("alamat");
                this.VAR_DESKRIPSI=data.getString("deskripsi");
                this.VAR_HARGA_PER_MALAM=data.getString("harga_per_malam");
                this.VAR_FOTO=data.getString("foto");
                this.VAR_STATUS=data.getString("status");
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, kode);
                perintah.setInt(2, idKategori);
                perintah.setInt(3, idPengurus);
                perintah.setString(4, namaHomestay);
                perintah.setString(5, alamat);
                if (deskripsi == null || deskripsi.isEmpty()) {
                    perintah.setNull(6, Types.VARCHAR);
                } else {
                    perintah.setString(6, deskripsi);
                }
                perintah.setDouble(7, hargaPerMalam);
                if (foto == null || foto.isEmpty()) {
                    perintah.setNull(8, Types.VARCHAR);
                } else {
                    perintah.setString(8, foto);
                }
                perintah.setString(9, status);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    
    public void hapusHomestay(int kode){
        
        try {
            String sqlHapus ="delete from homestay where id_homestay = ?";
               
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, kode);
        
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
       
        
    }
    
    
    public void ubahHomestay(int kode,int idKategori,int idPengurus,String namaHomestay,String alamat,String deskripsi,double hargaPerMalam,String foto,String status){
        try {
            String sqlUbah ="UPDATE homestay SET id_kategori=?, id_pengurus=?, nama_homestay=?, alamat=?, deskripsi=?, harga_per_malam=?, foto=?, status=? WHERE id_homestay=?";
                   
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(9, kode);
            perintah.setInt(1, idKategori);
            perintah.setInt(2, idPengurus);
            perintah.setString(3, namaHomestay);
            perintah.setString(4, alamat);
            if (deskripsi == null || deskripsi.isEmpty()) {
                perintah.setNull(5, Types.VARCHAR);
            } else {
                perintah.setString(5, deskripsi);
            }
            perintah.setDouble(6, hargaPerMalam);
            if (foto == null || foto.isEmpty()) {
                perintah.setNull(7, Types.VARCHAR);
            } else {
                perintah.setString(7, foto);
            }
            perintah.setString(8, status);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

    public void simpanKamar(int kode,int idHomestay,String namaKamar,int jumlahKamar,int kapasitas,double harga,String status){
        
        try {
            String sqlSimpan ="insert into kamar (id_kamar,id_homestay,nama_kamar,jumlah_kamar,kapasitas,harga,status)"
                    + "value(?,?,?,?,?,?,?)";
            
            String duplikasi="SELECT*FROM kamar WHERE id_kamar=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, kode);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_ID_HOMESTAY=data.getString("id_homestay");
                this.VAR_NAMA_KAMAR=data.getString("nama_kamar");
                this.VAR_JUMLAH_KAMAR=data.getString("jumlah_kamar");
                this.VAR_KAPASITAS=data.getString("kapasitas");
                this.VAR_HARGA=data.getString("harga");
                this.VAR_STATUS=data.getString("status");
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, kode);
                perintah.setInt(2, idHomestay);
                perintah.setString(3, namaKamar);
                perintah.setInt(4, jumlahKamar);
                perintah.setInt(5, kapasitas);
                perintah.setDouble(6, harga);
                perintah.setString(7, status);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    
    public void hapusKamar(int kode){
        
        try {
            String sqlHapus ="delete from kamar where id_kamar = ?";
               
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, kode);
        
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
       
        
    }
    
    
    public void ubahKamar(int kode,int idHomestay,String namaKamar,int jumlahKamar,int kapasitas,double harga,String status){
        try {
            String sqlUbah ="UPDATE kamar SET id_homestay=?, nama_kamar=?, jumlah_kamar=?, kapasitas=?, harga=?, status=? WHERE id_kamar=?";
                   
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(7, kode);
            perintah.setInt(1, idHomestay);
            perintah.setString(2, namaKamar);
            perintah.setInt(3, jumlahKamar);
            perintah.setInt(4, kapasitas);
            perintah.setDouble(5, harga);
            perintah.setString(6, status);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

    public void simpanFasilitas(int kode,int idHomestay,String namaFasilitas,String deskripsi){
        
        try {
            String sqlSimpan ="insert into fasilitas (id_fasilitas,id_homestay,nama_fasilitas,deskripsi)"
                    + "value(?,?,?,?)";
            
            String duplikasi="SELECT*FROM fasilitas WHERE id_fasilitas=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, kode);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_ID_HOMESTAY=data.getString("id_homestay");
                this.VAR_NAMA_FASILITAS=data.getString("nama_fasilitas");
                this.VAR_DESKRIPSI=data.getString("deskripsi");
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, kode);
                perintah.setInt(2, idHomestay);
                perintah.setString(3, namaFasilitas);
                if (deskripsi == null || deskripsi.isEmpty()) {
                    perintah.setNull(4, Types.VARCHAR);
                } else {
                    perintah.setString(4, deskripsi);
                }
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    
    public void hapusFasilitas(int kode){
        
        try {
            String sqlHapus ="delete from fasilitas where id_fasilitas = ?";
               
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, kode);
        
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
       
        
    }
    
    
    public void ubahFasilitas(int kode,int idHomestay,String namaFasilitas,String deskripsi){
        try {
            String sqlUbah ="UPDATE fasilitas SET id_homestay=?, nama_fasilitas=?, deskripsi=? WHERE id_fasilitas=?";
                   
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(4, kode);
            perintah.setInt(1, idHomestay);
            perintah.setString(2, namaFasilitas);
            if (deskripsi == null || deskripsi.isEmpty()) {
                perintah.setNull(3, Types.VARCHAR);
            } else {
                perintah.setString(3, deskripsi);
            }
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

    public void simpanFaq(int kode,int idHomestay,String pertanyaan,String jawaban){
        
        try {
            String sqlSimpan ="insert into faq (id_faq,id_homestay,pertanyaan,jawaban)"
                    + "value(?,?,?,?)";
            
            String duplikasi="SELECT*FROM faq WHERE id_faq=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, kode);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_ID_HOMESTAY=data.getString("id_homestay");
                this.VAR_PERTANYAAN=data.getString("pertanyaan");
                this.VAR_JAWABAN=data.getString("jawaban");
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, kode);
                perintah.setInt(2, idHomestay);
                perintah.setString(3, pertanyaan);
                perintah.setString(4, jawaban);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    
    public void hapusFaq(int kode){
        
        try {
            String sqlHapus ="delete from faq where id_faq = ?";
               
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, kode);
        
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
       
        
    }
    
    
    public void ubahFaq(int kode,int idHomestay,String pertanyaan,String jawaban){
        try {
            String sqlUbah ="UPDATE faq SET id_homestay=?, pertanyaan=?, jawaban=? WHERE id_faq=?";
                   
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(4, kode);
            perintah.setInt(1, idHomestay);
            perintah.setString(2, pertanyaan);
            perintah.setString(3, jawaban);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

    public void simpanPemesanan(int kode,int idUser,int idKamar,String tanggalCheckin,String tanggalCheckout,int jumlahTamu,double totalHarga,String status){
        
        try {
            String sqlSimpan ="insert into pemesanan (id_pemesanan,id_user,id_kamar,tanggal_checkin,tanggal_checkout,jumlah_tamu,total_harga,status)"
                    + "value(?,?,?,?,?,?,?,?)";
            
            String duplikasi="SELECT*FROM pemesanan WHERE id_pemesanan=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, kode);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_ID_USER=data.getString("id_user");
                this.VAR_ID_KAMAR=data.getString("id_kamar");
                this.VAR_TANGGAL_CHECKIN=data.getString("tanggal_checkin");
                this.VAR_TANGGAL_CHECKOUT=data.getString("tanggal_checkout");
                this.VAR_JUMLAH_TAMU=data.getString("jumlah_tamu");
                this.VAR_TOTAL_HARGA=data.getString("total_harga");
                this.VAR_STATUS=data.getString("status");
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, kode);
                perintah.setInt(2, idUser);
                perintah.setInt(3, idKamar);
                perintah.setString(4, tanggalCheckin);
                perintah.setString(5, tanggalCheckout);
                perintah.setInt(6, jumlahTamu);
                perintah.setDouble(7, totalHarga);
                perintah.setString(8, status);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    
    public void hapusPemesanan(int kode){
        
        try {
            String sqlHapus ="delete from pemesanan where id_pemesanan = ?";
               
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, kode);
        
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
       
        
    }
    
    
    public void ubahPemesanan(int kode,int idUser,int idKamar,String tanggalCheckin,String tanggalCheckout,int jumlahTamu,double totalHarga,String status){
        try {
            String sqlUbah ="UPDATE pemesanan SET id_user=?, id_kamar=?, tanggal_checkin=?, tanggal_checkout=?, jumlah_tamu=?, total_harga=?, status=? WHERE id_pemesanan=?";
                   
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(8, kode);
            perintah.setInt(1, idUser);
            perintah.setInt(2, idKamar);
            perintah.setString(3, tanggalCheckin);
            perintah.setString(4, tanggalCheckout);
            perintah.setInt(5, jumlahTamu);
            perintah.setDouble(6, totalHarga);
            perintah.setString(7, status);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

    public void simpanPembayaran(int kode,int idPemesanan,String tanggalPembayaran,String metodePembayaran,double jumlahBayar,String status,String buktiPembayaran){
        
        try {
            String sqlSimpan ="insert into pembayaran (id_pembayaran,id_pemesanan,tanggal_pembayaran,metode_pembayaran,jumlah_bayar,status,bukti_pembayaran)"
                    + "value(?,?,?,?,?,?,?)";
            
            String duplikasi="SELECT*FROM pembayaran WHERE id_pembayaran=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, kode);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_ID_PEMESANAN=data.getString("id_pemesanan");
                this.VAR_TANGGAL_PEMBAYARAN=data.getString("tanggal_pembayaran");
                this.VAR_METODE_PEMBAYARAN=data.getString("metode_pembayaran");
                this.VAR_JUMLAH_BAYAR=data.getString("jumlah_bayar");
                this.VAR_STATUS=data.getString("status");
                this.VAR_BUKTI_PEMBAYARAN=data.getString("bukti_pembayaran");
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, kode);
                perintah.setInt(2, idPemesanan);
                if (tanggalPembayaran == null || tanggalPembayaran.isEmpty()) {
                    perintah.setNull(3, Types.VARCHAR);
                } else {
                    perintah.setString(3, tanggalPembayaran);
                }
                if (metodePembayaran == null || metodePembayaran.isEmpty()) {
                    perintah.setNull(4, Types.VARCHAR);
                } else {
                    perintah.setString(4, metodePembayaran);
                }
                perintah.setDouble(5, jumlahBayar);
                perintah.setString(6, status);
                if (buktiPembayaran == null || buktiPembayaran.isEmpty()) {
                    perintah.setNull(7, Types.VARCHAR);
                } else {
                    perintah.setString(7, buktiPembayaran);
                }
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    
    public void hapusPembayaran(int kode){
        
        try {
            String sqlHapus ="delete from pembayaran where id_pembayaran = ?";
               
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, kode);
        
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
       
        
    }
    
    
    public void ubahPembayaran(int kode,int idPemesanan,String tanggalPembayaran,String metodePembayaran,double jumlahBayar,String status,String buktiPembayaran){
        try {
            String sqlUbah ="UPDATE pembayaran SET id_pemesanan=?, tanggal_pembayaran=?, metode_pembayaran=?, jumlah_bayar=?, status=?, bukti_pembayaran=? WHERE id_pembayaran=?";
                   
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setInt(7, kode);
            perintah.setInt(1, idPemesanan);
            if (tanggalPembayaran == null || tanggalPembayaran.isEmpty()) {
                perintah.setNull(2, Types.VARCHAR);
            } else {
                perintah.setString(2, tanggalPembayaran);
            }
            if (metodePembayaran == null || metodePembayaran.isEmpty()) {
                perintah.setNull(3, Types.VARCHAR);
            } else {
                perintah.setString(3, metodePembayaran);
            }
            perintah.setDouble(4, jumlahBayar);
            perintah.setString(5, status);
            if (buktiPembayaran == null || buktiPembayaran.isEmpty()) {
                perintah.setNull(6, Types.VARCHAR);
            } else {
                perintah.setString(6, buktiPembayaran);
            }
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
          
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

}
