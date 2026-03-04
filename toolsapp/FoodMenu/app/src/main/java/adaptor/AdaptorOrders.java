package adaptor;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.android.volley.toolbox.NetworkImageView;

import java.util.ArrayList;

import bluehorntech.com.foodmenu.R;
import universal.AppController;
import universal.ImageLoader;
import universal.Utils;

/**
 * Created by BuAli_bluehorn on 09-Jul-15.
 */
public class AdaptorOrders extends BaseAdapter {

    ArrayList<Constants> myList = new ArrayList<Constants>();
    LayoutInflater inflater;
    Context context;
    private com.android.volley.toolbox.ImageLoader imageLoader;


    public AdaptorOrders(Context context, ArrayList<Constants> myList) {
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
            convertView = inflater.inflate(R.layout.adaptor_orders, parent, false);
            mViewHolder = new MyViewHolder();
            mViewHolder.tvOrderName =   (TextView)   convertView.findViewById(R.id.idOrderName);
            mViewHolder.tvOrderPrice =  (TextView)   convertView.findViewById(R.id.idOrderPrice);
            mViewHolder.tvQuantity =    (TextView)   convertView.findViewById(R.id.idtvQuantity);
            mViewHolder.imgOrder =      (NetworkImageView)  convertView.findViewById(R.id.idImageOrder);
//            mViewHolder.tvDate =        (TextView)   convertView.findViewById(R.id.idTvDate);

            convertView.setTag(mViewHolder);
        }
        else {
            mViewHolder = (MyViewHolder) convertView.getTag();
        }
            String name = myList.get(position).getProduct_name();
            String url_image = myList.get(position).getImage();
            String price = myList.get(position).getPrice();
            String counterItem = myList.get(position).getQuantity();


            mViewHolder.tvOrderName.setText(name);
            mViewHolder.tvOrderPrice.setText(price);
            mViewHolder.tvQuantity.setText(counterItem);
        imageLoader = AppController.getInstance().getImageLoader();


//        String url_image = Utils.ProductImageUrl + image;
        mViewHolder.imgOrder.setImageUrl(url_image, imageLoader);

//            mViewHolder.imgOrder.setBackgroundResource(img);
        return convertView;
    }
    private class MyViewHolder {
        TextView tvOrderName, tvOrderPrice, tvQuantity, tvDate;
        NetworkImageView imgOrder;

    }
}