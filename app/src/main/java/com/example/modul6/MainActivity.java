package com.example.modul6;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button btnlogin;
    EditText editEmail, editPassword;
    TextView btnRegister;
    String EmailHolder, PasswordHolder;
    boolean EditTextEmpltyHolder;
    String TempPassword = "Not Found";
    SQLiteDatabase db;
    SQLitehelper helper;
    Cursor cursor;
    public static final String UserEmail="";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btnlogin = findViewById(R.id.buttonLogin);
        editEmail = findViewById(R.id.editEmail);
        editPassword = findViewById(R.id.editPassword);
        btnRegister = findViewById(R.id.buttonRegister);
        helper = new SQLitehelper(this);
        btnlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                CheckEitTextStatus();
                LoginFunction();
            }
        });
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });
    }
    private void LoginFunction() {
        if(EditTextEmpltyHolder){
            db = helper.getWritableDatabase();
            cursor = db.query(SQLitehelper.TABLE_NAME, null," "+
                            SQLitehelper.COLUMN_EMAIL+" = ?",
                    new String[]{editEmail.getText().toString()},null,null,null);
            while (cursor.moveToNext()){
                if(cursor.isFirst()){
                    cursor.moveToFirst();
                    TempPassword = cursor.getString(cursor.getColumnIndex(SQLitehelper.COLUMN_PASSWORD));
                    cursor.close();
                }
            }
            checkFinalresult();
        }else{
            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
            builder.setTitle("Error");
            builder.setMessage("Please Enter Email and Password").setNegativeButton("OK",null).create().show();
        }
    }
    public void CheckEitTextStatus(){
        EmailHolder= editEmail.getText().toString().trim();
        PasswordHolder = editPassword.getText().toString();
        if(TextUtils.isEmpty(EmailHolder) || TextUtils.isEmpty(PasswordHolder)){
            EditTextEmpltyHolder = false;
        }else{
            EditTextEmpltyHolder = true;
        }
    }
    public void checkFinalresult(){
        if(TempPassword.equalsIgnoreCase(PasswordHolder)){
            Intent intent = new Intent(MainActivity.this, HomeActivity.class);
            intent.putExtra(UserEmail, editEmail.getText().toString());
            startActivity(intent);
        }else{
            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
            builder.setTitle("Error");
            builder.setMessage("Invalid Email or Password").setNegativeButton("OK",null).create().show();
        }
        TempPassword = "Not Found";
    }
}