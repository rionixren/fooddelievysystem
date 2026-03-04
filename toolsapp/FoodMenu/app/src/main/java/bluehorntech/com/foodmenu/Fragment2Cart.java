package bluehorntech.com.foodmenu;


import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.parse.FindCallback;
import com.parse.ParseException;
import com.parse.ParseObject;
import com.parse.ParseQuery;

import java.util.ArrayList;

import DB.DbQuery;
import adaptor.AdaptorCartList;
import adaptor.Constants;
import detailProducts.CheckOut;
import universal.Utils;

public class Fragment2Cart extends Fragment {
    ArrayList<Constants> List;
    String Item_name, Item_price;
    int Item_img;
    static TextView totalP, totalI;
    Button checkOut;
    ListView lvDetail;
    Context context;
    static double totalPrice;
    static double totalItems;
    public static ArrayList<Constants> myList = new ArrayList<Constants>();
    ProgressDialog dialog;
    AdaptorCartList adaptorCartList;
    String login;


    @Override
    public View onCreateView(LayoutInflater inflater, final ViewGroup container,
                             Bundle savedInstanceState) {
        context = getActivity();
        dialog = new ProgressDialog(context);

        View rootView = inflater.inflate(R.layout.order_list, container, false);


        checkOut = (Button) rootView.findViewById(R.id.button4);
        lvDetail = (ListView) rootView.findViewById(R.id.listView);
        totalP = (TextView) rootView.findViewById(R.id.tvtotalamount);
        totalI = (TextView) rootView.findViewById(R.id.tvTotalQuantity);

        context = getActivity();
        DbQuery query = new DbQuery(getActivity());
        myList = query.getAllObjects();
         login = Utils.getPreferences("login", context);
        if(myList.size()==0){
            AlertDialog.Builder alert = new AlertDialog.Builder(
                    Fragment2Cart.this.getActivity());
            alert.setMessage("Your Cart List Is Empty");
            alert.setPositiveButton("Home", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {

                Intent intent=new Intent(context,MainActivity.class);
                    startActivity(intent);
                }
            });
            alert.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.dismiss();
                }
            });
            alert.show();
        }


            checkOut.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if(myList.size() ==0){
                        Toast.makeText(context, "Please First add items to cart List ", Toast.LENGTH_SHORT).show();

                    }
              else if(login.equalsIgnoreCase("true") && !(myList.size() ==0)){
                   Intent intent=new Intent(getActivity(),CheckOut.class);
                   startActivity(intent);

               }else {
                   Toast.makeText(context, "Please Login First", Toast.LENGTH_SHORT).show();
               }





                    }

            });
        adaptorCartList = new AdaptorCartList(context, myList);
        lvDetail.setAdapter(adaptorCartList);
        TotalPrice();

        TotalItems();
        Utils.savePreferences("total_cost",""+totalPrice,context);
        return rootView;
    }

    public static void TotalItems(){
        totalItems = 0;
        for (int j= 0; j < myList.size(); j++){
            int counter = myList.get(j).getCounter();
            totalItems = totalItems+counter;
        }
        totalI.setText(""+totalItems);
    }

    public static void TotalPrice() {
        totalPrice = 0;
        for (int i = 0; i < myList.size(); i++) {
            String itemPrice = myList.get(i).getItemPrice();
            int counter = myList.get(i).getCounter();
            double priceInD = Double.valueOf(itemPrice);

            double total1 = counter * priceInD;
            totalPrice = totalPrice + total1;


        }


        totalP.setText("$" + String.format("%.2f", totalPrice));
    }

    private void getDataInList() {
        Constants ld = new Constants();
        myList.add(ld);
    }

    @Override
    public void onResume() {
        super.onResume();
        if (myList.size()==0){
            adaptorCartList.notifyDataSetChanged();
            lvDetail.setAdapter(adaptorCartList);
        }
    }
}
