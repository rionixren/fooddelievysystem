package bluehorntech.com.foodmenu;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

import universal.GPSTracker;
import universal.Utils;

/**
 * Created by BuAli_bluehorn on 24-Jun-15.
 */
public class Fragment3Account extends Fragment {
    Context context;
    LinearLayout lay_btns, lay_update_profile, lay_change_password;
    Button btnprofile, btnUpdate, btnReset, signIn;
    EditText userName, password;
    TextView signUp;
    EditText idEtName, idEtPhone, idEtAddress;
    Button btn_update_profile, btn_cancel_profile;
    String name, phone, address;
    View v;
    String user_name1, user_id, user_phone, result_address;
    String FLAG = "";
    String login;
    String userId, Name, uAddress, uEmail;
    public  static  String uName;
    public  static  String uPassword;
    Activity activity;
    ProgressDialog dialog;
    Button btn_change_pass, idbtnCancel_pass;
    EditText et_old_pass, et_new_pass, et_new_pass_confirm;
    String str_old_pass, str_new_pass, str_new_pass_confirm,result_email;
    private boolean wifi,mobileDataEnabled=false;
    GPSTracker gps;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

// TODO Auto-generated method stub
        context = getActivity();
        gps = new GPSTracker(context);
        wifi= Utils.WifiEnable(context);
        mobileDataEnabled= Utils.isMobileDataEnable(context);
//        if(!wifi || !mobileDataEnabled  ){
//            wifi= Utils.WifiEnable(context);
//            mobileDataEnabled= Utils.isMobileDataEnable(context);
            if(!wifi && !mobileDataEnabled ){
                gps.showSettingsAlert();
//                AlertDialog.Builder alert = new AlertDialog.Builder(
//                        Fragment3Account.this.getActivity());
//                alert.setMessage("You have no internet connection");
//                alert.setPositiveButton("YES", new DialogInterface.OnClickListener() {
//                    @Override
//                    public void onClick(DialogInterface dialog, int which) {
//
//                    }
//                });
//            alert.setNegativeButton("NO", new DialogInterface.OnClickListener() {
//                @Override
//                public void onClick(DialogInterface dialog, int which) {
//                    dialog.dismiss();
//                }
//            });
//            alert.show();

//            }
        }
        dialog = new ProgressDialog(context);


        result_address = Utils.getPreferences("result_address", context);
        user_name1 = Utils.getPreferences("user_name1", context);
        user_id = Utils.getPreferences("user_id", context);
        user_phone = Utils.getPreferences("user_phone", context);
        login = Utils.getPreferences("email", context);


        String isLogin = Utils.getPreferences("login", context);

        String update = Utils.getPreferences("update", context);
//        Init();
//        InitLogin();
//        isLogin="false";
//        if(isLogin.equalsIgnoreCase("true") && update.equalsIgnoreCase("true")){
//            v = LayoutInflater.from(getActivity()).inflate(R.layout.update_profile, null);
//
//        }
        if (isLogin.equalsIgnoreCase("true")) {
            v = LayoutInflater.from(getActivity()).inflate(R.layout.tab3_account_update, null);
            Init();
            idEtName.setText(user_name1);
            idEtPhone.setText(user_phone);
            idEtAddress.setText(result_address);

            Utils.savePreferences("update", "true", context);
            btn_update_profile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    name = idEtName.getText().toString();
                    phone = idEtPhone.getText().toString();
                    address = idEtAddress.getText().toString();
                    updateVolley();
                }
            });
            btnUpdate.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    lay_update_profile.setVisibility(View.VISIBLE);
                    lay_btns.setVisibility(View.GONE);


                    Utils.savePreferences("update", "false", context);
//                    Toast.makeText(context, " update", Toast.LENGTH_SHORT).show();


                }


            });

            btnReset.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    lay_change_password.setVisibility(View.VISIBLE);
                    lay_update_profile.setVisibility(View.GONE);
                    lay_btns.setVisibility(View.GONE);


//                    Toast.makeText(context, "Canceled", Toast.LENGTH_SHORT).show();
//

                }


            });
            btn_cancel_profile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    lay_update_profile.setVisibility(View.GONE);
                    lay_btns.setVisibility(View.VISIBLE);


//                    Toast.makeText(context, "Canceled", Toast.LENGTH_SHORT).show();


                }


            });
            idbtnCancel_pass.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    lay_change_password.setVisibility(View.GONE);
                    lay_btns.setVisibility(View.VISIBLE);


//                    Toast.makeText(context, "Canceled", Toast.LENGTH_SHORT).show();


                }


            });
            btn_change_pass.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    lay_change_password.setVisibility(View.VISIBLE);
//                lay_update_profile.setVisibility(View.GONE);
                    lay_btns.setVisibility(View.GONE);
                    str_old_pass = et_old_pass.getText().toString();
                    str_new_pass = et_new_pass.getText().toString();
                    str_new_pass_confirm = et_new_pass_confirm.getText().toString();
                    if (TextUtils.isEmpty(str_old_pass)) {
                        Toast.makeText(context, "Please enter old password", Toast.LENGTH_SHORT).show();

                    } else if (TextUtils.isEmpty(str_new_pass)) {
                        Toast.makeText(context, "Please enter new password", Toast.LENGTH_SHORT).show();
                    } else if (TextUtils.isEmpty(str_new_pass_confirm)) {
                        Toast.makeText(context, "Please confirm  new password", Toast.LENGTH_SHORT).show();

                    } else if (!str_new_pass.equalsIgnoreCase(str_new_pass_confirm)) {
                        Toast.makeText(context, "New password does not match", Toast.LENGTH_SHORT).show();

                    } else {
                    /*   Do your volley work here*/
                        changePasswordVolley();

                    }
                }
            });


        } else {
            v = LayoutInflater.from(getActivity()).inflate(R.layout.tab3_login, null);
            InitLogin();
            signIn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    uName = userName.getText().toString();
                    uPassword = password.getText().toString();
                    if (!uName.isEmpty() && !uPassword.isEmpty()) {
//                        dialog.setMessage("Signing In please wait!");
//                        dialog.show();
                        loginVolley();
//                        if(TextUtils.isEmpty(result_email)){
//                            Toast.makeText(context, "There is an error", Toast.LENGTH_SHORT).show();
//                        }else{
//                            Toast.makeText(context, "successfully loged in", Toast.LENGTH_SHORT).show();
//                        }

//                        dialog.dismiss();

                    } else {
                        Toast.makeText(context, "Not sign In", Toast.LENGTH_SHORT).show();

                    }

                }
            });
            signUp.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, RegisterActivity.class);
                    startActivity(intent);

                }
            });
        }






        return v;
    }


    private void Init() {

        idEtName = (EditText) v.findViewById(R.id.idEtName);
        idEtPhone = (EditText) v.findViewById(R.id.idEtPhone);
        idEtAddress = (EditText) v.findViewById(R.id.idEtAddress);

        btn_update_profile = (Button) v.findViewById(R.id.idbtnUpdate);
        btn_cancel_profile = (Button) v.findViewById(R.id.idbtnCancel);
        btnUpdate = (Button) v.findViewById(R.id.idbtnUpdateProfile);
        btnReset = (Button) v.findViewById(R.id.idbtnResetPass);
        lay_btns = (LinearLayout) v.findViewById(R.id.lay_btns);


        et_old_pass = (EditText) v.findViewById(R.id.et_old_pass);
        et_new_pass = (EditText) v.findViewById(R.id.et_new_pass);
        et_new_pass_confirm = (EditText) v.findViewById(R.id.et_new_pass_confirm);
        btn_change_pass = (Button) v.findViewById(R.id.btn_change_pass);
        idbtnCancel_pass = (Button) v.findViewById(R.id.idbtnCancel_pass);

        lay_update_profile = (LinearLayout) v.findViewById(R.id.lay_update_profile);
        lay_change_password = (LinearLayout) v.findViewById(R.id.lay_change_password);


    }

    private void InitLogin() {
        userName = (EditText) v.findViewById(R.id.idEditEmail);
        password = (EditText) v.findViewById(R.id.idEditPass);
        signUp = (TextView) v.findViewById(R.id.idSignUp);
        signIn = (Button) v.findViewById(R.id.idbtnLogin);
    }


    private void loginVolley() {


        StringRequest stringRequest = new StringRequest(Request.Method.POST, Utils.REGISTER_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        String result = response.toString();
                        if(result.contains("credentials")){
                            AlertDialog.Builder alert = new AlertDialog.Builder(
                                    Fragment3Account.this.getActivity());
                            alert.setMessage("Credencials Does Not Match");
                            alert.setPositiveButton("Register", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                            Intent intent=new Intent(getActivity(),RegisterActivity.class);
                                    startActivity(intent);
                                }
                            });
                            alert.setNegativeButton("Try Again", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    dialog.dismiss();
                                }
                            });
                            alert.show();
                            Toast.makeText(Fragment3Account.this.getActivity(),"Credencials Does Not Match",Toast.LENGTH_SHORT);


                        }else{
                            JSONObject jsonObject = null;
                            try {
                                jsonObject = new JSONObject(result);
                                JSONObject object = jsonObject.getJSONObject("message");
                                String user_id = object.getString("id");
                                String user_name = object.getString("name");
                                 result_email = object.getString("email");
                                String result_password = object.getString("password");
                                String result_address = object.getString("address");
                                String user_phone = object.getString("phone");


//                                result_email = object.getString("3");


                                Utils.savePreferences("user_name1", user_name, context);
                                Utils.savePreferences("user_id", user_id, context);
                                Utils.savePreferences("user_phone", user_phone, context);
                                Utils.savePreferences("result_email", result_email, context);
                                Utils.savePreferences("result_password", result_password, context);
                                Utils.savePreferences("result_address", result_address, context);
                                Utils.savePreferences("login", "true", context);
                                userName.setText("");
                                password.setText("");
                                Toast.makeText(context,"Successfully logedIn",Toast.LENGTH_LONG);
                                Intent intent=new Intent(getActivity(),MainActivityTab.class);
                                startActivity(intent);
//                            String result_password = object.getString("password");

                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }



                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(getActivity(), error.toString(), Toast.LENGTH_SHORT).show();
                    }
                })


        {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();


                params.put("username", uName);
                params.put("password", uPassword);
                params.put("login", "true");

                return params;
            }

        };

        RequestQueue requestQueue = Volley.newRequestQueue(context);
        requestQueue.add(stringRequest);
    }
    private void loginUpdate() {


        StringRequest stringRequest = new StringRequest(Request.Method.POST, Utils.REGISTER_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        String result = response.toString();

                        JSONObject jsonObject = null;
                        try {
                            jsonObject = new JSONObject(result);
                            JSONObject object = jsonObject.getJSONObject("message");
                            String user_id = object.getString("id");
                            String user_name = object.getString("name");
                            String result_email = object.getString("email");
                            String result_password = object.getString("password");
                            String result_address = object.getString("address");
                            String user_phone = object.getString("phone");


//                                result_email = object.getString("3");


                            Utils.savePreferences("user_name1", user_name, context);
                            Utils.savePreferences("user_id", user_id, context);
                            Utils.savePreferences("user_phone", user_phone, context);
                            Utils.savePreferences("result_email", result_email, context);
                            Utils.savePreferences("result_password", result_password, context);
                            Utils.savePreferences("result_address", result_address, context);
                            Utils.savePreferences("login", "true", context);

//                            String result_password = object.getString("password");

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


                params.put("username", uName);
                params.put("password", uPassword);
                params.put("login", "true");

                return params;
            }

        };

        RequestQueue requestQueue = Volley.newRequestQueue(context);
        requestQueue.add(stringRequest);
    }

    private void updateVolley() {


        StringRequest stringRequest = new StringRequest(Request.Method.POST, Utils.REGISTER_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        String result = response.toString();
                        JSONObject jsonObject = null;
//                        lay_change_password.setVisibility(View.GONE);
                        lay_update_profile.setVisibility(View.GONE);
                        lay_btns.setVisibility(View.VISIBLE);
                        Toast.makeText(context,""+result, Toast.LENGTH_LONG).show();
                        loginUpdate();

//                        Utils.savePreferences("user_name1", name, context);
//                        Utils.savePreferences("user_phone", phone, context);
//                        Utils.savePreferences("result_address", address, context);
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

                params.put("id", user_id);
                params.put("name", name);

                params.put("phone", phone);
                params.put("address", address);
                params.put("update", "true");

                return params;
            }

        };

        RequestQueue requestQueue = Volley.newRequestQueue(context);
        requestQueue.add(stringRequest);
    }
    private void changePasswordVolley() {


        StringRequest stringRequest = new StringRequest(Request.Method.POST, Utils.REGISTER_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        String result = response.toString();

                        Toast.makeText(context, ""+result, Toast.LENGTH_LONG).show();
                        lay_change_password.setVisibility(View.GONE);
//                        lay_update_profile.setVisibility(View.GONE);
                        lay_btns.setVisibility(View.VISIBLE);


                        et_old_pass.setText("");
                        et_new_pass.setText("");
                        et_new_pass_confirm.setText("");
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


                params.put("id", user_id);
                params.put("oldpass", str_old_pass);
                params.put("newpass", str_new_pass);
                params.put("change_password", "true");

                return params;
            }

        };

        RequestQueue requestQueue = Volley.newRequestQueue(context);
        requestQueue.add(stringRequest);
    }
}