package detailProducts;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.parse.ParseObject;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import DB.DbQuery;
import account.UpdateProfile;
import adaptor.Constants;
import bluehorntech.com.foodmenu.R;
import universal.Utils;

/**
 * Created by BuAli_bluehorn on 11-Jul-15.
 */
public class CheckOut extends Activity {
    LinearLayout editPersonalData;
    TextView userName, userPhone, userEmail, userAddress, totalCost, totalPrice;
    ArrayList<Constants> myList = new ArrayList<Constants>();
    Button order;
    Activity activity;
    Context context;
    String itemName,image;
    int quantity;
    double totalPrice_dble;
    String user_name1,user_phone,result_email,result_address,user_id;
    String main_str,sub_str;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.checkout);
        context = getApplicationContext();
        Init();


        user_name1 = Utils.getPreferences("user_name1", context);
        user_phone = Utils.getPreferences("user_phone", context);
        result_email = Utils.getPreferences("result_email", context);
        result_address = Utils.getPreferences("result_address", context);
        user_id = Utils.getPreferences("user_id", context);
        main_str="Hello, \nI would like to order a selected food" +
                "\n\nPlease let us know payment methods and availability of this Food" +
                "\nThank you, \n " ;

        sub_str="\nName: " + user_name1 + "\nAddress: " + result_address +"\nPhone: " + user_phone + "\nEmail: " + result_email;

//        main_str="Hello, \nI would like to order a selected food" +
//                "\n\nPlease let us know payment methods and availability of this Food" +
//                "\nThank you, \nName: " + user_name1 + "\nAddress: " + result_address +"\nPhone: " + user_phone + "\nEmail: " + result_email;
//

//        ShowData();
        updatedValue();

//
//        editPersonalData.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                Intent intent = new Intent(getApplicationContext(), UpdateProfile.class);
//                intent.putExtra("flag", "check_out");
//                intent.putExtra("textName", userName.getText().toString());
//                intent.putExtra("textPhone", userPhone.getText().toString());
//                intent.putExtra("textAddress", userAddress.getText().toString());
//                startActivity(intent);
//            }
//        });
        order.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                String email = Utils.getPreferences("email", getApplicationContext());
//                String name = Utils.getPreferences("name", getApplicationContext());
//                String address = Utils.getPreferences("address", getApplicationContext());

                DbQuery query = new DbQuery(getApplicationContext());
                myList = query.getAllObjects();
                Constants obj = new Constants();
                for (int i = 0; i < myList.size(); i++) {
                    // Create a new object for each list item
                    obj.setItemName(myList.get(i).getItemName());
                    obj.setItemPrice(myList.get(i).getItemPrice());
                    obj.setImgResId(myList.get(i).getImgResId());
                    obj.setCounter(myList.get(i).getCounter());
                    // Add this object into the ArrayList myList
//                    fragment2Cart.myList.add(obj);
//                    query.insertInOrder(obj);

                }

//                Uri uri = Uri.parse("mailto:" + "support@bluehorntech.co.uk");
                query.clearDatabase();
                updateHistoryVolley();
//                Toast.makeText(context, "Please Set email to admin side for ordering the item", Toast.LENGTH_LONG).show();
                Uri uri = Uri.parse("mailto:" + "support@bluehorntech.co.uk");
                Intent it = new Intent(Intent.ACTION_SENDTO, uri);
                it.putExtra(Intent.EXTRA_SUBJECT, "Order request for: Online Food");
                it.putExtra(Intent.EXTRA_TEXT, main_str+sub_str);
                      startActivity(it);
                CheckOut.this.finish();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
//        updatedValue();
    }

    public void InsertInParseHistory() {

        for (int i = 0; i < myList.size(); i++) {

            String itemName = myList.get(i).getItemName();
            String image = myList.get(i).getImgResId();
            String price = myList.get(i).getItemPrice();
            int quantity = myList.get(i).getCounter();
            double priceItem = Double.valueOf(price);
            totalPrice_dble = priceItem * quantity;


        }
    }

    public void updatedValue() {
//        Intent i = getIntent();
//        String txt = i.getExtras().getString("textName", "");
//        String uPhone = i.getExtras().getString("textPhone", "");
//        String uAddress = i.getExtras().getString("textAddress", "");
        String tCost = Utils.getPreferences("total_cost", getApplicationContext());

        userName.setText(user_name1);
        userPhone.setText(user_phone);
        userAddress.setText(result_address);
        userEmail.setText(result_email);
        totalCost.setText(tCost);
        totalPrice.setText("Total Price: " + tCost + "");
    }

    private void Init() {
        userName = (TextView) findViewById(R.id.idTvName);
        userPhone = (TextView) findViewById(R.id.idTvPhone);
        userEmail = (TextView) findViewById(R.id.idTvEmail);
        userAddress = (TextView) findViewById(R.id.idTvAddress);
        editPersonalData = (LinearLayout) findViewById(R.id.layoutEditPersonal);
        order = (Button) findViewById(R.id.idBtnOrder);
        totalCost = (TextView) findViewById(R.id.idTotalCost);
        totalPrice = (TextView) findViewById(R.id.idTotalPrice);
    }
    private void updateHistoryVolley() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < myList.size(); i++) {

             itemName = myList.get(i).getItemName();
             image = myList.get(i).getImgResId();
            String price = myList.get(i).getItemPrice();
             quantity = myList.get(i).getCounter();
            double priceItem = Double.valueOf(price);
             totalPrice_dble = priceItem * quantity;


            sb.delete( 0, sb.length() );
            sb.append( "Item: "+itemName );
            sb.append( ", Quantity "+quantity );
            sb.append( ", Price "+ totalPrice_dble);

            String    a = sb.toString();
            main_str=   main_str+a+"\n";


            StringRequest stringRequest = new StringRequest(Request.Method.POST, Utils.REGISTER_URL,
                    new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            String result = response.toString();
                            JSONObject jsonObject = null;


                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            Toast.makeText(context, error.toString(), Toast.LENGTH_LONG).show();
                        }
                    })


            {
                @Override
                protected Map<String, String> getParams() {
                    Map<String, String> params = new HashMap<String, String>();


                    params.put("user_id", user_id);
                    params.put("product_name", itemName);
                    params.put("image", image);
                    params.put("quantity", "" + quantity);
                    params.put("price", "" + totalPrice_dble);
                    params.put("history", "true");




                    return params;
                }

            };

            RequestQueue requestQueue = Volley.newRequestQueue(context);
            requestQueue.add(stringRequest);
        }
    }
    public class ScratchPad {

        String a;

        public void main(String[] args) throws Exception {
            long time = System.currentTimeMillis();
            StringBuilder sb = new StringBuilder();
            for( int i = 0; i < 10000000; i++ ) {
                sb.delete( 0, sb.length() );
                sb.append( "someString" );
                sb.append( "someString2" );
                sb.append( "someStrin4g" );
                sb.append( "someStr5ing" );
                sb.append( "someSt7ring" );
                a = sb.toString();
            }
            System.out.println( System.currentTimeMillis()-time );
            time = System.currentTimeMillis();
            for( int i = 0; i < 10000000; i++ ) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append( "someString" );
                sb2.append( "someString2" );
                sb2.append( "someStrin4g" );
                sb2.append( "someStr5ing" );
                sb2.append( "someSt7ring" );
                a = sb2.toString();
            }
            System.out.println( System.currentTimeMillis()-time );
        }
    }
}