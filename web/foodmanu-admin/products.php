<?php include("includes/header.php");

	require("includes/function.php");
	$kwallpaper=new  k_wallpaper;
	
		
				
				$qry="SELECT * FROM products";
				$result=mysqli_query($cn, $qry);
	
	
?>
                <!-- h2 stays for breadcrumbs -->
              
                <div id="main">
                  <h2> Manage Products &raquo;</h2>
                
                
                	<form action="" class="jNice">
					 <h3 class="abtn"><a href="add_product.php">Add Product
                     </a></h3>
					 
                    	<table cellpadding="0" cellspacing="0">
						<tr align="center">
						<th>Name</th>					 
						<th>Price</th>
                        <th>Image</th>
                        
						<th>Edit</th>
						<th>Delete</th>
						
						</tr>
						<?php
						
							$i=0;
							while($row=mysqli_fetch_array($result))
							{
								//print_r($row);
							
						?>	
						                  
                                          
							<tr <?php if($i%2==0){?>class="odd"<?php }?> align="center">
                            <td><?php echo $row['product_name']?></td>
                              <td><?php echo $row['price']?></td>
                             <td><img src="uploads/product_images/<?php echo $row['image']?>"style="height:40px;width:40px"/></td>
                             
                              
                                <td class="action"><a href="edit_product.php?id=<?php echo $row['id'];?>" class="edit">Edit</a></td>
                                <td class="action"><a href="?actions=product&actions_type=delete&id=<?php echo $row['id'];?>" class="delete" onclick="return confirm('Are you sure you want to delete this Book');">Delete</a></td>
                            </tr>  
                               
						<?php
							$i++;
							}
						?>	 
				        </table>
					 
                </div>
                <!-- // #main -->
                
                <div class="clear"></div>
            </div>
            <!-- // #container -->
        </div>	
        <!-- // #containerHolder -->
        
<?php include("includes/footer.php");?>       
