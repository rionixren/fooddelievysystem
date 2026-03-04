package adaptor;


/**
 * Created by BuAli_bluehorn on 01-Jul-15.
 */
public class Constants {





    public String id;
    public String user_id;
    public String product_name;
    public String quantity;
    public String category_id;
    public String price;
    public String details;
    public String image;

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public Constants(String id, String user_id, String product_name, String quantity, String price, String image, String name) {
        this.id = id;
        this.user_id = user_id;
        this.product_name = product_name;
        this.quantity = quantity;
        this.price = price;
        this.image = image;
        this.name = name;
    }

    public Constants(String id, String product_name, String category_id, String price, String details, String image) {
        this.id = id;
        this.product_name = product_name;
        this.category_id = category_id;
        this.price = price;
        this.details = details;
        this.image = image;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String name;
    public String back_image;
    public String logo_image;




    public Constants(String category_id, String name, String back_image, String logo_image) {
        this.category_id = category_id;
        this.name = name;
        this.back_image = back_image;
        this.logo_image = logo_image;
    }

    public String getCategory_id() {
        return category_id;
    }

    public void setCategory_id(String category_id) {
        this.category_id = category_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBack_image() {
        return back_image;
    }

    public void setBack_image(String back_image) {
        this.back_image = back_image;
    }

    public String getLogo_image() {
        return logo_image;
    }

    public void setLogo_image(String logo_image) {
        this.logo_image = logo_image;
    }

    public String date;
    public int  counter;
    public  String ItemName;
    public  String ItemDetail;
    public  String ItemPrice;
    public  String ImgResId;
    public String ObjectId;

    public String ImageBack;
    public String ImageLogo;
    public Constants(String objectId, String itemName, String itemDetail, String itemPrice, String imgResId){
        this.ObjectId= objectId;
        this.ItemName = itemName;
        this.ItemDetail=itemDetail;
        this.ItemPrice=itemPrice;
        this.ImgResId=imgResId;
    }
    public Constants(){

    }

    public Constants(String objectId, String imageback, String imagelogo){
        this.ObjectId= objectId;
        this.ImageBack = imageback;
        this.ImageLogo = imagelogo;
    }
    public String getImageBack() {
        return ImageBack;
    }

    public String getItemDetail() {
        return ItemDetail;
    }

    public String getObjectId() {
        return ObjectId;
    }

    public void setObjectId(String objectId) {
        ObjectId = objectId;
    }

    public void setItemDetail(String itemDetail) {
        ItemDetail = itemDetail;
    }

    public void setImageBack(String imageBack) {
        ImageBack = imageBack;
    }

    public String getImageLogo() {
        return ImageLogo;
    }

    public void setImageLogo(String imageLogo) {
        ImageLogo = imageLogo;
    }

    public int getCounter() {
        return counter;
    }

    public void setCounter(int counter) {
        this.counter = counter;
    }

    public String getImgResId() {
        return ImgResId;
    }

    public void setImgResId(String imgResId) {
        this.ImgResId = imgResId;
    }

    public String getItemName() {
        return ItemName;
    }

    public void setItemName(String itemName) {
        ItemName = itemName;
    }

    public String getItemPrice() {
        return ItemPrice;
    }

    public void setItemPrice(String itemPrice) {
        ItemPrice = itemPrice;
    }
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
