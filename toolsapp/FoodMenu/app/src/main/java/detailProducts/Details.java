package detailProducts;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.toolbox.NetworkImageView;

import DB.DbQuery;
import adaptor.Constants;
import bluehorntech.com.foodmenu.R;
import universal.AppController;
import universal.ImageLoader;
import universal.Utils;

/**
 * Created by BuAli_bluehorn on 25-Jun-15.
 */
public class Details extends Activity {
    TextView itemName, itemPrice, itemDetail;
    private com.android.volley.toolbox.ImageLoader imageLoader;
    RelativeLayout backgroundImage;
    ImageView  favorite;
    Button addCart;
    NetworkImageView imageView;

    Context context;
    String Item_name,Item_price, Item_detail;
    String Item_img;
    String url_image;
//    ImageLoader imageLoader = new ImageLoader(context);
    DbQuery query;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.burger_detail);
        context = getApplicationContext();
        Init();
        query = new DbQuery(context);
        ExtrasCollection();
//        int check = query.searchFavorite(Item_name);
//        if(check!=0){
//            favorite.setBackgroundResource(R.drawable.favorite_full);
//        }
        favorite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Constants objects = new Constants();
                String mItemName = itemName.getText().toString();
                int check = query.searchFavorite(mItemName);

                if (check==0) {
                    favorite.setBackgroundResource(R.drawable.favorite_full);
                    objects.ItemName = itemName.getText().toString();
                    query.insertInFavorite(objects);
                    Toast.makeText(getApplicationContext(), "item added to favorite", Toast.LENGTH_SHORT).show();
                }else {
                    favorite.setBackgroundResource(R.drawable.favorite);
                    query.removeFavorite(Item_name);
                    Toast.makeText(getApplicationContext(), "Removed from favorite", Toast.LENGTH_SHORT).show();
                }
            }
        });


        addCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DbQuery query = new DbQuery(getApplicationContext());
                int counter = 1;
                int backImage = backgroundImage.getId();
                Constants object = new Constants();

                String mItemName = itemName.getText().toString();
                String mItemPrice = itemPrice.getText().toString();
                int check = query.search(mItemName);
                if (check==0){
                object.ItemName = itemName.getText().toString();
                object.ItemPrice = itemPrice.getText().toString();
                object.ImgResId = url_image;
                object.counter = counter;
                query.insertInTest(object);
                Toast.makeText(getApplicationContext(), " Added to your order list", Toast.LENGTH_SHORT).show();
            }else{
                    check=check+1;
                    query.update(mItemName,check);
                    Toast.makeText(getApplicationContext(),""+check+ " Items added", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    private void ExtrasCollection(){

        Bundle extras = getIntent().getExtras();
        Item_name = extras.getString("itemname");
        Item_price = extras.getString("itemprice");
        Item_img = extras.getString("itemimg");
        Item_detail = extras.getString("itemD");


        itemName.setText(Item_name);
        itemPrice.setText(Item_price);
        itemDetail.setText(Item_detail);
        imageLoader = AppController.getInstance().getImageLoader();


         url_image = Utils.ProductImageUrl + Item_img;
        imageView.setImageUrl(url_image, imageLoader);
//        imageLoader.DisplayImage(Item_img, imageView);
//        backgroundImage.setBackgroundResource(Item_img);
    }
    private void Init(){
        itemName = (TextView)findViewById(R.id.textView4);
        itemPrice = (TextView)findViewById(R.id.textView5);
        backgroundImage = (RelativeLayout)findViewById(R.id.relativeLayout);
        imageView = (NetworkImageView)findViewById(R.id.idImageBackDetail);
        itemDetail = (TextView)findViewById(R.id.textView7);
        addCart = (Button)findViewById(R.id.idbtnaddtocart);
        favorite = (ImageView)findViewById(R.id.imageView4);

    }
}
