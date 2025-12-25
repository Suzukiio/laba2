package com.example.laba22;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;



import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private EditText editTextItemName;
    private EditText editTextQuantity;
    private Button buttonAddItem;

    @Override
    protected void onCreate(Bundle savedIntstanceState){
        super.onCreate(savedIntstanceState);
        setContentView(R.layout.second_activity);


        editTextQuantity=findViewById(R.id.editTextQuantity);
        editTextItemName=findViewById(R.id.editTextItemName);
        buttonAddItem =findViewById(R.id.buttonAddItem);
        buttonAddItem.setOnClickListener(v ->{
            String name=editTextItemName.getText().toString();
            String quantity1=editTextQuantity.getText().toString();
            if (!name.isEmpty() && !quantity1.isEmpty()) {
                int quantity = Integer.parseInt(quantity1);
                Warehouse newitem = new Warehouse(name, quantity);

                Intent result = new Intent();
                result.putExtra("item_name", name);
                result.putExtra("item_quantity",quantity);
                setResult(RESULT_OK, result);
                finish();
            }
            else{
                Toast.makeText(this,"Заполните все поля",Toast.LENGTH_SHORT).show();

            }

        });
    }


}
