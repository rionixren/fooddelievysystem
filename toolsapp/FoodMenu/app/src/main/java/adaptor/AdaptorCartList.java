package adaptor;

import android.content.Context;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import com.android.volley.toolbox.NetworkImageView;

import java.util.ArrayList;

import DB.DbQuery;
import bluehorntech.com.foodmenu.Fragment2Cart;
import bluehorntech.com.foodmenu.R;
import detailProducts.Details;
import universal.AppController;
import universal.ImageLoader;
import universal.Utils;

/**
 * Created by BuAli_bluehorn on 01-Jul-15.
 */
public class AdaptorCartList extends BaseAdapter {

    ArrayList<Constants> myList = new ArrayList<Constants>();
    LayoutInflater inflater;
    Context context;
    private com.android.volley.toolbox.ImageLoader imageLoader;


    public AdaptorCartList(Context context, ArrayList<Constants> myList) {
        this.myList = myList;
        this.context = context;
//        inflater = LayoutInflater.from(context);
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
        inflater = (LayoutInflater) context
                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.adaptor_cart_list, parent, false);
            mViewHolder = new MyViewHolder();
            mViewHolder.tvItemName = (TextView) convertView.findViewById(R.id.idOrderItemName);
            mViewHolder.tvItemPrice = (TextView) convertView.findViewById(R.id.idOrderItemPrice);
            mViewHolder.tvCounter = (TextView) convertView.findViewById(R.id.idtvCounter);
            mViewHolder.ivItem = (NetworkImageView) convertView.findViewById(R.id.idImageOrdreItem);
            mViewHolder.increase = (ImageButton) convertView.findViewById(R.id.idbtnIncrease);
            mViewHolder.decrease = (ImageButton) convertView.findViewById(R.id.idbtnDecrease);

            convertView.setTag(mViewHolder);
        } else {
            mViewHolder = (MyViewHolder) convertView.getTag();
        }
        final String name = myList.get(position).getItemName();
        final String price = myList.get(position).getItemPrice();
//        int image = myList.get(position).getImgResId();
        double priceItem=Double.valueOf(price);
        int counterItem=myList.get(position).getCounter();

        double total=priceItem*counterItem;

        mViewHolder.tvItemName.setText(name);
        mViewHolder.tvItemPrice.setText(""+String.format("%.2f", total));
        mViewHolder.tvCounter.setText(""+counterItem);
        String img = myList.get(position).getImgResId();
        imageLoader = AppController.getInstance().getImageLoader();


        String url_image = Utils.ProductImageUrl + img;
        mViewHolder.ivItem.setImageUrl(img, imageLoader);
//        imageLoader.DisplayImage(img, mViewHolder.ivItem);
//        mViewHolder.ivItem.setBackgroundResource(img);

        final Constants object = new Constants();
        final Details burgerFries = new Details();
        final DbQuery query = new DbQuery(context);

        mViewHolder.increase.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int check = query.search(name);
                check = check+1;
                myList.get(position).setCounter(check);
                query.update(name, check );
                notifyDataSetChanged();
                mViewHolder.tvCounter.setText(""+myList.get(position).getCounter());
                Fragment2Cart.TotalPrice();
                Fragment2Cart.TotalItems();

            }
        });
        mViewHolder.decrease.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
            int pos=position;
                int check = query.search(name);
                if(check!=1) {
                    check = check - 1;
                    myList.get(position).setCounter(check);
                    query.update(name, check);
                    notifyDataSetChanged();
                    mViewHolder.tvCounter.setText("" + myList.get(position).getCounter());
                    Fragment2Cart.TotalPrice();
                    Fragment2Cart.TotalItems();
                }else {
                    query.remove(name);
                    myList.remove(pos);
                    notifyDataSetChanged();
                    Fragment2Cart.TotalPrice();
                    Fragment2Cart.TotalItems();
                }
            }
        });
        return convertView;
    }
    private class MyViewHolder {
        TextView tvItemName, tvItemPrice, tvCounter;
        ImageButton increase, decrease;
        NetworkImageView ivItem;
    }
}