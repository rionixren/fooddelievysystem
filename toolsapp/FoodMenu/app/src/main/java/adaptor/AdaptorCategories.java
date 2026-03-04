package adaptor;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;

import com.android.volley.toolbox.NetworkImageView;

import java.util.ArrayList;

import bluehorntech.com.foodmenu.R;
import universal.AppController;
import universal.ImageLoader;
import universal.Utils;

/**
 * Created by BuAli_bluehorn on 11-Jun-15.
 */
public class AdaptorCategories extends BaseAdapter {
    private com.android.volley.toolbox.ImageLoader imageLoader;
    ArrayList<Constants> myList = new ArrayList<Constants>();
    LayoutInflater inflater;
    Context context;
    public AdaptorCategories(Context context, ArrayList<Constants> myList) {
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
        MyViewHolder mViewHolder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.adaptor_catagories, parent, false);
            mViewHolder = new MyViewHolder();
            mViewHolder.backImage =(NetworkImageView)convertView.findViewById(R.id.idImageBack);
            mViewHolder.logoImage = (NetworkImageView)convertView.findViewById(R.id.idImageLogo);

            convertView.setTag(mViewHolder);
        } else {
            mViewHolder = (MyViewHolder) convertView.getTag();
        }
        final String bImage =myList.get(position).getBack_image();
        String lImage = myList.get(position).getLogo_image();
        imageLoader = AppController.getInstance().getImageLoader();

        String back_image_url = Utils.BackImageUrl + bImage;
        String logo_image_url = Utils.LogoImageUrl + lImage;
        mViewHolder.backImage.setImageUrl(back_image_url, imageLoader);
        mViewHolder.logoImage.setImageUrl(logo_image_url, imageLoader);

        return convertView;
    }

    @Override
    public int getItemViewType(int position) {
        return super.getItemViewType(position);

    }

    private class MyViewHolder {
        NetworkImageView backImage, logoImage;
    }
}