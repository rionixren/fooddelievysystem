package bluehorntech.com.foodmenu;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.parse.FindCallback;
import com.parse.ParseException;
import com.parse.ParseFile;
import com.parse.ParseObject;
import com.parse.ParseQuery;

import java.util.List;

import adaptor.AdaptorCategories;
import adaptor.Constants;
import universal.Utils;


public class MainActivity extends Activity {
    Button btnGo;
    AdaptorCategories adaptorCategories;
Context context;
    EditText et_postal_code;
    private boolean wifi,mobileDataEnabled=false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        context = getApplicationContext();
        wifi= Utils.WifiEnable(context);
        mobileDataEnabled= Utils.isMobileDataEnable(context);
        if(!wifi || !mobileDataEnabled  ){
            AlertDialog.Builder alert = new AlertDialog.Builder(
                    context);
            alert.setMessage("You have no internet connection");
            alert.setPositiveButton("YES", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {

                }
            });
//            alert.setNegativeButton("NO", new DialogInterface.OnClickListener() {
//                @Override
//                public void onClick(DialogInterface dialog, int which) {
//                    dialog.dismiss();
//                }
//            });
//            alert.show();

        }
//        adaptorCategories = new AdaptorCategories(context, Utils.Category);
        et_postal_code=(EditText)findViewById(R.id.et_postal_code);
        btnGo = (Button)findViewById(R.id.button);
        btnGo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String postal_code=et_postal_code.getText().toString();
                if(TextUtils.isEmpty(postal_code)){
                    Toast.makeText(MainActivity.this, "Please first enter your postal code ", Toast.LENGTH_SHORT).show();
                    
                }else{
                    Intent intent = new Intent(MainActivity.this, MainActivityTab.class);
                    startActivity(intent);
                    Utils.Category.clear();
                    Toast.makeText(MainActivity.this, "Welcome To Food Menu", Toast.LENGTH_SHORT).show();
                }
//                DataFromParse();

            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
    private void DataFromParse(){
        ParseQuery<ParseObject> query = ParseQuery.getQuery("category");
        query.findInBackground(new FindCallback<ParseObject>() {
            public void done(List<ParseObject> categoryList, ParseException e) {
                if (e == null) {
                    for (int i=0;i<categoryList.size();i++){
                        String objId=categoryList.get(i).getObjectId();
                        ParseFile imageB = categoryList.get(i).getParseFile("back_image");
                        String imageUrl="";
                        if (imageB != null) {
                            imageUrl = imageB.getUrl();
                        }

                        ParseFile imageL = categoryList.get(i).getParseFile("logo_image");
                        String imageUrl2 = "";
                        if (imageL !=null){
                            imageUrl2 = imageL.getUrl();
                        }


                        Constants cOb=new Constants(objId, imageUrl, imageUrl2);
                        Utils.Category.add(cOb);
//                        adaptorCategories=new AdaptorCategories(context, Utils.Category);
//                        list.setAdapter(adaptorCategories);
                    }
                } else {
                    Log.d("score", "Error: " + e.getMessage());
                }
            }
        });
    }
}
