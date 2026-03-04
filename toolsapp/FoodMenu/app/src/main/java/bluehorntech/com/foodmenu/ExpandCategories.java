package bluehorntech.com.foodmenu;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.widget.ListView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.parse.FindCallback;
import com.parse.ParseException;
import com.parse.ParseFile;
import com.parse.ParseObject;
import com.parse.ParseQuery;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import adaptor.AdaptorCategories;
import adaptor.AdaptorExpandCategories;
import adaptor.Constants;
import universal.Utils;

/**
 * Created by BuAli_bluehorn on 25-Jun-15.
 */
public class ExpandCategories extends Activity {

    ListView lvDetail;
    Context context = ExpandCategories.this;
    ArrayList<Constants> myList = new ArrayList<Constants>();
    AdaptorExpandCategories adaptorExpandCategories;
String categoryId;
    String catId = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.listview_expandcategories);

        Bundle extras = getIntent().getExtras();
        categoryId = extras.getString("object_id");
        catId = Utils.getPreferences("id", context);
        if (!catId.equalsIgnoreCase(categoryId)){
            Utils.Products.clear();
        }
        productsVolley();
        lvDetail = (ListView) findViewById(R.id.lvCustomListExpandCategories);
        if (Utils.Products.isEmpty()){
//            DataFromParse();
            Utils.savePreferences("id", categoryId, context);
        }else{
            adaptorExpandCategories=new AdaptorExpandCategories(context, Utils.Products);
            lvDetail.setAdapter(adaptorExpandCategories);
        }
    }

    public void DataFromParse(){
        ParseQuery<ParseObject> query = ParseQuery.getQuery("Products");
        query.whereEqualTo("category_id", categoryId);
        query.findInBackground(new FindCallback<ParseObject>() {
            public void done(List<ParseObject> categoryList, ParseException e) {
                if (e == null) {
                    for (int i=0;i<categoryList.size();i++){
                        String objId=categoryList.get(i).getObjectId();
                        String name = categoryList.get(i).getString("product_name");
                        String detail = categoryList.get(i).getString("detail");
                        String price = categoryList.get(i).getString("price");

                        ParseFile imageB = categoryList.get(i).getParseFile("image");
                        String imageUrl="";
                        if (imageB != null) {
                            imageUrl = imageB.getUrl();
                        }



                        Constants cOb=new Constants(objId, name, detail, price, imageUrl);
                        Utils.Products.add(cOb);
                        adaptorExpandCategories=new AdaptorExpandCategories(context, Utils.Products);
                        lvDetail.setAdapter(adaptorExpandCategories);
                    }
                } else {
                    Log.d("score", "Error: " + e.getMessage());
                }
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        adaptorExpandCategories=new AdaptorExpandCategories(context, Utils.Products);
        lvDetail.setAdapter(adaptorExpandCategories);
        adaptorExpandCategories.notifyDataSetChanged();
    }
    private void productsVolley() {


        StringRequest stringRequest = new StringRequest(Request.Method.POST, Utils.REGISTER_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        String result = response.toString();
//                        JSONObject object = null;
//                        try {
//                       object=new JSONObject(result);
//                        } catch (JSONException e) {
//                            e.printStackTrace();
//                        }
//                        JSONObject jb1 = jb.getJSONObject("response");

                        try {
                            JSONObject     object=new JSONObject(result);
                            JSONArray JA = object.getJSONArray("Data");

                            Utils.Products.clear();

                            try {
                                for (int i = 0; i < JA.length(); i++) {
                                    JSONObject secondobj = JA.getJSONObject(i);
                                    String id = secondobj.getString("id");
                                    String product_name = secondobj.getString("product_name");
                                    String category_id = secondobj.getString("category_id");
                                    String price = secondobj.getString("price");
                                    String details = secondobj.getString("details");
                                    String image = secondobj.getString("image");


                                    Constants ob = new Constants(id,product_name,category_id,price,details,image);
                                    Utils.Products.add(ob);
                                    adaptorExpandCategories=new AdaptorExpandCategories(context, Utils.Products);
                                    lvDetail.setAdapter(adaptorExpandCategories);
                                    adaptorExpandCategories.notifyDataSetChanged();




                                }
                            } catch (JSONException | IndexOutOfBoundsException e) {
                                e.printStackTrace();
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }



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




                params.put("category_id", categoryId);
                params.put("products", "true");

                return params;
            }

        };

        RequestQueue requestQueue = Volley.newRequestQueue(context);
        requestQueue.add(stringRequest);
    }
}