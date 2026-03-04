package bluehorntech.com.foodmenu;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.parse.ParseObject;
import com.parse.ParseQuery;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import DB.DbQuery;
import adaptor.AdaptorExpandCategories;
import adaptor.AdaptorOrders;
import adaptor.Constants;
import universal.Utils;

/**
 * Created by BuAli_bluehorn on 24-Jun-15.
 */
public class Fragment4Orders extends Fragment {
    ArrayList<Constants> List;
    String Item_name, Item_price, user_id,login;
    int Item_img;

    ListView lvDetail;
    Context context;
    static ArrayList<Constants> myList = new ArrayList<Constants>();
    AdaptorOrders adaptorOrders;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
// TODO Auto-generated method stub
        View v = LayoutInflater.from(getActivity()).inflate(R.layout.tab4_view, null);
        context = getActivity();
         login=Utils.getPreferences("login" ,context);
        user_id = Utils.getPreferences("user_id", context);
        lvDetail = (ListView) v.findViewById(R.id.idListViewOrders);
//        Utils.History.clear();
//        if (!User_Id.isEmpty()){
//                DataFromParse();
//        }else {
//            Toast.makeText(context, "Please Login to see order history", Toast.LENGTH_LONG).show();
//        }
//
//
//        DbQuery query = new DbQuery(getActivity());
//        myList = query.getAllOrdersObjects();
//        myList = query.getAllOrdersObjects();
//
//        lvDetail.setAdapter(new AdaptorOrders(context, myList));
        return v;
    }
//    public void DataFromParse(){
//        ParseQuery<ParseObject> query = ParseQuery.getQuery("History");
//        query.whereEqualTo("user_id", User_Id);
//        query.findInBackground(new FindCallback<ParseObject>() {
//            public void done(java.util.List<ParseObject> categoryList, ParseException e) {
//                if (e == null) {
//                    for (int i = 0; i < categoryList.size(); i++) {
//                        String objId = categoryList.get(i).getObjectId();
//                        String itemName = categoryList.get(i).getString("name");
//                        String price = categoryList.get(i).getString("image");
//                        String image = categoryList.get(i).getString("price");
//                        String quantity = categoryList.get(i).getString("quantity");
//
//                        Constants cOb = new Constants(objId, itemName, price, image, quantity);
//                        Utils.History.add(cOb);
//                        adaptorOrders = new AdaptorOrders(context, Utils.History);
//                        lvDetail.setAdapter(adaptorOrders);
//                    }
//                } else {
//                    Log.d("score", "Error: " + e.getMessage());
//                }
//            }
//        });
//    }

    @Override
    public void onResume() {
        super.onResume();
//        Utils.History.clear();

        if (login.equalsIgnoreCase("true")){

            getOrdersHistoryVolley();
        }else {
            Toast.makeText(context, "Please Login to see order history", Toast.LENGTH_LONG).show();
        }
    }
    private void getOrdersHistoryVolley() {


        StringRequest stringRequest = new StringRequest(Request.Method.POST, Utils.REGISTER_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        String result = response.toString();
                        JSONObject jsonObject = null;
                        try {
                            JSONObject     object=new JSONObject(result);
                            JSONArray JA = object.getJSONArray("Data");

                            Utils.History.clear();

                            try {
                                for (int i = 0; i < JA.length(); i++) {
                                    JSONObject secondobj = JA.getJSONObject(i);
                                    String id = secondobj.getString("id");
                                    String user_id = secondobj.getString("user_id");
                                    String product_name = secondobj.getString("product_name");
                                    String quantity = secondobj.getString("quantity");
                                    String price = secondobj.getString("price");
                                    String image = secondobj.getString("image");


                                    Constants ob = new Constants(id,user_id,product_name,quantity,price,image,"");
                                    Utils.History.add(ob);

                                    lvDetail.setAdapter(new AdaptorOrders(context, Utils.History));
//                                    AdaptorOrders.notifyDataSetChanged();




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

                params.put("user_id", user_id);

                params.put("order_history", "true");

                return params;
            }

        };

        RequestQueue requestQueue = Volley.newRequestQueue(context);
        requestQueue.add(stringRequest);
    }
}
