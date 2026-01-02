package com.example.countryprofile;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    Button bdbtn,pkBtn,usabtn;
    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        bdbtn=(Button) findViewById(R.id.bdButton);
        pkBtn=(Button) findViewById(R.id.pakistanButton);
        usabtn=(Button) findViewById(R.id.usaButton);

        bdbtn.setOnClickListener(this);
        pkBtn.setOnClickListener(this);
        usabtn.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        if(v.getId()==R.id.bdButton)
        {
            Toast.makeText(MainActivity.this, "Bangladesh", Toast.LENGTH_SHORT).show();
         intent=new Intent(MainActivity.this,MainActivity2.class);
         intent.putExtra("name","Bangladesh");
        startActivity(intent);


        }


        if(v.getId()==R.id.pakistanButton)
        {
            Toast.makeText(MainActivity.this, "Pakistan", Toast.LENGTH_SHORT).show();
            intent=new Intent(MainActivity.this,MainActivity2.class);
            intent.putExtra("name","Pakistan");
            startActivity(intent);

        }

        if(v.getId()==R.id.usaButton)
        {
            Toast.makeText(MainActivity.this, "USA", Toast.LENGTH_SHORT).show();
            intent=new Intent(MainActivity.this,MainActivity2.class);
            intent.putExtra("name","USA");
            startActivity(intent);



        }

    }
}