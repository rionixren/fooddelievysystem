<?php //error_reporting(1);
require_once("thumbnail_images.class.php");
class k_wallpaper

{


}


  if(isset($_REQUEST["actions"]) && $_REQUEST["actions"]==="category")
	  {

		  if(isset($_REQUEST["actions_type"]) && $_REQUEST["actions_type"]==="add")

		  {
			 
			/* .................................................
			Upload file pdf or doc
			
			....................................................*/
			
			 if($_FILES["back_image"]["name"]!=''){
					$imagename=$_FILES["back_image"]["name"];
					 
					
					/* add gmt date with image name(start)  */
					 $filterImage1=str_replace(' ','_', $imagename);
					 $temp = explode(".", $filterImage1);
					 $extension = end($temp);
					
					 $filterImage = substr($filterImage1, 0, strrpos($filterImage1, "."));
					 $gmtimenow = time() - (int)substr(date('O'),0,3)*60*60;
					
					 $filterImage1=$filterImage1.'_'.$gmtimenow.'.'.$extension;
					/* add gmt date with image name(start)  */
						 
				$allowedExts = array("gif", "jpeg", "jpg", "png","JPG");

				$temp = explode(".", $filterImage1);

				 $extension = end($temp);

				$dir = '';

				if ((($_FILES["back_image"]["type"] == "image/gif")

				|| ($_FILES["back_image"]["type"] == "image/jpeg")

				|| ($_FILES["back_image"]["type"] == "image/jpg")

				|| ($_FILES["back_image"]["type"] == "image/jpeg")

				|| ($_FILES["back_image"]["type"] == "image/x-png")
				|| ($_FILES["back_image"]["type"] == "image/JPG")

				|| ($_FILES["back_image"]["type"] == "image/png"))

				

				&& in_array($extension, $allowedExts)) {

					

				  if ($_FILES["back_image"]["error"] > 0) {

					echo "Return Code: " . $_FILES["back_image"]["error"] . "<br>";

					

				  } else {

						 "Upload: " . $_FILES["back_image"]["name"] . "<br>";

						"Type: " . $_FILES["back_image"]["type"] . "<br>";

					 "Size: " . ($_FILES["back_image"]["size"] / 1024) . " kB<br>";

					"Temp file: " . $_FILES["back_image"]["tmp_name"] . "<br>";

				  

					if (file_exists("uploads/thumbnail/" . $filterImage1)) {

					   $filterImage1 . " already exists. ";

					} else {

					  move_uploaded_file($_FILES["back_image"]["tmp_name"],"uploads/back_images/". $filterImage1);

					//echo "Stored in: " . $dir . $filterImage1;

					}

				  }

				} else {

				  echo "Invalid file";

				}

					 
					 }

				 if($_FILES["logo_image"]["name"]!=''){
					$imagename=$_FILES["logo_image"]["name"];
					 
					
					/* add gmt date with image name(start)  */
					 $filterImage2=str_replace(' ','_', $imagename);
					 $temp = explode(".", $filterImage2);
					 $extension = end($temp);
					
					 $filterImage2 = substr($filterImage2, 0, strrpos($filterImage2, "."));
					 $gmtimenow = time() - (int)substr(date('O'),0,3)*60*60;
					
					 $filterImage2=$filterImage2.'_'.$gmtimenow.'.'.$extension;
					/* add gmt date with image name(start)  */
						 
				$allowedExts = array("gif", "jpeg", "jpg", "png","JPG");

				$temp = explode(".", $filterImage2);

				 $extension = end($temp);

				$dir = '';

				if ((($_FILES["logo_image"]["type"] == "image/gif")

				|| ($_FILES["logo_image"]["type"] == "image/jpeg")

				|| ($_FILES["logo_image"]["type"] == "image/jpg")

				|| ($_FILES["logo_image"]["type"] == "image/jpeg")

				|| ($_FILES["logo_image"]["type"] == "image/x-png")
				|| ($_FILES["logo_image"]["type"] == "image/JPG")

				|| ($_FILES["logo_image"]["type"] == "image/png"))

				

				&& in_array($extension, $allowedExts)) {

					

				  if ($_FILES["logo_image"]["error"] > 0) {

					echo "Return Code: " . $_FILES["logo_image"]["error"] . "<br>";

					

				  } else {

						 "Upload: " . $_FILES["logo_image"]["name"] . "<br>";

						"Type: " . $_FILES["logo_image"]["type"] . "<br>";

					 "Size: " . ($_FILES["logo_image"]["size"] / 1024) . " kB<br>";

					"Temp file: " . $_FILES["logo_image"]["tmp_name"] . "<br>";

				  

					if (file_exists("uploads/thumbnail/" . $filterImage2)) {

					   $filterImage2 . " already exists. ";

					} else {

					  move_uploaded_file($_FILES["logo_image"]["tmp_name"],"uploads/logo_images/". $filterImage2);

					//echo "Stored in: " . $dir . $filterImage2;

					}

				  }

				} else {

				  echo "Invalid file";

				}

					 
					 }
 $sql="insert into category (name, back_image, logo_image, updated_at) values('".$_POST["name"]."', '".$filterImage1."', '".$filterImage2."', Now())";	  

		//print_r($sql);die();
			   mysqli_query($cn, $sql) or die(mysqli_error());

			   
				 ?>
<script>  window.location.href ="category_list.php"</script>
<?php

			  

			   

			  

		  }

		   else if(isset($_REQUEST["actions_type"]) && $_REQUEST["actions_type"]==="update_category")

		  { 
		
		 
		  
			if($_FILES["back_image"]["name"]!=='' && $_FILES["logo_image"]["name"]!=='' ){
				 if($_FILES["back_image"]["name"]!=''){
					$imagename=$_FILES["back_image"]["name"];
					 
					
					/* add gmt date with image name(start)  */
					 $filterImage1=str_replace(' ','_', $imagename);
					 $temp = explode(".", $filterImage1);
					 $extension = end($temp);
					
					 $filterImage = substr($filterImage1, 0, strrpos($filterImage1, "."));
					 $gmtimenow = time() - (int)substr(date('O'),0,3)*60*60;
					
					 $filterImage1=$filterImage1.'_'.$gmtimenow.'.'.$extension;
					/* add gmt date with image name(start)  */
						 
				$allowedExts = array("gif", "jpeg", "jpg", "png","JPG");

				$temp = explode(".", $filterImage1);

				 $extension = end($temp);

				$dir = '';

				if ((($_FILES["back_image"]["type"] == "image/gif")

				|| ($_FILES["back_image"]["type"] == "image/jpeg")

				|| ($_FILES["back_image"]["type"] == "image/jpg")

				|| ($_FILES["back_image"]["type"] == "image/jpeg")

				|| ($_FILES["back_image"]["type"] == "image/x-png")
				|| ($_FILES["back_image"]["type"] == "image/JPG")

				|| ($_FILES["back_image"]["type"] == "image/png"))

				

				&& in_array($extension, $allowedExts)) {

					

				  if ($_FILES["back_image"]["error"] > 0) {

					echo "Return Code: " . $_FILES["back_image"]["error"] . "<br>";

					

				  } else {

						 "Upload: " . $_FILES["back_image"]["name"] . "<br>";

						"Type: " . $_FILES["back_image"]["type"] . "<br>";

					 "Size: " . ($_FILES["back_image"]["size"] / 1024) . " kB<br>";

					"Temp file: " . $_FILES["back_image"]["tmp_name"] . "<br>";

				  

					if (file_exists("uploads/thumbnail/" . $filterImage1)) {

					   $filterImage1 . " already exists. ";

					} else {

					  move_uploaded_file($_FILES["back_image"]["tmp_name"],"uploads/back_images/". $filterImage1);

					//echo "Stored in: " . $dir . $filterImage1;

					}

				  }

				} else {

				  echo "Invalid file";

				}

					 
					 }

				 if($_FILES["logo_image"]["name"]!=''){
					$imagename=$_FILES["logo_image"]["name"];
					 
					
					/* add gmt date with image name(start)  */
					 $filterImage2=str_replace(' ','_', $imagename);
					 $temp = explode(".", $filterImage2);
					 $extension = end($temp);
					
					 $filterImage2 = substr($filterImage2, 0, strrpos($filterImage2, "."));
					 $gmtimenow = time() - (int)substr(date('O'),0,3)*60*60;
					
					 $filterImage2=$filterImage2.'_'.$gmtimenow.'.'.$extension;
					/* add gmt date with image name(start)  */
						 
				$allowedExts = array("gif", "jpeg", "jpg", "png","JPG");

				$temp = explode(".", $filterImage2);

				 $extension = end($temp);

				$dir = '';

				if ((($_FILES["logo_image"]["type"] == "image/gif")

				|| ($_FILES["logo_image"]["type"] == "image/jpeg")

				|| ($_FILES["logo_image"]["type"] == "image/jpg")

				|| ($_FILES["logo_image"]["type"] == "image/jpeg")

				|| ($_FILES["logo_image"]["type"] == "image/x-png")
				|| ($_FILES["logo_image"]["type"] == "image/JPG")

				|| ($_FILES["logo_image"]["type"] == "image/png"))

				

				&& in_array($extension, $allowedExts)) {

					

				  if ($_FILES["logo_image"]["error"] > 0) {

					echo "Return Code: " . $_FILES["logo_image"]["error"] . "<br>";

					

				  } else {

						 "Upload: " . $_FILES["logo_image"]["name"] . "<br>";

						"Type: " . $_FILES["logo_image"]["type"] . "<br>";

					 "Size: " . ($_FILES["logo_image"]["size"] / 1024) . " kB<br>";

					"Temp file: " . $_FILES["logo_image"]["tmp_name"] . "<br>";

				  

					if (file_exists("uploads/thumbnail/" . $filterImage2)) {

					   $filterImage2 . " already exists. ";

					} else {

					  move_uploaded_file($_FILES["logo_image"]["tmp_name"],"uploads/logo_images/". $filterImage2);

					//echo "Stored in: " . $dir . $filterImage2;

					}

				  }

				} else {

				  echo "Invalid file";

				}

					 
					 }				
					 $sql="UPDATE category SET name='".$_POST["name"]."', back_image = '".$filterImage1."', logo_image = '".$filterImage2."', updated_at = Now() WHERE id='".$_REQUEST["id"]."'";
					 //print_r($sql);die();
				   mysqli_query($cn, $sql) or die(mysqli_error());
					?>
       				 <script>  window.location.href ="category_list.php"</script>
					<?php	 
			
				}
				else if($_FILES["back_image"]["name"]!=''   &&  $_FILES["logo_image"]["name"]==''){
					
					 if($_FILES["back_image"]["name"]!=''){
					$imagename=$_FILES["back_image"]["name"];
					 
					
					/* add gmt date with image name(start)  */
					 $filterImage1=str_replace(' ','_', $imagename);
					 $temp = explode(".", $filterImage1);
					 $extension = end($temp);
					
					 $filterImage = substr($filterImage1, 0, strrpos($filterImage1, "."));
					 $gmtimenow = time() - (int)substr(date('O'),0,3)*60*60;
					
					 $filterImage1=$filterImage1.'_'.$gmtimenow.'.'.$extension;
					/* add gmt date with image name(start)  */
						 
				$allowedExts = array("gif", "jpeg", "jpg", "png","JPG");

				$temp = explode(".", $filterImage1);

				 $extension = end($temp);

				$dir = '';

				if ((($_FILES["back_image"]["type"] == "image/gif")

				|| ($_FILES["back_image"]["type"] == "image/jpeg")

				|| ($_FILES["back_image"]["type"] == "image/jpg")

				|| ($_FILES["back_image"]["type"] == "image/jpeg")

				|| ($_FILES["back_image"]["type"] == "image/x-png")
				|| ($_FILES["back_image"]["type"] == "image/JPG")

				|| ($_FILES["back_image"]["type"] == "image/png"))

				

				&& in_array($extension, $allowedExts)) {

					

				  if ($_FILES["back_image"]["error"] > 0) {

					echo "Return Code: " . $_FILES["back_image"]["error"] . "<br>";

					

				  } else {

						 "Upload: " . $_FILES["back_image"]["name"] . "<br>";

						"Type: " . $_FILES["back_image"]["type"] . "<br>";

					 "Size: " . ($_FILES["back_image"]["size"] / 1024) . " kB<br>";

					"Temp file: " . $_FILES["back_image"]["tmp_name"] . "<br>";

				  

					if (file_exists("uploads/thumbnail/" . $filterImage1)) {

					   $filterImage1 . " already exists. ";

					} else {

					  move_uploaded_file($_FILES["back_image"]["tmp_name"],"uploads/back_images/". $filterImage1);

					//echo "Stored in: " . $dir . $filterImage1;

					}

				  }

				}
				 
				 
					 $sql="UPDATE category SET name='".$_POST["name"]."', back_image = '".$filterImage1."', updated_at = Now() WHERE id='".$_REQUEST["id"]."'";
					 //print_r($sql);die();
				   mysqli_query($cn, $sql) or die(mysqli_error());
					?>
       				 <script>  window.location.href ="category_list.php"</script>
					<?php
					
					}
				}
					
				else if($_FILES['logo_image']['name']!='' &&  $_FILES["back_image"]["name"]=='')
					{
						
					if($_FILES["logo_image"]["name"]!=''){
					$imagename=$_FILES["logo_image"]["name"];
					 
					
					/* add gmt date with image name(start)  */
					 $filterImage2=str_replace(' ','_', $imagename);
					 $temp = explode(".", $filterImage2);
					 $extension = end($temp);
					
					 $filterImage2 = substr($filterImage2, 0, strrpos($filterImage2, "."));
					 $gmtimenow = time() - (int)substr(date('O'),0,3)*60*60;
					
					 $filterImage2=$filterImage2.'_'.$gmtimenow.'.'.$extension;
					/* add gmt date with image name(start)  */
						 
				$allowedExts = array("gif", "jpeg", "jpg", "png","JPG");

				$temp = explode(".", $filterImage2);

				 $extension = end($temp);

				$dir = '';

				if ((($_FILES["logo_image"]["type"] == "image/gif")

				|| ($_FILES["logo_image"]["type"] == "image/jpeg")

				|| ($_FILES["logo_image"]["type"] == "image/jpg")

				|| ($_FILES["logo_image"]["type"] == "image/jpeg")

				|| ($_FILES["logo_image"]["type"] == "image/x-png")
				|| ($_FILES["logo_image"]["type"] == "image/JPG")

				|| ($_FILES["logo_image"]["type"] == "image/png"))

				

				&& in_array($extension, $allowedExts)) {

					

				  if ($_FILES["logo_image"]["error"] > 0) {

					echo "Return Code: " . $_FILES["logo_image"]["error"] . "<br>";

					

				  } else {

						 "Upload: " . $_FILES["logo_image"]["name"] . "<br>";

						"Type: " . $_FILES["logo_image"]["type"] . "<br>";

					 "Size: " . ($_FILES["logo_image"]["size"] / 1024) . " kB<br>";

					"Temp file: " . $_FILES["logo_image"]["tmp_name"] . "<br>";

				  

					if (file_exists("uploads/thumbnail/" . $filterImage2)) {

					   $filterImage2 . " already exists. ";

					} else {

					  move_uploaded_file($_FILES["logo_image"]["tmp_name"],"uploads/logo_images/". $filterImage2);

					//echo "Stored in: " . $dir . $filterImage2;

					}

				  }

				} else {

				  echo "Invalid file";

				}

					 
					 }
					 $sql="UPDATE category SET name='".$_POST["name"]."', logo_image='".$filterImage2."', updated_at = Now() WHERE id='".$_REQUEST["id"]."'";
					 //print_r($sql);die();

				   mysqli_query($cn, $sql) or die(mysqli_error());
					?>
       				 <script>  window.location.href ="category_list.php"</script>
					<?php

			 }
					else{
						//print_r($_POST);die();
						//echo $_POST["category"];die;
	$sql="UPDATE category SET name='".$_POST["name"]."', updated_at = Now() WHERE id='".$_REQUEST["id"]."'";
	//print_r($sql);die();
					  mysqli_query($cn, $sql) or die(mysqli_error());
					?>
       				 <script>  window.location.href ="category_list.php"</script>
					<?php
							}
				
			
		  }

		   else if(isset($_REQUEST["actions_type"]) && $_REQUEST["actions_type"]==="delete")

		  { 
			$sql="delete from category WHERE id='".$_REQUEST["id"]."'";
	
					   mysqli_query($cn, $sql) or die(mysqli_error());
				?>
				<script>  window.location.href ="category_list.php"</script>
                <?php

				  

		  }

	  }



if(isset($_REQUEST["actions"]) && $_REQUEST["actions"]==="product")

{
    if(isset($_REQUEST["actions_type"]) && $_REQUEST["actions_type"]==="add")

    {

    	if($_FILES["image"]["name"]!=''){
					$imagename=$_FILES["image"]["name"];
					 
					
					/* add gmt date with image name(start)  */
					 $filterImage=str_replace(' ','_', $imagename);
					 $temp = explode(".", $filterImage);
					 $extension = end($temp);
					
					 $filterImage = substr($filterImage, 0, strrpos($filterImage, "."));
					 $gmtimenow = time() - (int)substr(date('O'),0,3)*60*60;
					
					 $filterImage=$filterImage.'_'.$gmtimenow.'.'.$extension;
					/* add gmt date with image name(start)  */
						 
				$allowedExts = array("gif", "jpeg", "jpg", "png","JPG");

				$temp = explode(".", $filterImage);

				 $extension = end($temp);

				$dir = '';

				if ((($_FILES["image"]["type"] == "image/gif")

				|| ($_FILES["image"]["type"] == "image/jpeg")

				|| ($_FILES["image"]["type"] == "image/jpg")

				|| ($_FILES["image"]["type"] == "image/jpeg")

				|| ($_FILES["image"]["type"] == "image/x-png")
				|| ($_FILES["image"]["type"] == "image/JPG")

				|| ($_FILES["image"]["type"] == "image/png"))

				

				&& in_array($extension, $allowedExts)) {

					

				  if ($_FILES["image"]["error"] > 0) {

					echo "Return Code: " . $_FILES["image"]["error"] . "<br>";

					

				  } else {

						 "Upload: " . $_FILES["image"]["name"] . "<br>";

						"Type: " . $_FILES["image"]["type"] . "<br>";

					 "Size: " . ($_FILES["image"]["size"] / 1024) . " kB<br>";

					"Temp file: " . $_FILES["image"]["tmp_name"] . "<br>";

				  

					if (file_exists("uploads/thumbnail/" . $filterImage)) {

					   $filterImage . " already exists. ";

					} else {

					  move_uploaded_file($_FILES["image"]["tmp_name"],"uploads/product_images/". $filterImage);

					//echo "Stored in: " . $dir . $filterImage;

					}

				  }

				} else {

				  echo "Invalid file";

				}

					 
					 }

        $sql="insert into products (product_name, category_id, price, details, image, updated_at)
         values('".$_POST["product_name"]."', '".$_POST["category_id"]."', '".$_POST["price"]."',
          '".$_POST["details"]."', '".$filterImage."', Now())";
			//print_r($sql);die();
        mysqli_query($cn, $sql) or die(mysqli_error());
        // @header("Location:category.php");
        ?>
        <script>  window.location.href ="products.php"</script>
    <?php

    }

    if(isset($_REQUEST["actions_type"]) && $_REQUEST["actions_type"]==="update")

    {

    	if($_FILES["image"]["name"]!=''){
					$imagename=$_FILES["image"]["name"];
					 
					
					/* add gmt date with image name(start)  */
					 $filterImage=str_replace(' ','_', $imagename);
					 $temp = explode(".", $filterImage);
					 $extension = end($temp);
					
					 $filterImage = substr($filterImage, 0, strrpos($filterImage, "."));
					 $gmtimenow = time() - (int)substr(date('O'),0,3)*60*60;
					
					 $filterImage=$filterImage.'_'.$gmtimenow.'.'.$extension;
					/* add gmt date with image name(start)  */
						 
				$allowedExts = array("gif", "jpeg", "jpg", "png","JPG");

				$temp = explode(".", $filterImage);

				 $extension = end($temp);

				$dir = '';

				if ((($_FILES["image"]["type"] == "image/gif")

				|| ($_FILES["image"]["type"] == "image/jpeg")

				|| ($_FILES["image"]["type"] == "image/jpg")

				|| ($_FILES["image"]["type"] == "image/jpeg")

				|| ($_FILES["image"]["type"] == "image/x-png")
				|| ($_FILES["image"]["type"] == "image/JPG")

				|| ($_FILES["image"]["type"] == "image/png"))

				

				&& in_array($extension, $allowedExts)) {

					

				  if ($_FILES["image"]["error"] > 0) {

					echo "Return Code: " . $_FILES["image"]["error"] . "<br>";

					

				  } else {

						 "Upload: " . $_FILES["image"]["name"] . "<br>";

						"Type: " . $_FILES["image"]["type"] . "<br>";

					 "Size: " . ($_FILES["image"]["size"] / 1024) . " kB<br>";

					"Temp file: " . $_FILES["image"]["tmp_name"] . "<br>";

				  

					if (file_exists("uploads/thumbnail/" . $filterImage)) {

					   $filterImage . " already exists. ";

					} else {

					  move_uploaded_file($_FILES["image"]["tmp_name"],"uploads/product_images/". $filterImage);

					//echo "Stored in: " . $dir . $filterImage;

					}

				  }

				} else {

				  echo "Invalid file";

				}

					 
					 


        $sql="UPDATE products SET product_name='".$_POST["product_name"]."', category_id='".$_POST["category_id"]."',
         price='".$_POST["price"]."', details='".$_POST["details"]."', image='".$filterImage."', updated_at= Now() WHERE id='".$_REQUEST["id"]."'";
        //print_r($sql);die();
        mysqli_query($cn, $sql) or die(mysqli_error());

        //@header("Location:category.php");
        ?>
        <script>  window.location.href ="products.php"</script>
    <?php
	} else {

    	 $sql="UPDATE products SET product_name='".$_POST["product_name"]."', category_id='".$_POST["category_id"]."',
         price='".$_POST["price"]."', details='".$_POST["details"]."', updated_at= Now() WHERE id='".$_REQUEST["id"]."'";
        //print_r($sql);die();
        mysqli_query($cn, $sql) or die(mysqli_error());

        //@header("Location:category.php");
        ?>
        <script>  window.location.href ="products.php"</script>
    <?php

    }

    }
    else if(isset($_REQUEST["actions_type"]) && $_REQUEST["actions_type"]==="delete")

    {  $sql="delete from products WHERE id='".$_REQUEST["id"]."'";

        mysqli_query($cn, $sql) or die(mysqli_error());

        // @header("Location:category.php");
        ?>
        <script>  window.location.href ="products.php"</script>
    <?php

    }
}

	  
?>