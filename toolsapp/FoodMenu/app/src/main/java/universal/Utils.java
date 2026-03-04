package universal;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.preference.PreferenceManager;

import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;

import adaptor.Constants;

/**
 * Created by BuAli_bluehorn on 08-Aug-15.
 */
public class Utils {

    public static final String REGISTER_URL = "http://takeawaymobileapplication.uk/clients/apis/foodmanu/api.php";
    public static final String CategoryUrl = REGISTER_URL+"?category";
    public static final String BackImageUrl = "http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/back_images/";
    public static final String LogoImageUrl = "http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/logo_images/";
    public static final String ProductImageUrl ="http://takeawaymobileapplication.uk/clients/apis/foodmanu/uploads/product_images/";
    public static ArrayList<Constants> Category=new ArrayList<Constants>();
    public static ArrayList<Constants> Products = new ArrayList<Constants>();
    public static ArrayList<Constants> History = new ArrayList<Constants>();

    public static void CopyStream(InputStream is, OutputStream os)
    {
        final int buffer_size=1024;
        try
        {
            byte[] bytes=new byte[buffer_size];
            for(;;)
            {
                int count=is.read(bytes, 0, buffer_size);
                if(count==-1)
                    break;
                os.write(bytes, 0, count);
            }
        }
        catch(Exception ex){}
    }
    public static String getPreferences(String key, Context context) {
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        String userName = sharedPreferences.getString(key, "");
        return userName;
    }

    public static boolean savePreferences(String key, String value,
                                          Context context) {
        SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(key, value);
        editor.commit();
        return true;
    }
    public static   boolean WifiEnable(Context context){
        boolean mWifiEnable = false; // Assume disabled
        ConnectivityManager connManager = (ConnectivityManager)context.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo mWifi = connManager
                .getNetworkInfo(ConnectivityManager.TYPE_WIFI);
        if (mWifi.isConnected()){
            mWifiEnable = true;
            return true;
        }
        return false;
    }
    public static boolean isMobileDataEnable(Context context) {
        boolean mobileDataEnabled = false; // Assume disabled
        ConnectivityManager cm = (ConnectivityManager) context
                .getSystemService(Context.CONNECTIVITY_SERVICE);
        try {
            Class cmClass = Class.forName(cm.getClass().getName());
            Method method = cmClass.getDeclaredMethod("getMobileDataEnabled");
            method.setAccessible(true); // Make the method callable
            // get the setting for "mobile data"
            mobileDataEnabled = (Boolean) method.invoke(cm);
        } catch (Exception e) {
            // Some problem accessible private API and do whatever error
            // handling you want here
        }
        return mobileDataEnabled;
    }

}
