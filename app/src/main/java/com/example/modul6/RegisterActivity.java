package com.example.modul6;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    EditText Email, Password, Name ;
    Button Register;
    String NameHolder, EmailHolder, PasswordHolder;
    Boolean EditTextEmptyHolder;
    String SQLiteDataBaseQueryHolder ;
    String F_Result = "Not_Found";
    SQLiteDatabase db;
    ContentValues contentValuesObj;
    SQLiteOpenHelper sqLiteHelper;
    Cursor cursor;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resgister);
        Register = findViewById(R.id.buttonRegister);
        Email = findViewById(R.id.editEmail);
        Password = findViewById(R.id.editPassword);
        Name = findViewById(R.id.editName);
        sqLiteHelper = new SQLitehelper(this);
        Register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SQLiteDatabaseBuilder();
                SQLiteTableBuilder();
                checkEditStatus();
                checkEmailAlreadyExixtorNot();
                EmptyEditTextAfterDataInsert();
            }
        });
    }
    public void SQLiteDatabaseBuilder(){
        db = openOrCreateDatabase("db_user", MODE_PRIVATE, null);
    }
    public void SQLiteTableBuilder(){
        db.execSQL("CREATE TABLE IF NOT EXISTS " +
                SQLitehelper.TABLE_NAME + " (" + SQLitehelper.COLUMN_ID +
                " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                SQLitehelper.COLUMN_NAME + " VARCHAR, " +
                SQLitehelper.COLUMN_EMAIL + " VARCHAR, " +
                SQLitehelper.COLUMN_PASSWORD + " VARCHAR);");
    }
    public void InsertDataIntoSQLiteDatabase(){
        if(EditTextEmptyHolder == true)
        {
            SQLiteDataBaseQueryHolder = "INSERT INTO "+
                    SQLitehelper.TABLE_NAME+" (name,email,password)" +
                    "VALUES('"+NameHolder+"', '"+EmailHolder+"', '"+PasswordHolder+"');";
            db.execSQL(SQLiteDataBaseQueryHolder);
            db.close();
            Toast.makeText(RegisterActivity.this,"User Registered Successfully", Toast.LENGTH_LONG).show();
            Intent intent = new Intent(RegisterActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        }else {
            AlertDialog.Builder builder = new
                    AlertDialog.Builder(RegisterActivity.this);
            builder.setMessage("Please Fill All The Required Fields").setNegativeButton("OK",null).create().show();
        }
    }
    public void EmptyEditTextAfterDataInsert(){
        Name.getText().clear();
        Email.getText().clear();
        Password.getText().clear();
    }
    public void checkEditStatus(){
        NameHolder = Name.getText().toString() ;
        EmailHolder = Email.getText().toString();
        PasswordHolder = Password.getText().toString();
        if(TextUtils.isEmpty(NameHolder) ||
                TextUtils.isEmpty(EmailHolder) ||
                TextUtils.isEmpty(PasswordHolder)){
            EditTextEmptyHolder = false ;
        }
        else {
            EditTextEmptyHolder = true ;
        }
    }
    public void checkEmailAlreadyExixtorNot(){
// Opening SQLite database write permission.
        db = sqLiteHelper.getWritableDatabase();
        cursor = db.query(SQLitehelper.TABLE_NAME,
                null, " " + SQLitehelper.COLUMN_EMAIL + "=?", new
                        String[]{EmailHolder}, null, null, null);
        while (cursor.moveToNext()) {
            if (cursor.isFirst()) {
                cursor.moveToFirst();
                F_Result = "Email Found";
                cursor.close();
            }
        }
        CheckFinalResult();
    }
    public void CheckFinalResult(){
        if(F_Result.equalsIgnoreCase("Email Found"))
        {
            Toast.makeText(RegisterActivity.this,"Email Already Exists", Toast.LENGTH_LONG).show();
        } else {
            InsertDataIntoSQLiteDatabase();
        }
        F_Result = "Not_Found" ;
    }
}
