<?php
if ($_SERVER['REQUEST_METHOD'] == "POST") {
    $nis = $_POST['nis'];
    $namasiswa = $_POST['namasiswa'];
    $jk = $_POST['jk'];
    $alamat = $_POST['alamat'];
    $tanggallahir = $_POST['tanggallahir'];
    $foto_base64 = $_POST['foto'];

    $imageData = base64_decode($foto_base64);
    $namaFile = $nis . "_siswa.jpg";
    $filePath = 'upload/' . $namaFile;

    if (file_put_contents($filePath, $imageData)) {
        require_once('koneksi.php');

        $sql = "INSERT INTO siswa(nis, namasiswa, jk, alamat, tanggallahir, foto)
        values('$nis', '$namasiswa', '$jk', '$alamat', '$tanggallahir', '$namaFile')";

        if (mysqli_query(mysql: $conn, query: $sql)) {
            echo "berhasi menyimpan data";
        }else {
            echo "gagal menyimpan data: " . mysqlli_error(mysql:$conn);
        }
            
        mysql_close(mysql: $conn);

    }else {
        echo"Gagal menyimpan foto";
    }
}
?>
      
