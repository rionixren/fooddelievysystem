package bluehorntech.com.foodmenu;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import com.parse.ParseUser;

import universal.Utils;

/**
 * Created by BuAli_bluehorn on 24-Jun-15.
 */
public class Fragment5Settings extends Fragment {
    Button signOut;
    Context context;
    String login;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        context = getActivity();
        login = Utils.getPreferences("login", context);
        View v = LayoutInflater.from(getActivity()).inflate(R.layout.tab5_setting_view, null);

        signOut = (Button)v.findViewById(R.id.idBtnSignOut);
        signOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String userName = Utils.getPreferences("user_name", context);

                if (login.equalsIgnoreCase("true")){
                    AlertDialog.Builder alert = new AlertDialog.Builder(
                            Fragment5Settings.this.getActivity());
                    alert.setMessage("Are you sure you want to Logout");
                    alert.setPositiveButton("YES", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            Logout();
                        }
                    });
                    alert.setNegativeButton("NO", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                        }
                    });
                    alert.show();
                }else {
                    Toast.makeText(context, "You are not login yet...", Toast.LENGTH_SHORT).show();
                }

            }
        });
        return v;
    }
    private void Logout(){
//        ParseUser.logOut();

        Utils.savePreferences("user_id", "", context);
        Utils.savePreferences("name", "", context);
        Utils.savePreferences("email", "", context);
        Utils.savePreferences("user_name", "", context);
        Utils.savePreferences("login", "false", context);
//                                    Utils.savePreferences("password", "", context);
        Utils.savePreferences("address", "", context);
        Intent signin=new Intent(getActivity(), MainActivityTab.class);
        startActivity(signin);
        getActivity().finish();
    }
}