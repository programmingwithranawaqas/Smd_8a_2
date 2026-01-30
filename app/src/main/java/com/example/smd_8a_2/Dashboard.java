package com.example.smd_8a_2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class Dashboard extends AppCompatActivity {

    // Hooks
    TextView tvResult;
    TextInputEditText etId;
    Button btnCancel, btnSubmit;

    // third way to use event listeners, this function will be
    // triggered from the UI component from design file onclick property of button
//    public void onCancelClick(View v)
//    {
//
//    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        init();

        // first way to use event listeners
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String id = etId.getText().toString().trim();
                if(id.length() != 13)
                {
                    Toast.makeText(Dashboard.this, "Invalid ID...", Toast.LENGTH_SHORT).show();
                    return;
                }
                String dob = id.substring(0, 6);
                String year = dob.substring(0,2);
                String[] months = {"", "January", "Feb", "March", "April","","","","","","",""};
                String month = months[Integer.parseInt(dob.substring(2,4))];
                String gender = (Integer.parseInt(id.substring(6, 10))<5000)?"Male":"Female";
                String citizen = (id.charAt(10)=='0')?"SA Citizen":"Permanent Resident";
                String validity = (id.charAt(12)=='0')?"Invalid":"Valid";
                StringBuilder sb = new StringBuilder();
                sb.append("Date of Birth : ").append(id.substring(4, 6)).append("/").append(month).append("/").append("20").append(year);
                sb.append("\n").append("Gender : ").append(gender).append("\n");
                sb.append("CitizenShip : ").append(citizen).append("\n");
                sb.append("Validity : ").append(validity);
                tvResult.setText(sb.toString());
            }
        });

        // second way to use event listeners
//        btnCancel.setOnClickListener(this);
//        btnSubmit.setOnClickListener(this);



    }

    private void init()
    {
        tvResult = findViewById(R.id.tvResult);
        btnCancel = findViewById(R.id.btnCancel);
        btnSubmit = findViewById(R.id.btnSubmit);
        etId = findViewById(R.id.etID);
    }
//    @Override
//    public void onClick(View v)
//    {
//        if(v.getId() == R.id.btnCancel)
//        {
//
//        }
//    }
}