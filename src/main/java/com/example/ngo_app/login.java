package com.example.ngo_app;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.card.MaterialCardView;

public class login extends AppCompatActivity {
    private TextView goToSignup;
    private EditText getName;
    private EditText getPassword;
    private MaterialCardView login;

    
    boolean validateUser(String name,String password){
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
        setContentView(R.layout.activity_login);
        goToSignup=findViewById(R.id.text_signup);
        getName=findViewById(R.id.text_username);
        getPassword=findViewById(R.id.text_password_login);
        login=findViewById(R.id.card_login);


        goToSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(login.this, register.class);
                startActivity(intent);
            }
        });

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username=String.valueOf(getName.getText());
                String password=String.valueOf(getPassword.getText());
                boolean isValideUser=validateUser(username,password);
                if(isValideUser){
                    Intent intent=new Intent(login.this,MainActivity.class);
                    startActivity(intent);
                }
                else{
                    Toast.makeText(login.this, "Failure!\nghari ja!", Toast.LENGTH_SHORT).show();
                }
            }
        });


    }
}