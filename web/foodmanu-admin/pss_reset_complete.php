<?php

include("includes/connection.php");

$password=$_POST['password'];

$psw1=$_POST['psw1'];

$post_user_name=$_POST['user_name'];

$code =$_GET['code'];

if ($password==$psw1) {

	$enc_pass=md5($password);

	$query ="UPDATE users SET password ='".$enc_pass."' WHERE user_name ='".$post_user_name."'";
	
/*	$query ="UPDATE users SET passreset = 0 WHERE user_name ='".$post_user_name."'";*/

	$result =mysqli_query($cn,$query);

	echo "Your Password Has Been Updated";
	
}
else
{
	echo "Mismatch Password   Plz Re Enter Password";
}


?>