-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Dec 04, 2026 at 11:25 PM
-- Server version: 5.7.39
-- PHP Version: 8.1.10

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `pemesanan_homestay_2410010643`
--

-- --------------------------------------------------------

--
-- Table structure for table `admin`
--

CREATE TABLE `admin` (
  `id_admin` int(11) NOT NULL,
  `id_user` int(11) NOT NULL,
  `nama_admin` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `admin`
--

INSERT INTO `admin` (`id_admin`, `id_user`, `nama_admin`) VALUES
(1, 1, 'Sarulah'),
(2, 2, 'Taka'),
(3, 3, 'raka');

-- --------------------------------------------------------

--
-- Table structure for table `faq`
--

CREATE TABLE `faq` (
  `id_faq` int(11) NOT NULL,
  `id_homestay` int(11) NOT NULL,
  `pertanyaan` text NOT NULL,
  `jawaban` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `faq`
--

INSERT INTO `faq` (`id_faq`, `id_homestay`, `pertanyaan`, `jawaban`) VALUES
(1, 1, 'Jam check-in dan check-out?', 'Check-in mulai pukul 14.00 dan check-out paling lambat pukul 12.00.'),
(2, 1, 'Apakah tersedia parkir?', 'Ya, tersedia parkir gratis untuk tamu.'),
(3, 2, 'Apakah sarapan sudah termasuk?', 'Ya, sarapan sudah termasuk dalam harga kamar.'),
(4, 3, 'Apakah bisa antar jemput?', 'Bisa, silakan hubungi pengurus minimal sehari sebelumnya.');

-- --------------------------------------------------------

--
-- Table structure for table `fasilitas`
--

CREATE TABLE `fasilitas` (
  `id_fasilitas` int(11) NOT NULL,
  `id_homestay` int(11) NOT NULL,
  `nama_fasilitas` varchar(100) NOT NULL,
  `deskripsi` text
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `fasilitas`
--

INSERT INTO `fasilitas` (`id_fasilitas`, `id_homestay`, `nama_fasilitas`, `deskripsi`) VALUES
(1, 1, 'Wi-Fi', 'Internet gratis di seluruh area homestay.'),
(2, 1, 'AC', 'Pendingin ruangan di setiap kamar.'),
(3, 1, 'Parkir', 'Area parkir motor dan mobil.'),
(4, 2, 'Wi-Fi', 'Internet gratis di seluruh area homestay.'),
(5, 2, 'Sarapan', 'Sarapan khas Banjar untuk setiap tamu.'),
(6, 2, 'Dapur Bersama', 'Dapur yang bisa dipakai tamu.'),
(7, 3, 'Kolam Renang', 'Kolam renang pribadi untuk tamu.'),
(8, 3, 'Antar Jemput', 'Antar jemput bandara atas permintaan.'),
(9, 3, 'Water Heater', 'Air hangat di setiap kamar mandi.');

-- --------------------------------------------------------

--
-- Table structure for table `homestay`
--

CREATE TABLE `homestay` (
  `id_homestay` int(11) NOT NULL,
  `id_kategori` int(11) NOT NULL,
  `id_pengurus` int(11) NOT NULL,
  `nama_homestay` varchar(150) NOT NULL,
  `alamat` text NOT NULL,
  `deskripsi` text,
  `harga_per_malam` decimal(12,2) NOT NULL,
  `foto` varchar(255) DEFAULT NULL,
  `status` enum('tersedia','tidak tersedia') DEFAULT 'tersedia',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `homestay`
--

INSERT INTO `homestay` (`id_homestay`, `id_kategori`, `id_pengurus`, `nama_homestay`, `alamat`, `deskripsi`, `harga_per_malam`, `foto`, `status`, `created_at`) VALUES
(1, 1, 2, 'Homestay Sungai Martapura', 'Jl. Sungai Baru No. 12, Banjarmasin', 'Dekat tepi Sungai Martapura, mudah ke pusat kota.', '150000.00', 'homestay1.jpg', 'tersedia', '2026-11-10 23:58:39'),
(2, 2, 3, 'Homestay Pasar Terapung', 'Jl. Kuin Utara No. 5, Banjarmasin', 'Dekat Pasar Terapung Kuin, cocok untuk liburan keluarga.', '350000.00', 'homestay2.jpg', 'tersedia', '2026-11-10 23:58:39'),
(3, 3, 2, 'Homestay Banua Lawas', 'Jl. Pangeran Antasari No. 20, Banjarmasin', 'Bernuansa rumah Banjar dengan fasilitas premium.', '500000.00', 'homestay3.jpg', 'tersedia', '2026-11-10 23:58:39');

-- --------------------------------------------------------

--
-- Table structure for table `kamar`
--

CREATE TABLE `kamar` (
  `id_kamar` int(11) NOT NULL,
  `id_homestay` int(11) NOT NULL,
  `nama_kamar` varchar(100) NOT NULL,
  `jumlah_kamar` int(11) NOT NULL,
  `kapasitas` int(11) NOT NULL,
  `harga` decimal(12,2) NOT NULL,
  `status` enum('tersedia','penuh','perbaikan') DEFAULT 'tersedia'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `kamar`
--

INSERT INTO `kamar` (`id_kamar`, `id_homestay`, `nama_kamar`, `jumlah_kamar`, `kapasitas`, `harga`, `status`) VALUES
(1, 1, 'Kamar Standar', 5, 2, '150000.00', 'tersedia'),
(2, 1, 'Kamar Double', 3, 3, '220000.00', 'tersedia'),
(3, 2, 'Kamar Keluarga', 4, 5, '350000.00', 'tersedia'),
(4, 2, 'Kamar Deluxe', 2, 3, '300000.00', 'penuh'),
(5, 3, 'Suite Banjar', 2, 4, '500000.00', 'tersedia'),
(6, 3, 'Kamar Superior', 3, 2, '400000.00', 'perbaikan');

-- --------------------------------------------------------

--
-- Table structure for table `kategori_homestay`
--

CREATE TABLE `kategori_homestay` (
  `id_kategori` int(11) NOT NULL,
  `nama_kategori` varchar(100) NOT NULL,
  `deskripsi` text
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `kategori_homestay`
--

INSERT INTO `kategori_homestay` (`id_kategori`, `nama_kategori`, `deskripsi`) VALUES
(1, 'Standar', 'Homestay sederhana dengan fasilitas dasar dan harga terjangkau.'),
(2, 'Keluarga', 'Homestay luas dengan beberapa kamar, cocok untuk rombongan keluarga.'),
(3, 'Premium', 'Homestay dengan fasilitas lengkap dan suasana lebih nyaman.');

-- --------------------------------------------------------

--
-- Table structure for table `pembayaran`
--

CREATE TABLE `pembayaran` (
  `id_pembayaran` int(11) NOT NULL,
  `id_pemesanan` int(11) NOT NULL,
  `tanggal_pembayaran` datetime DEFAULT NULL,
  `metode_pembayaran` varchar(50) DEFAULT NULL,
  `jumlah_bayar` decimal(12,2) NOT NULL,
  `status` enum('belum_bayar','menunggu','lunas','gagal') DEFAULT 'belum_bayar',
  `bukti_pembayaran` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `pembayaran`
--

INSERT INTO `pembayaran` (`id_pembayaran`, `id_pemesanan`, `tanggal_pembayaran`, `metode_pembayaran`, `jumlah_bayar`, `status`, `bukti_pembayaran`) VALUES
(1, 1, '2026-11-10 10:30:00', 'Transfer Bank', '300000.00', 'lunas', 'bukti1.jpg'),
(2, 2, '2026-11-11 08:15:00', 'QRIS', '1050000.00', 'menunggu', 'bukti2.jpg'),
(3, 3, '2026-09-28 14:00:00', 'QRIS', '1000000.00', 'lunas', 'bukti3.jpg'),
(4, 4, NULL, NULL, '220000.00', 'belum_bayar', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `pemesanan`
--

CREATE TABLE `pemesanan` (
  `id_pemesanan` int(11) NOT NULL,
  `id_user` int(11) NOT NULL,
  `id_kamar` int(11) NOT NULL,
  `tanggal_checkin` date NOT NULL,
  `tanggal_checkout` date NOT NULL,
  `jumlah_tamu` int(11) NOT NULL,
  `total_harga` decimal(12,2) NOT NULL,
  `status` enum('menunggu','dikonfirmasi','selesai','dibatalkan') DEFAULT 'menunggu',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `pemesanan`
--

INSERT INTO `pemesanan` (`id_pemesanan`, `id_user`, `id_kamar`, `tanggal_checkin`, `tanggal_checkout`, `jumlah_tamu`, `total_harga`, `status`, `created_at`) VALUES
(1, 4, 1, '2026-11-15', '2026-11-17', 2, '300000.00', 'dikonfirmasi', '2026-11-10 23:58:39'),
(2, 5, 3, '2026-11-20', '2026-11-23', 4, '1050000.00', 'menunggu', '2026-11-10 23:58:39'),
(3, 6, 5, '2026-10-01', '2026-10-03', 3, '1000000.00', 'selesai', '2026-11-10 23:58:39'),
(4, 4, 2, '2026-11-25', '2026-11-26', 2, '220000.00', 'dibatalkan', '2026-11-10 23:58:39');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id_user` int(11) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `role` enum('admin','pengurus','tamu') NOT NULL,
  `email` varchar(100) DEFAULT NULL,
  `no_hp` varchar(20) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id_user`, `nama`, `username`, `password`, `role`, `email`, `no_hp`, `created_at`) VALUES
(1, 'Sarulah', 'sarulah', 'admin123', 'admin', 'sarulah@example.com', '081234567801', '2026-11-10 23:58:39'),
(2, 'Budi Santoso', 'budi', 'pengurus123', 'pengurus', 'budi@example.com', '081234567802', '2026-11-10 23:58:39'),
(3, 'Siti Aminah', 'siti', 'pengurus123', 'pengurus', 'siti@example.com', '081234567803', '2026-11-10 23:58:39'),
(4, 'Ahmad Fauzi', 'ahmad', 'tamu123', 'tamu', 'ahmad@example.com', '081234567804', '2026-11-10 23:58:39'),
(5, 'Rina Marlina', 'rina', 'tamu123', 'tamu', 'rina@example.com', '081234567805', '2026-11-10 23:58:39'),
(6, 'Dewi Lestari', 'dewi', 'tamu123', 'tamu', 'dewi@example.com', '081234567806', '2026-11-10 23:58:39');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `admin`
--
ALTER TABLE `admin`
  ADD PRIMARY KEY (`id_admin`),
  ADD KEY `id_user` (`id_user`);

--
-- Indexes for table `faq`
--
ALTER TABLE `faq`
  ADD PRIMARY KEY (`id_faq`),
  ADD KEY `id_homestay` (`id_homestay`);

--
-- Indexes for table `fasilitas`
--
ALTER TABLE `fasilitas`
  ADD PRIMARY KEY (`id_fasilitas`),
  ADD KEY `id_homestay` (`id_homestay`);

--
-- Indexes for table `homestay`
--
ALTER TABLE `homestay`
  ADD PRIMARY KEY (`id_homestay`),
  ADD KEY `id_kategori` (`id_kategori`),
  ADD KEY `id_pengurus` (`id_pengurus`);

--
-- Indexes for table `kamar`
--
ALTER TABLE `kamar`
  ADD PRIMARY KEY (`id_kamar`),
  ADD KEY `id_homestay` (`id_homestay`);

--
-- Indexes for table `kategori_homestay`
--
ALTER TABLE `kategori_homestay`
  ADD PRIMARY KEY (`id_kategori`);

--
-- Indexes for table `pembayaran`
--
ALTER TABLE `pembayaran`
  ADD PRIMARY KEY (`id_pembayaran`),
  ADD KEY `id_pemesanan` (`id_pemesanan`);

--
-- Indexes for table `pemesanan`
--
ALTER TABLE `pemesanan`
  ADD PRIMARY KEY (`id_pemesanan`),
  ADD KEY `id_user` (`id_user`),
  ADD KEY `id_kamar` (`id_kamar`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id_user`),
  ADD UNIQUE KEY `username` (`username`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `admin`
--
ALTER TABLE `admin`
  MODIFY `id_admin` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `faq`
--
ALTER TABLE `faq`
  MODIFY `id_faq` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `fasilitas`
--
ALTER TABLE `fasilitas`
  MODIFY `id_fasilitas` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `homestay`
--
ALTER TABLE `homestay`
  MODIFY `id_homestay` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `kamar`
--
ALTER TABLE `kamar`
  MODIFY `id_kamar` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `kategori_homestay`
--
ALTER TABLE `kategori_homestay`
  MODIFY `id_kategori` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `pembayaran`
--
ALTER TABLE `pembayaran`
  MODIFY `id_pembayaran` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `pemesanan`
--
ALTER TABLE `pemesanan`
  MODIFY `id_pemesanan` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id_user` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `admin`
--
ALTER TABLE `admin`
  ADD CONSTRAINT `admin_ibfk_1` FOREIGN KEY (`id_user`) REFERENCES `users` (`id_user`);

--
-- Constraints for table `faq`
--
ALTER TABLE `faq`
  ADD CONSTRAINT `faq_ibfk_1` FOREIGN KEY (`id_homestay`) REFERENCES `homestay` (`id_homestay`) ON DELETE CASCADE;

--
-- Constraints for table `fasilitas`
--
ALTER TABLE `fasilitas`
  ADD CONSTRAINT `fasilitas_ibfk_1` FOREIGN KEY (`id_homestay`) REFERENCES `homestay` (`id_homestay`) ON DELETE CASCADE;

--
-- Constraints for table `homestay`
--
ALTER TABLE `homestay`
  ADD CONSTRAINT `homestay_ibfk_1` FOREIGN KEY (`id_kategori`) REFERENCES `kategori_homestay` (`id_kategori`),
  ADD CONSTRAINT `homestay_ibfk_2` FOREIGN KEY (`id_pengurus`) REFERENCES `users` (`id_user`);

--
-- Constraints for table `kamar`
--
ALTER TABLE `kamar`
  ADD CONSTRAINT `kamar_ibfk_1` FOREIGN KEY (`id_homestay`) REFERENCES `homestay` (`id_homestay`) ON DELETE CASCADE;

--
-- Constraints for table `pembayaran`
--
ALTER TABLE `pembayaran`
  ADD CONSTRAINT `pembayaran_ibfk_1` FOREIGN KEY (`id_pemesanan`) REFERENCES `pemesanan` (`id_pemesanan`) ON DELETE CASCADE;

--
-- Constraints for table `pemesanan`
--
ALTER TABLE `pemesanan`
  ADD CONSTRAINT `pemesanan_ibfk_1` FOREIGN KEY (`id_user`) REFERENCES `users` (`id_user`),
  ADD CONSTRAINT `pemesanan_ibfk_2` FOREIGN KEY (`id_kamar`) REFERENCES `kamar` (`id_kamar`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
