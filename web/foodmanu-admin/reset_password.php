<?php

	include("includes/connection.php");


if (@$_GET['code']) {

	$get_user_name =$_GET['user_name'];

	$get_code =$_GET['code'];

	$query="SELECT * FROM users WHERE user_name ='".$get_user_name."'";

	$re1=mysqli_query($cn,$query);

	while ($row = mysqli_fetch_assoc($re1)) {

		$db_code =$row['passreset'];

		$db_user_name = $row['user_name'];


		
	}

	if ($get_user_name == $db_user_name && $get_code == $db_code) {


		echo "


		<!DOCTYPE html5>
<html>
<head>
 <title></title>
 <style type='text/css'>
 		body {
    			background-color: lightblue;
    			text-align: center;			
				}

		h1 {
    			color: navy;
    			margin-left: 20px;
		}
		label{
			text-align:left;
		}



 </style>
</head>
<body>

<h3>Reset Password</h3>
<form  method='POST' action='pss_reset_complete.php?code=$get_code' accept-charset='utf-8' enctype='multipart/form-data'>

<div>
 <label>Password:</label><br>
 <input type='password' name='password' size='20' /><br />
</div>
</p>
<p>
<div>
	<label>ReEnter Password:</label><br>
	<input type='password' name='psw1' size='20' /><br />
</div>
</p>
<p>
<div>
	<input type ='hidden' name ='user_name' value ='$db_user_name'/>
</div>
</p>
<p>
<div>
	<input type='submit' name='submit' value='Reset Password'>
	</div>
	</p>


	
	</form>
	</body>
</html>
";



}



}
	


if (!@$_GET['code']) {
	



echo "

<!DOCTYPE html5>
<html>
<head>
 <title></title>
 <style type='text/css'>
 		body {
    			background-color: lightblue;
    			text-align: center;			
				}

		h1 {
    			color: navy;
    			margin-left: 20px;
		}
		label{
			text-align:left;
		}



 </style>
</head>
<body>

<h3>Reset Password</h3>
<form  method='POST' action='' accept-charset='utf-8' enctype='multipart/form-data'>

<div>
 <label>User Name:</label><br>
 <input type='text' name='user_name' size='20'/><br />
</div>
</p>
<p>
<div>
	<label>User Email:</label><br>
	<input type='email' name='email' size='20' /><br />
</div>
</p>
<p>
<div>
	<input type='submit' name='submit' value='Submit'>
	</div>
	</p>


	
	</form>



</body>
</html>

";



	if (isset($_POST['submit'])) {

		$user_name=$_POST['user_name'];

		$db_email=$_POST['email'];

		$query = "SELECT * FROM users WHERE user_name ='".$user_name."'";
		$result =mysqli_query($cn,$query);

		//print_r($result);
		//die();
		//die($result);
		$num_row =mysqli_num_rows($result);

		if($num_row!=0) 
		{

			while ($row = mysqli_fetch_assoc($result)) {
				
				$db_email =$row['email'];
			}

			if($email = $db_email){


				$code = rand(10000 , 1000000);

				$to = $db_email;

				$subject = " Password Reset ";

				$body = " This is  an automated emil.plz Donot reply this email.
				Click the link  below or paste in your browser 

				http://www.takeawaymobileapplication.uk/clients/apis/car-classified/reset_password.php?code=$code&user_name=$user_name

				";

				$query="UPDATE users SET passreset ='".$code."' WHERE user_name ='".$user_name."'";

				$re=mysqli_query($cn,$query);

				mail($to, $subject, $body);

				echo "Check your Email";


			}
			else{
				echo "Email is incorrect";
			}

			
		}
		else
		{
			echo "The UserName Not Exist";
		}




	}

	
}





?>