package com.example.laba22;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;


public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private Warehouselink link;
    private List<Warehouse> itemList;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView=findViewById(R.id.recyclerView);
        itemList=new ArrayList<>();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        link= new Warehouselink(itemList);
        recyclerView.setAdapter(link);
        Button Buttona =findViewById(R.id.buttonAdd);

        Buttona.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            startActivityForResult(intent,1);
        });


    }

    class ItemViewHolder extends RecyclerView.ViewHolder {
        public TextView textViewItemName;
        public TextView textViewQuantity;
        public Button buttonPlus;
        public Button buttonMinus;


        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewItemName = itemView.findViewById(R.id.namee);
            textViewQuantity = itemView.findViewById(R.id.quantity_item);
            buttonMinus = itemView.findViewById(R.id.minus);
            buttonPlus = itemView.findViewById(R.id.plus);
        }
    }
    class Warehouselink extends RecyclerView.Adapter<ItemViewHolder> {

        private List<Warehouse> itemList;
        public Warehouselink(List<Warehouse> itemList){
            this.itemList=itemList;
        }

        public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent,int viewType){
            View view=LayoutInflater.from(parent.getContext()).inflate(R.layout.item,parent,false);
            return new ItemViewHolder(view);
        }
        @Override
        public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
            Warehouse currentItem = itemList.get(position);

            holder.textViewItemName.setText(currentItem.getName());
            holder.textViewQuantity.setText(String.valueOf(currentItem.getQuantity()));

            holder.buttonPlus.setOnClickListener(v -> {
                currentItem.setQuantity(currentItem.getQuantity() + 1);
                holder.textViewQuantity.setText(String.valueOf(currentItem.getQuantity()));
            });

            holder.buttonMinus.setOnClickListener(v -> {
                if (currentItem.getQuantity() > 0) {
                    currentItem.setQuantity(currentItem.getQuantity() - 1);
                    holder.textViewQuantity.setText(String.valueOf(currentItem.getQuantity()));
                    if(currentItem.getQuantity()==0){
                        itemList.remove(position);
                        notifyDataSetChanged();
                    }
                }
            });
        }

        public int getItemCount(){

            return itemList.size();
        }




    }
    protected void onActivityResult(int requestCode,int resultCode,Intent data){
        super.onActivityResult(requestCode,resultCode,data);
        if (resultCode ==RESULT_OK && data !=null){
            String name=data.getStringExtra("item_name");
            int quantity = data.getIntExtra("item_quantity",0);

            Warehouse newitem=new Warehouse(name,quantity);
            itemList.add(newitem);
            link.notifyDataSetChanged();
        }
    }





}





