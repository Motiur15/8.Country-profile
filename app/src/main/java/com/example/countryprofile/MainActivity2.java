package com.example.countryprofile;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    TextView textTitle,textDetails;
    ImageView image;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
textTitle=(TextView) findViewById(R.id.Titleid);
textDetails=(TextView) findViewById(R.id.detailsId);
image=(ImageView) findViewById(R.id.imageid);

Bundle bundle= getIntent().getExtras();

if(bundle!=null)
{
    String countryName=bundle.getString("name");
    showDetails(countryName);
}

    }

    void showDetails(String countryName)
    {
        if(countryName.equals("Bangladesh"))
        {
            textTitle.setText("BANGLADESH");
            image.setImageResource(R.drawable.bd);
            textDetails.setText(R.string.bd_assembly_info);
        }



        if(countryName.equals("Pakistan"))
        {
            textTitle.setText("PAKISTAN");
            image.setImageResource(R.drawable.pakistan);
            textDetails.setText(R.string.pk_assembly_info);
        }

        if(countryName.equals("USA"))
        {
            textTitle.setText("USA");
            image.setImageResource(R.drawable.usa);
            textDetails.setText(R.string.usa_congress_info);
        }
    }
}

