package bluehorntech.com.foodmenu;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentTabHost;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TabHost;
import android.widget.TextView;

/**
 * Created by BuAli_bluehorn on 20-Jun-15.
 */
public class MainActivityTab extends FragmentActivity {
    private FragmentTabHost mTabHost;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bottom_tabs);
        mTabHost = (FragmentTabHost) findViewById(android.R.id.tabhost);
        mTabHost.setup(this, getSupportFragmentManager(), R.id.realtabcontent);
//testing with custom view implementation to add icon
        TabHost.TabSpec spec = mTabHost.newTabSpec("tab" + 1);
        View tabIndicator =
                LayoutInflater.from(this).inflate(R.layout.tab1_icon, null, false);
        TextView title = (TextView) tabIndicator.findViewById(R.id.title);
        title.setText("Category");
        title.setTextSize(10);
        ImageView icon = (ImageView) tabIndicator.findViewById(R.id.icon);
        Drawable myIcon = getResources().getDrawable( R.drawable.image_info );
        icon.setImageDrawable(myIcon);
        icon.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        spec.setIndicator(tabIndicator);
        mTabHost.addTab(spec,
                Fragment1Category.class, null);

        TabHost.TabSpec spec1 = mTabHost.newTabSpec("tab" + 2);
        View tabIndicator1 =
                LayoutInflater.from(this).inflate(R.layout.tab2_icon, null, false);
        TextView title1 = (TextView) tabIndicator1.findViewById(R.id.title);
        title1.setText("Cart");
        title1.setTextSize(10);
        ImageView icon1 = (ImageView) tabIndicator1.findViewById(R.id.icon);
        Drawable myIcon1 = getResources().getDrawable( R.drawable.image_order );
        icon1.setImageDrawable(myIcon1);
        icon1.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        spec1.setIndicator(tabIndicator1);
        mTabHost.addTab(spec1 , Fragment2Cart.class, null);

        TabHost.TabSpec spec3 = mTabHost.newTabSpec("tab" + 3);
        View tabIndicator3 =
                LayoutInflater.from(this).inflate(R.layout.tab3_icon, null, false);
        TextView title3 = (TextView) tabIndicator3.findViewById(R.id.title);
        title3.setText("Account");
        title3.setTextSize(10);
        ImageView icon3 = (ImageView) tabIndicator3.findViewById(R.id.icon);
        Drawable myIcon3 = getResources().getDrawable( R.drawable.image_account );
        icon3.setImageDrawable(myIcon3);
        icon3.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        spec3.setIndicator(tabIndicator3);
        mTabHost.addTab(spec3 , Fragment3Account.class, null);

        TabHost.TabSpec spec4 = mTabHost.newTabSpec("tab" + 4);
        View tabIndicator4 =
                LayoutInflater.from(this).inflate(R.layout.tab4_icon, null, false);
        TextView title4 = (TextView) tabIndicator4.findViewById(R.id.title);
        title4.setText("Orders");
        title4.setTextSize(10);
        ImageView icon4 = (ImageView) tabIndicator4.findViewById(R.id.icon);
        Drawable myIcon4 = getResources().getDrawable( R.drawable.image_catering );
        icon4.setImageDrawable(myIcon4);
        icon4.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        spec4.setIndicator(tabIndicator4);
        mTabHost.addTab(spec4 , Fragment4Orders.class, null);

        TabHost.TabSpec spec5 = mTabHost.newTabSpec("tab" + 5);
        View tabIndicator5 =
                LayoutInflater.from(this).inflate(R.layout.tab5_icon, null, false);
        TextView title5 = (TextView) tabIndicator5.findViewById(R.id.title);
        title5.setText("Settings");
        title5.setTextSize(10);
        ImageView icon5 = (ImageView) tabIndicator5.findViewById(R.id.icon);
        Drawable myIcon5 = getResources().getDrawable( R.drawable.image_setting );
        icon5.setImageDrawable(myIcon5);
        icon5.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        spec5.setIndicator(tabIndicator5);
        mTabHost.addTab(spec5 , Fragment5Settings.class, null);
    }
}
