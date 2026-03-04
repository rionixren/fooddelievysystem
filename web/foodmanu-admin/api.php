<?php 

include("includes/connection.php");


	 if(isset($_GET['category']))

	{

		$limit=$_GET['category'];	 	

		$query="SELECT * FROM category";

  		$re=mysqli_query($cn, $query);

	}


	elseif(isset($_GET['category_id']))

	{

		$limit=$_GET['category_id'];	 	

		$query="SELECT * FROM products where category_id='".$_GET['category_id']."'";

  		$re=mysqli_query($cn, $query);

	}

	elseif(isset($_POST['products']))

 	{
	//echo '<pre>';print_r($_POST);die;

  		$limit=$_POST['products']; 

  		if (isset($_POST['category_id'])) {


	  		$query="SELECT * FROM products where category_id = '".$_POST['category_id']."'";
	  		//die($query);

	  		$re=mysqli_query($cn, $query);	  		

  		}

	}

	elseif(isset($_POST['product_detail']))

 	{

 		//echo '<pre>';print_r($_POST);die;

  		$limit=$_POST['product_detail']; 

  		if (isset($_POST['id'])) {

	  		$query="SELECT * FROM products where id = '".$_POST['id']."'";
	  		//die($query);

	  		$re=mysqli_query($cn, $query);	  		

  		}  		 

	}

	elseif(isset($_POST['history']))
		{
			//print_r($_POST);die();
             $limit=$_POST['history'];

             $userId = $_POST['user_id'];
             $productname = $_POST['product_name'];
             $quantity = $_POST['quantity'];
             $price = $_POST['price'];
             $image = $_POST['image'];


             $query = "insert into history (user_id, product_name, quantity, price, image, updated_at)

			 values ('".$userId."', '".$productname."', '".$quantity."', '".$price."', '".$image."', Now())";

			//echo($query);die();

			$res = mysqli_query($cn, $query);

			if($res){
				$message = [ 'message' => 'Order has been placed!!'];
				exit(json_encode($message));
			} else {
				$message = [ 'message' => 'There is an error!!'];
				exit(json_encode($message));
			}
                          
		}


	elseif(isset($_POST['order_history']))

 	{

 		//echo '<pre>';print_r($_POST);die;

  		$limit=$_POST['order_history']; 

  		if (isset($_POST['user_id'])) {

	  		$query="SELECT * FROM history where user_id = '".$_POST['user_id']."'";
	  		//die($query);

	  		$re=mysqli_query($cn, $query);	  		

  		}  		 

	}

	// For users

	elseif(isset($_POST['signup']))

		{
			//echo '<pre>';print_r($_POST);die;

			$name = $_POST['name'];
			$email = $_POST['email'];
			$password = md5($_POST['password']);
			$address = $_POST['address'];
			$phone = $_POST['phone'];

			$query = "insert into users (name, email, password, address, phone, updated_at)

			 values ('".$name."', '".$email."', '".$password."', '".$address."', '".$phone."', Now())";

			//echo($query);die();

			$res = mysqli_query($cn, $query);

			if($res){
				$message = [ 'message' => 'record added successfully!!'];
				exit(json_encode($message));
			} else {
				$message = [ 'message' => 'There is an error!!'];
				exit(json_encode($message));
			}

		}

		elseif(isset($_POST['login']))

		 {
		 	//echo '<pre>';print_r($_POST);die;

			$username = $_POST['username'];
			$password = md5($_POST['password']);

			$query = "select * from users where email = '".$username."' and password = '".$password."'";

			$result = mysqli_query($cn, $query);
			$re = mysqli_num_rows($result);

			if ($re) {
			$data = mysqli_fetch_array($result);
			//print_r($data);
			$message = ['message' => $data];
			exit(json_encode($message));
			} else {
			$message = ['message' => 'credentials doesnot match!! '];
			exit(json_encode($message));
			}

		 }

		elseif(isset($_POST['update']))

		{
			//echo '<pre>';print_r($_POST);die;

			if(isset($_POST['id']) && (isset($_POST['name']) || isset($_POST['email']) || isset($_POST['password']) || isset($_POST['address']) || isset($_POST['phone']))){


	            $query = "update users set";

	            if(isset($_POST['name'])){

	            	$query .= " name='".$_POST['name']."',";	
	            }

	            if(isset($_POST['email'])){

	            	$query .= " email='".$_POST['email']."',";	
	            }

	            if(isset($_POST['password'])){

	            	$query .= " password='".md5($_POST['password'])."',";	
	            }

	            if(isset($_POST['address'])){

	            	$query .= " address='".$_POST['address']."',";	

	            }

	            if(isset($_POST['phone'])){

	            	$query .= " phone='".$_POST['phone']."',";	
	            }

	      
	            $query .= " updated_at= Now() where id ='".$_POST['id']."'" ;

	 					//echo($query);die();

				$re = mysqli_query($cn, $query);

				if($re){

					$message = [ 'message' => 'User updated successfully!!'];

					exit(json_encode($message));

				} else {

					$message = [ 'message' => 'There is an error!!'];

					exit(json_encode($message));
				}



				}else{

					$message = [ 'message' => 'There is nothing to update!!'];

					exit(json_encode($message));

			}

		}

		elseif(isset($_POST['change_password']))
		{
             $limit=$_POST['change_password'];

             $oldpass= md5($_POST['oldpass']);
             $newpass = md5($_POST['newpass']);

             if (isset($_POST['id'])) {
             	$sql = "select * from users where id='".$_POST['id']."'";
             	$query = mysqli_query($cn,$sql);
             	while ($data = mysqli_fetch_array($query)) {
             		$dbpass = $data['password'];
             	}
             }
             if ($oldpass==$dbpass) {
             	$sql = "Update users set password = '".$newpass."' where id = '".$_POST['id']."'";
             	$query = mysqli_query($cn,$sql);
             	if ($query) {
             		$message = [ 'message' => 'Password has been changed successfully!!'];
					exit(json_encode($message));
             	} else {
             		$message = [ 'message' => 'There is an error!!'];
					exit(json_encode($message));
             	}
             } else {
             		$message = [ 'message' => 'Password doesnot match!!'];
					exit(json_encode($message));
             }
              
		}

		elseif(isset($_POST['reset_password']))
		{
             $limit=$_POST['reset_password'];

             $email=$_POST['email'];

             $subject = " Password Reset ";

             $body = " This is  an automated emil.plz Donot reply this email. Click the link  below or paste in your browser.
                       
                http://www.takeawaymobileapplication.uk/clients/apis/foodmanu/reset_password.php ";
                                   
                        mail($email , $subject, $body);                
		}

		
	elseif(isset($_POST['delete']))

 	{

  		if (isset($_POST['id'])) {

  			
  			$query = "delete from users where id ='".$_POST['id']."' " ;

  			$re = mysqli_query($cn, $query);

  			if ($re) {

  				$message = ['message' => 'User has been deleted!!'];

  				exit(json_encode($message));

  			} else {

  				$message = ['message' => 'There is an error!!'];

  				exit(json_encode($message));

  			}

  		}

	}

	elseif(isset($_GET['users']))

 	{

  		$limit=$_GET['users']; 

  		$query="SELECT * FROM users";

  		$re=mysqli_query($cn, $query);  		 

	}


	elseif(isset($_GET['id']))

 	{

  		$limit=$_GET['id']; 

  		$query="SELECT * FROM users where id = '".$_GET['id']."' ";

  		$re=mysqli_query($cn, $query);

  		/*while ($row = mysqli_fetch_array($re)) {

  			echo $row;

  			echo $row['user_name'];

  		}*/

  	}

	else

	{

		$query="SELECT lid,level_name,required_points FROM tbl_levels";
	}

	$resouter = mysqli_query($cn, $query);

     $set = array();

    @$total_records = mysqli_num_rows($resouter);//print_r($total_records);


	if ($total_records!=''){

    if($total_records >= 1){

        while ($link = mysqli_fetch_array($resouter, MYSQL_ASSOC)){

            $set['Data'][]= $link;


        }

    }


    echo $val= str_replace('\\/', '/', json_encode($set));


}

else{


   $message = [ 'message' => 'No Record found!!'];

    exit(json_encode($message));

}


?>