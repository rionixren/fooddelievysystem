<?php include("includes/header.php");

	require("includes/function.php");
	$kwallpaper=new  k_wallpaper;
	
	
	//Get all Level 
	$qry="SELECT * FROM category where id='".$_REQUEST['id']."'";
	$result=mysqli_query($cn, $qry);
	while($catlist=mysqli_fetch_array($result)){
		 $cat_name=$catlist['name'];
		 $cat_backimage = $catlist['back_image'];
		 $cat_logoimage = $catlist['logo_image'];
		}

	
?>
<script src="js/levels.js" type="text/javascript"></script>
  
                <!-- h2 stays for breadcrumbs -->                                
                <div id="main">                	

                     <h3>Add Category</h3>                   	
					
					<form action="" method="post"  enctype="multipart/form-data">
                    <input type="hidden" name="actions" value="category"/>
                    <input type="hidden" name="actions_type" value="update_category"/>
						<fieldset>
						
						
				                      <p><label>Name:</label>
                            	<input type="text"class="text-long" name="name" id="name" value="<?php echo $cat_name; ?>"  />
                            	</p>
                            	<p><label>Back Image:</label>
                                <input type="file" name="back_image" id="back_image" value="<?php echo $cat_backimage; ?>" class="text-long" />
                                </p>
                                <p><label>Logo Image:</label>
                                <input type="file" name="logo_image" id="logo_image" value="<?php echo $cat_logoimage; ?>" class="text-long" />
                                </p>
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
