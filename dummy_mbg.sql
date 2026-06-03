-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jun 03, 2026 at 03:29 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.1.25

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `dummy_mbg`
--

-- --------------------------------------------------------

--
-- Table structure for table `distribusi`
--

CREATE TABLE `distribusi` (
  `id_distribusi` int(11) NOT NULL,
  `id_jadwal` int(11) DEFAULT NULL,
  `id_menu` int(11) DEFAULT NULL,
  `jumlah_penerima` int(11) DEFAULT NULL,
  `status` enum('PENDING','SELESAI') NOT NULL,
  `keterangan` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `distribusi`
--

INSERT INTO `distribusi` (`id_distribusi`, `id_jadwal`, `id_menu`, `jumlah_penerima`, `status`, `keterangan`) VALUES
(1, 1, 1, 250, 'SELESAI', 'Distribusi berjalan lancar'),
(2, 2, 2, 220, 'SELESAI', 'Semua siswa menerima makanan'),
(3, 3, 3, 300, 'SELESAI', 'Tepat waktu'),
(4, 4, 4, 280, 'PENDING', 'Menunggu konfirmasi penerimaan'),
(5, 5, 5, 260, 'PENDING', 'Distribusi dijadwalkan'),
(6, 6, 6, 240, 'PENDING', 'Menunggu proses distribusi'),
(7, 7, 7, 270, 'PENDING', 'Belum didistribusikan'),
(8, 8, 8, 290, 'PENDING', 'Menunggu petugas'),
(9, 9, 9, 290, 'PENDING', 'Menunggu distribusi'),
(10, 10, 10, 310, 'PENDING', 'Belum selesai diproses');

-- --------------------------------------------------------

--
-- Table structure for table `jadwal_distribusi`
--

CREATE TABLE `jadwal_distribusi` (
  `id_jadwal` int(11) NOT NULL,
  `id_sekolah` int(11) DEFAULT NULL,
  `id_petugas` int(11) DEFAULT NULL,
  `tanggal` date DEFAULT NULL,
  `jam` time DEFAULT NULL,
  `status` enum('PENDING','SELESAI') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `jadwal_distribusi`
--

INSERT INTO `jadwal_distribusi` (`id_jadwal`, `id_sekolah`, `id_petugas`, `tanggal`, `jam`, `status`) VALUES
(1, 1, 1, '2026-06-01', '08:00:00', 'SELESAI'),
(2, 2, 2, '2026-06-02', '08:15:00', 'SELESAI'),
(3, 3, 1, '2026-06-03', '08:30:00', 'SELESAI'),
(4, 4, 2, '2026-06-04', '08:00:00', 'PENDING'),
(5, 5, 1, '2026-06-05', '08:15:00', 'PENDING'),
(6, 6, 2, '2026-06-06', '08:30:00', 'PENDING'),
(7, 7, 1, '2026-06-07', '08:00:00', 'PENDING'),
(8, 8, 2, '2026-06-08', '08:15:00', 'PENDING'),
(9, 9, 1, '2026-06-09', '08:30:00', 'PENDING'),
(10, 10, 2, '2026-06-10', '08:00:00', 'PENDING');

-- --------------------------------------------------------

--
-- Table structure for table `menu_makanan`
--

CREATE TABLE `menu_makanan` (
  `id_menu` int(11) NOT NULL,
  `nama_menu` varchar(100) DEFAULT NULL,
  `kalori` int(11) DEFAULT NULL,
  `protein` int(11) DEFAULT NULL,
  `karbohidrat` int(11) DEFAULT NULL,
  `lemak` int(11) DEFAULT NULL,
  `tanggal` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `menu_makanan`
--

INSERT INTO `menu_makanan` (`id_menu`, `nama_menu`, `kalori`, `protein`, `karbohidrat`, `lemak`, `tanggal`) VALUES
(1, 'Nasi Ayam Teriyaki', 650, 30, 80, 15, '2026-06-01'),
(2, 'Nasi Ikan Goreng', 620, 28, 75, 18, '2026-06-02'),
(3, 'Nasi Telur Balado', 550, 20, 78, 12, '2026-06-03'),
(4, 'Nasi Rendang', 700, 35, 82, 20, '2026-06-04'),
(5, 'Nasi Ayam Kecap', 600, 25, 80, 14, '2026-06-05'),
(6, 'Nasi Lele Crispy', 630, 27, 76, 17, '2026-06-06'),
(7, 'Nasi Soto Ayam', 580, 22, 72, 13, '2026-06-07'),
(8, 'Nasi Daging Semur', 690, 33, 81, 19, '2026-06-08'),
(9, 'Nasi Ayam Geprek', 670, 31, 79, 18, '2026-06-09'),
(10, 'Nasi Tuna Bakar', 610, 29, 74, 15, '2026-06-10');

-- --------------------------------------------------------

--
-- Table structure for table `sekolah`
--

CREATE TABLE `sekolah` (
  `id_sekolah` int(11) NOT NULL,
  `nama_sekolah` varchar(100) DEFAULT NULL,
  `alamat` text DEFAULT NULL,
  `kecamatan` varchar(100) DEFAULT NULL,
  `penanggung_jawab` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `sekolah`
--

INSERT INTO `sekolah` (`id_sekolah`, `nama_sekolah`, `alamat`, `kecamatan`, `penanggung_jawab`) VALUES
(1, 'SDN 1 Wonosari', 'Jl. Merdeka No.1', 'Wonosari', 'Siti Aminah'),
(2, 'SDN 2 Wonosari', 'Jl. Pendidikan No.2', 'Wonosari', 'Budi Santoso'),
(3, 'SMPN 1 Playen', 'Jl. Raya Playen', 'Playen', 'Rina Lestari'),
(4, 'SMPN 2 Playen', 'Jl. Pendidikan Playen', 'Playen', 'Agus Setiawan'),
(5, 'SDN Karangmojo', 'Jl. Karangmojo No.10', 'Karangmojo', 'Yuni Astuti'),
(6, 'SMPN Karangmojo', 'Jl. Pemuda No.15', 'Karangmojo', 'Eko Prasetyo'),
(7, 'SDN Semanu', 'Jl. Semanu Timur', 'Semanu', 'Dewi Kartika'),
(8, 'SMPN Semanu', 'Jl. Semanu Barat', 'Semanu', 'Andi Nugroho'),
(9, 'SDN Paliyan', 'Jl. Paliyan Tengah', 'Paliyan', 'Nur Hidayah'),
(10, 'SMPN Paliyan', 'Jl. Paliyan Selatan', 'Paliyan', 'Rudi Hartono');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id_user` int(11) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `username` varchar(50) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `role` enum('admin','petugas') DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id_user`, `nama`, `username`, `password`, `role`) VALUES
(1, 'Administrator', 'admin', '114bd151f8fb0c58642d2170da4ae7d7c57977260ac2cc8905306cab6b2acabc', 'admin'),
(2, 'Petugas MBG', 'petugas', 'a665a45920422f9d417e4867efdc4fb8a04a1f3fff1fa07e998e86f7f7a27ae3', 'petugas');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `distribusi`
--
ALTER TABLE `distribusi`
  ADD PRIMARY KEY (`id_distribusi`),
  ADD KEY `id_jadwal` (`id_jadwal`),
  ADD KEY `id_menu` (`id_menu`);

--
-- Indexes for table `jadwal_distribusi`
--
ALTER TABLE `jadwal_distribusi`
  ADD PRIMARY KEY (`id_jadwal`),
  ADD KEY `id_sekolah` (`id_sekolah`),
  ADD KEY `id_petugas` (`id_petugas`);

--
-- Indexes for table `menu_makanan`
--
ALTER TABLE `menu_makanan`
  ADD PRIMARY KEY (`id_menu`);

--
-- Indexes for table `sekolah`
--
ALTER TABLE `sekolah`
  ADD PRIMARY KEY (`id_sekolah`);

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
-- AUTO_INCREMENT for table `distribusi`
--
ALTER TABLE `distribusi`
  MODIFY `id_distribusi` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `jadwal_distribusi`
--
ALTER TABLE `jadwal_distribusi`
  MODIFY `id_jadwal` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `menu_makanan`
--
ALTER TABLE `menu_makanan`
  MODIFY `id_menu` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `sekolah`
--
ALTER TABLE `sekolah`
  MODIFY `id_sekolah` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id_user` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `distribusi`
--
ALTER TABLE `distribusi`
  ADD CONSTRAINT `distribusi_ibfk_1` FOREIGN KEY (`id_jadwal`) REFERENCES `jadwal_distribusi` (`id_jadwal`),
  ADD CONSTRAINT `distribusi_ibfk_2` FOREIGN KEY (`id_menu`) REFERENCES `menu_makanan` (`id_menu`);

--
-- Constraints for table `jadwal_distribusi`
--
ALTER TABLE `jadwal_distribusi`
  ADD CONSTRAINT `jadwal_distribusi_ibfk_1` FOREIGN KEY (`id_sekolah`) REFERENCES `sekolah` (`id_sekolah`),
  ADD CONSTRAINT `jadwal_distribusi_ibfk_2` FOREIGN KEY (`id_petugas`) REFERENCES `users` (`id_user`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
