package com.example.ngo_app;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.card.MaterialCardView;

public class register extends AppCompatActivity {
    private EditText name;
    private EditText password;
    private EditText confirmPassword;
    private EditText address;
    private MaterialCardView signin;
    private TextView goToLogin;




    boolean checkExistingUser(String name,String password){
        if(name.equals("Sarthak")&&password.equals("1234")){
            return true;
        }
        else{
            return false;
        }
    }





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

    name=findViewById(R.id.text_name);
    address=findViewById(R.id.text_address);
    password=findViewById(R.id.text_password);
    confirmPassword=findViewById(R.id.text_cpassword);
    signin=findViewById(R.id.card_signup);
    goToLogin=findViewById(R.id.text_login);

        Intent intent=new Intent(register.this,MainActivity.class);
        startActivity(intent);

    signin.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            String getName= String.valueOf(name.getText());
            String getAddress= String.valueOf(address.getText());
            String getPassword= String.valueOf(password.getText());
            String getConfirmPassword= String.valueOf(confirmPassword.getText());
            boolean allowed=checkExistingUser(getName,getPassword);
            if(allowed){
                Intent intent=new Intent(register.this,MainActivity.class);
                startActivity(intent);
            }
            else{
                Toast.makeText(register.this, "Failed", Toast.LENGTH_SHORT).show();
            }
        }
    });

    goToLogin.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            Intent intent=new Intent(register.this,login.class);
            startActivity(intent);
        }
    });














    }
}