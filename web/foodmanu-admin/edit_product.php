<?php include("includes/header.php");



	require("includes/function.php");

	//$kwallpaper=new  k_wallpaper;

	

//echo	$_REQUEST['product_id'];die;

	//Get all Level 

	//$qry="SELECT * FROM tbl_products where product_id='".$_REQUEST['product_id']."'";
 $qry="SELECT products.*, category.id, category.name FROM products,category where products.category_id = category.id AND products.id='".$_REQUEST['id']."'";

	$result=mysqli_query($cn, $qry);
	

	while($data=mysqli_fetch_array($result)){    //print_r($row);die;
 ?>

 <script src="js/levels.js" type="text/javascript"></script>

<!-- h2 stays for breadcrumbs -->

<div id="main">
  <h2><a href="home.php">Dashboard</a> &raquo; <a href="#" class="active"></a></h2>
  <h3>Edit Products</h3>
  <form action="" method="post"  enctype="multipart/form-data">
    <input type="hidden" name="actions" value="product"/>
    <input type="hidden" name="actions_type" value="update"/>
    <fieldset>
                              <p><label>Product Name:</label>

                              <input type="text" name="product_name" id="product_name" value="<?php echo $data['product_name']; ?>" class="text-long" />
                              </p>

                              <p><label>Category:</label>
                              <select name="category_id">
                              <option value="" disabled selected>Select category</option>
                              <?php  
                              $sql = "select * from category";
                              $result = mysqli_query($cn, $sql);
                              while ($row = mysqli_fetch_array($result)) { ?>
                               <option value="<?php echo $row['id']; ?>"<?php if ($data['category_id'] == $row['id']) { echo 'selected="selected"';} ?>> <?php echo $row['name']; ?></option>
                             <?php } ?>
                               
                                
                              </select>
                              </p>


                              <p><label>Price:</label>
                              <input type="text" name="price" id="price" value="<?php echo $data['price']; ?>" class="text-long" /></p>
                              
                                  <p><label>Details:</label>
                              <input type="text" name="details" id="details" value="<?php echo $data['details']; ?>" class="text-long"/></p>

                              <p><label>Image:</label>
                              <img src="uploads/product_images/<?php echo $data['image']?>"style="height:40px;width:40px"/><br>
                              <input type="file" name="image" id="image" value="" class="text-long"/></p>

      <input type="submit" name="submit" value="Submit" />
    </fieldset>
  </form>
</div>

<!-- // #main -->

<div class="clear"></div>
</div>

<!-- // #container -->

</div>

<!-- // #containerHolder -->


	
	<?php	} ?>


<?php include("includes/footer.php");?>
