package bluehorntech.com.foodmenu;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

import universal.Utils;

/**
 * Created by BuAli_bluehorn on 01-Sep-15.
 */
public class RegisterActivity extends Activity {
    EditText name, address, phone, userName, email, password;
    Button register;
    Context context;
    String nameU, addressU, phoneU, userNameU, emailU, passwordU;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register_activity);
        InitializeView();
        context = getApplicationContext();
        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                nameU = name.getText().toString();
                addressU = address.getText().toString();
                phoneU = phone.getText().toString();
                userNameU = userName.getText().toString();
                emailU = email.getText().toString();
                passwordU = password.getText().toString();
                if (!nameU.isEmpty() && !addressU.isEmpty() && !emailU.isEmpty() && !passwordU.isEmpty()) {
                    loginVolley();
//                    new AsyncCallWS2().execute();

                } else {
                    Toast.makeText(context, "Fill all fields first", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    public void InitializeView() {
        name = (EditText) findViewById(R.id.idNamePerson);
        address = (EditText) findViewById(R.id.idAddressPerson);
        phone = (EditText) findViewById(R.id.idPhone);
        userName = (EditText) findViewById(R.id.idNameR);
        email = (EditText) findViewById(R.id.idEditEmailR);
        password = (EditText) findViewById(R.id.idEditPassR);
        register = (Button) findViewById(R.id.idBtnRegister);
    }

    private void loginVolley() {


        StringRequest stringRequest = new StringRequest(Request.Method.POST, Utils.REGISTER_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        String result = response.toString();
                        Intent intent=new Intent(RegisterActivity.this,MainActivityTab.class);
                        Utils.savePreferences("login","true",context);
                        startActivity(intent);

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(RegisterActivity.this, error.toString(), Toast.LENGTH_LONG).show();
                    }
                })


        {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();


                params.put("name", nameU);
                params.put("email", emailU);
                params.put("password", passwordU);
                params.put("address", addressU);
                params.put("phone", phoneU);
                params.put("signup", "true");

                return params;
            }

        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }


}
