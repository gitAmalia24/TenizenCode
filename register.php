<?php
require_once 'koneksi.php';
if ($_SERVER['REQUEST_METHOD'] == "POST") {

// mengambil data user dari tabel user
$username = $_POST['username'];
$email = $_POST['email'];
$password = md5($_POST['password']);

// validasi apakah emailnya ada atau tidak
$check = mysqli_query($conn, "select * from user where email='$email'");

if (mysqli_num_rows($check) > 0) {
     echo "email sudah terdaftar";
 } else {
 $sql = "insert into user(username, email, password) values('$username', '$email', '$password')";
 if (mysqli_query($conn, $sql)) {
     echo "user berhasil dibuat";
    } else {
     echo "user gagal dibuat";
    }
}

} else {
 echo "Invalid request";
}
?>
