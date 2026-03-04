<?php include("includes/header.php");



	require("includes/function.php");

	$kwallpaper=new  k_wallpaper;

	
?>

<script src="js/levels.js" type="text/javascript"></script>

  

                <!-- h2 stays for breadcrumbs -->                                

                <div id="main">                	

					 <h2><a href="home.php">Dashboard</a> &raquo; <a href="#" class="active"></a></h2>

                     <h3>Add Product</h3>                   	

					

					<form action="" method="post"  enctype="multipart/form-data">

                    <input type="hidden" name="actions" value="product"/>

                    <input type="hidden" name="actions_type" value="add"/>

						<fieldset>
                         <p><label>Product Name:</label>

                            	<input type="text" name="product_name" id="product_name" value="" class="text-long" />
                              </p>

                              <p><label>Category:</label>
                              <select name="category_id">
                              <option value="" disabled selected>Select category</option>
                              <?php  
                              $sql = "select * from category";
                              $result = mysqli_query($cn, $sql);
                              while ($row = mysqli_fetch_array($result)) { ?>
                               <option value="<?php echo $row['id']; ?>"><?php echo $row['name']; ?></option>
                             <?php } ?>
                               
                                
                              </select>
                              </p>


                              <p><label>Price:</label>
                              <input type="text" name="price" id="price" value="" class="text-long" /></p>
                              
                                  <p><label>Details:</label>
                              <input type="text" name="details" id="details" value="" class="text-long"/></p>

                              <p><label>Image:</label>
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

        

<?php include("includes/footer.php");?>       

