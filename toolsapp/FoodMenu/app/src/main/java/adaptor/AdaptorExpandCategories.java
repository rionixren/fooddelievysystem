package adaptor;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.toolbox.NetworkImageView;

import java.util.ArrayList;

import DB.DbQuery;
import bluehorntech.com.foodmenu.R;
import detailProducts.Details;
import universal.AppController;
import universal.ImageLoader;
import universal.Utils;

/**
 * Created by BuAli_bluehorn on 03-Jul-15.
 */
public class AdaptorExpandCategories extends BaseAdapter {
    private com.android.volley.toolbox.ImageLoader imageLoader;

    ArrayList<Constants> myList = new ArrayList<Constants>();
    LayoutInflater inflater;
    Context context;
//    ImageLoader imageLoader = new ImageLoader(context);
    DbQuery query;
    String name;


    public AdaptorExpandCategories(Context context, ArrayList<Constants> myList) {
        this.myList = myList;
        this.context = context;
        inflater = LayoutInflater.from(this.context);
    }

    @Override
    public int getCount() {
        return myList.size();
    }

    @Override
    public Constants getItem(int position) {
        return myList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        final MyViewHolder mViewHolder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.list_item_expand_categories, parent, false);
            mViewHolder = new MyViewHolder();
            mViewHolder.detail = (Button)convertView.findViewById(R.id.idbtnMoreInfoBurger);
            mViewHolder.tvItemName = (TextView)convertView.findViewById(R.id.textView3);
            mViewHolder.tvItemPrice = (TextView)convertView.findViewById(R.id.idtvPriceBurger);
            mViewHolder.ivItem = (RelativeLayout)convertView.findViewById(R.id.idrlBurger);
            mViewHolder.image= (NetworkImageView)convertView.findViewById(R.id.idImageDetail);
            mViewHolder.favorite = (ImageView)convertView.findViewById(R.id.imageView);

            convertView.setTag(mViewHolder);
        } else {
            mViewHolder = (MyViewHolder) convertView.getTag();
        }

//        Constants currentListData = getItem(position);
        name = myList.get(position).getProduct_name();
        String details = myList.get(position).getDetails();
        String price = myList.get(position).getPrice();
        String image = myList.get(position).getImage();
        mViewHolder.favorite.setBackgroundResource(R.drawable.favorite);
        query = new DbQuery(context);
      int check = query.searchFavorite(name);
        if(check!=0){
//
        }

        mViewHolder.tvItemName.setText(name);
        mViewHolder.tvItemPrice.setText(price);
        imageLoader = AppController.getInstance().getImageLoader();


        String url_image = Utils.ProductImageUrl + image;
        mViewHolder.image.setImageUrl(url_image, imageLoader);


        mViewHolder.detail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context, Details.class);
                intent.putExtra("itemname", myList.get(position).getProduct_name());
                intent.putExtra("itemprice", myList.get(position).getPrice());
                intent.putExtra("itemimg", myList.get(position).getImage());
                intent.putExtra("itemD", myList.get(position).getDetails());
                context.startActivity(intent);
            }
        });

        mViewHolder.favorite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Constants objects = new Constants();
                int check = query.searchFavorite(name);

                if (check==0) {
                    mViewHolder.favorite.setBackgroundResource(R.drawable.favorite_full);
                    objects.ItemName = name;
                    query.insertInFavorite(objects);
                    Toast.makeText(context, "item added to favorite", Toast.LENGTH_SHORT).show();
                }else {
                    mViewHolder.favorite.setBackgroundResource(R.drawable.favorite);
                    query.removeFavorite(name);
                    Toast.makeText(context, "Removed from favorite", Toast.LENGTH_SHORT).show();
                }
            }
        });

        return convertView;
    }

    @Override
    public int getItemViewType(int position) {
        return super.getItemViewType(position);
    }

    private class MyViewHolder {
        TextView tvItemName, tvItemPrice;
        RelativeLayout ivItem;
        Button detail;
        ImageView  favorite;
        NetworkImageView image;

    }

}