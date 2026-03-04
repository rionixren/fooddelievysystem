package bluehorntech.com.foodmenu;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonObjectRequest;
import com.parse.FindCallback;
import com.parse.ParseException;
import com.parse.ParseFile;
import com.parse.ParseObject;
import com.parse.ParseQuery;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import DB.DataBaseFoodMenu;
import adaptor.AdaptorCategories;
import adaptor.Constants;
import universal.AppController;
import universal.Utils;

public class Fragment1Category extends Fragment {
	ListView list;
	AdaptorCategories adaptorCategories;
	Context context;
	DataBaseFoodMenu db;
	private boolean wifi,mobileDataEnabled=false;



	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
							 Bundle savedInstanceState) {
		View rootView = inflater.inflate(R.layout.tab2_view, container, false);
		context = getActivity();
		list = (ListView)rootView.findViewById(R.id.idlistviewCategories);
		 db=new DataBaseFoodMenu(context);
		wifi= Utils.WifiEnable(context);
		mobileDataEnabled= Utils.isMobileDataEnable(context);
		if(wifi || mobileDataEnabled  ){
			makeJsonObjforCategory();
		}else {
				db.deleteAllStatus();
			ArrayList<Constants> myList = new ArrayList<Constants>();
			Utils.Category.clear();
			myList = db.getAllObjects();
			for (int i = 0; i < myList.size(); i++) {
				String name,image,cat_id,image_logo;
				cat_id = myList.get(i).getCategory_id();
				name = myList.get(i).getName();
				image = myList.get(i).getBack_image();
				image_logo = myList.get(i).getLogo_image();
				Constants ob=new Constants(cat_id,name,image,image_logo);
//				ArrayList<Constants> list = new ArrayList<Constants>();
				Utils.Category.add(ob);
				adaptorCategories=new AdaptorCategories(context, Utils.Category);
				list.setAdapter(adaptorCategories);
				adaptorCategories.notifyDataSetChanged();

				adaptorCategories.notifyDataSetChanged();
			}

		}

		list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
			@Override
			public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
				String objectId = Utils.Category.get(i).getCategory_id();

				Intent intent = new Intent(getActivity(), ExpandCategories.class);
				intent.putExtra("object_id", objectId);
				startActivity(intent);
			}
		});
		return rootView;
	}
	private void makeJsonObjforCategory() {

		String url = Utils.CategoryUrl;


		JsonObjectRequest jsonobject = new JsonObjectRequest(Request.Method.GET,
				url, null,
				new Response.Listener<JSONObject>() {
					@Override
					public void onResponse(JSONObject response) {
						Log.d("Volley Response", response.toString());

						try {
							JSONArray JA = response.getJSONArray("Data");

							Utils.Category.clear();

							try {
								for (int i = 0; i < JA.length(); i++) {
									JSONObject secondobj = JA.getJSONObject(i);
									String category_id = secondobj.getString("id");
									String name = secondobj.getString("name");
									String back_image = secondobj.getString("back_image");
									String logo_image = secondobj.getString("logo_image");

									Constants vehicleOb = new Constants(category_id,name,back_image,logo_image);
									Utils.Category.add(vehicleOb);


									db.insertInLoginDetails(vehicleOb);
									adaptorCategories=new AdaptorCategories(context, Utils.Category);
									list.setAdapter(adaptorCategories);
									adaptorCategories.notifyDataSetChanged();

								}
							} catch (JSONException | IndexOutOfBoundsException e) {
								e.printStackTrace();
							}

						} catch (JSONException e) {
							e.printStackTrace();
						}


					}
				}, new Response.ErrorListener() {

			@Override
			public void onErrorResponse(VolleyError error) {
				VolleyLog.d("Volley Error", "Error: " + error.getMessage());
			}
		}) {


		};

		// Adding request to request queue

		AppController.getInstance().addToRequestQueue(jsonobject);
	}

}
