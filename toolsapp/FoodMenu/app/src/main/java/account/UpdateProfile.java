package account;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.parse.GetCallback;
import com.parse.ParseException;
import com.parse.ParseObject;
import com.parse.ParseQuery;

import bluehorntech.com.foodmenu.R;
import detailProducts.CheckOut;

/**
 * Created by BuAli_bluehorn on 25-Jun-15.
 */
public class UpdateProfile extends Activity {
    EditText userName, userPhoneNumber, userAddress;
    Button update, cancel;
    CheckOut checkOut = new CheckOut();
    String id, name, address, phone, flag;
    String Name, Address, Phone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.update_profile);

        userName =    (EditText)findViewById(R.id.idEtName);
        userPhoneNumber = (EditText)findViewById(R.id.idEtPhone);
        userAddress =     (EditText)findViewById(R.id.idEtAddress);
        update =      (Button)findViewById(R.id.idbtnUpdate);
        cancel =      (Button)findViewById(R.id.idbtnCancel);

        Intent i = getIntent();
        flag = i.getExtras().getString("flag", "");
        id = i.getExtras().getString("textId", "");
        name = i.getExtras().getString("textName","");
        address = i.getExtras().getString("textAddress", "");
        phone = i.getExtras().getString("textPhone", "");

        userName.setText(name);
        userAddress.setText(address);
        userPhoneNumber.setText(phone);

        update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (flag.equalsIgnoreCase("check_out")) {
                    Update();
                    Intent i = new Intent(getApplicationContext(), CheckOut.class);
                    i.putExtra("textName", userName.getText().toString());
                    i.putExtra("textAddress", userAddress.getText().toString());
                    i.putExtra("textPhone", userPhoneNumber.getText().toString());
                    startActivity(i);
                    UpdateProfile.this.finish();
                } else if (flag.equalsIgnoreCase("update")) {
                    Update();
                    UpdateProfile.this.finish();
                    Toast.makeText(getApplicationContext(), "User detail has been updated", Toast.LENGTH_SHORT).show();
                }
            }
        });
        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                UpdateProfile.this.finish();
            }
        });
    }
    public void Update(){
        Name = userName.getText().toString();
        Address = userAddress.getText().toString();
        Phone = userPhoneNumber.getText().toString();

        ParseQuery<ParseObject> query = ParseQuery.getQuery("_User");
        query.getInBackground(id, new GetCallback<ParseObject>() {
            public void done(ParseObject gameScore, ParseException e) {
                if (e == null) {
                    // Now let's update it with some new data. In this case, only cheatMode and score
                    // will get sent to the Parse Cloud. playerName hasn't changed.
                    gameScore.put("name", Name);
                    gameScore.put("address", Address);
                    gameScore.put("phone", Phone);

                    gameScore.saveInBackground();
                }

            }
        });
    }
}
