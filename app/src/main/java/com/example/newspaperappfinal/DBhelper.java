package com.example.newspaperappfinal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class DBhelper extends SQLiteOpenHelper {


    private static  final String DBNAME = "DB_MYAPP.db";
    private static  final int DATABASE_VERSION  = 1;

    private static  final String DB_TABLE_NEWS_PAPER = "tblNEWSPAPER";
    private static  final String DBtblNEWS_Col_ID = "id";
    private static  final String DBtblNEWS_Col_NEWSPAPER = "NewsPaper";
    private static  final String DBtblNEWS_Col_Location_Latitude = "latitude";
    private static  final String DBtblNEWS_Col_Location_Longitude = "longitude";
    private static  final String DBtblNEWS_Col_Type = "Type";
    private static  final String DBtblNEWS_Col_Update = "UpdateColTEXT";
    private static  final String DBtblNEWS_Col_Closed = "Closed";
    private static  final String DBtblNEWS_Col_Payment = "Payment";




    private static  final String DB_TABLE_USER = "tblUSER";
    private static final  String DBtblUser_Col_ID = "id";
    private static  final String DBtblUser_Col_NAME = "Distributor_NAME";
    private static  final String DBtblUser_Col_DistributorID = "Distributor_ID";
    private static  final String DBtblUser_Col_DistributorPassword = "Distributor_Password";
    private SQLiteDatabase db;




    public DBhelper(@Nullable Context context) {
        super(context, DBNAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String SQLQuary1 = "CREATE TABLE " + DB_TABLE_USER + " ("
                + DBtblUser_Col_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                DBtblUser_Col_NAME + " TEXT NOT NULL , " +
                DBtblUser_Col_DistributorID + " TEXT NOT NULL , " +
                DBtblUser_Col_DistributorPassword + " TEXT NOT NULL ) ;" ;

        String SQLQuary2 = "CREATE TABLE " + DB_TABLE_NEWS_PAPER + " ("
                + DBtblNEWS_Col_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                DBtblNEWS_Col_NEWSPAPER + " TEXT NOT NULL , " +
                DBtblNEWS_Col_Location_Latitude + " TEXT  , " +
                DBtblNEWS_Col_Location_Longitude + " TEXT  , " +
                DBtblNEWS_Col_Update + " TEXT , " +
                DBtblNEWS_Col_Closed + " TEXT  , " +
                DBtblNEWS_Col_Payment + " TEXT  ) ;" ;

        db.execSQL(SQLQuary1);
        db.execSQL(SQLQuary2);


    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        db.execSQL("DROP TABLE IF EXISTS " +DB_TABLE_USER);
        onCreate(db);

        db.execSQL("DROP TABLE IF EXISTS " +DB_TABLE_NEWS_PAPER);
        onCreate(db);
    }

    public String GeTAllData(){
        SQLiteDatabase db = this.getReadableDatabase();
        String RR = "";
        String [] columns =  new String[]{DBtblNEWS_Col_ID, DBtblNEWS_Col_NEWSPAPER, DBtblNEWS_Col_Payment , DBtblNEWS_Col_Update , DBtblNEWS_Col_Closed};
        Cursor c = db.query(DB_TABLE_NEWS_PAPER,columns,null,null, null,null,null);

        int iID =  c.getColumnIndex(DBtblNEWS_Col_ID);
        int iNEWSPaper =  c.getColumnIndex(DBtblNEWS_Col_NEWSPAPER);
        int iPayment =  c.getColumnIndex(DBtblNEWS_Col_Payment);
        int iUpdate =  c.getColumnIndex(DBtblNEWS_Col_Update);
        int iClosed =  c.getColumnIndex(DBtblNEWS_Col_Closed);

        for(c.moveToFirst(); !c.isAfterLast(); c.moveToNext()){
            RR = RR + c.getString(iID) + " " +c.getString(iNEWSPaper)+ " " +c.getString(iPayment)+ " "+c.getString(iUpdate)+ " "   +c.getString(iClosed)+ " \n";
        }
        return  RR;
    }


    void RegisterUser (String DisID, String Password, String Mobile, String Address, String Name){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put( DBtblUser_Col_DistributorID, DisID );
        contentValues.put(DBtblUser_Col_DistributorPassword , Password );

        long result =  db.insert(DB_TABLE_USER,null,contentValues);
        Context context = null;
        Toast.makeText(context, "Successfully Added", Toast.LENGTH_SHORT).show();


    }





    public int updateData (String _id , String UpdatedStatus)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(DBtblNEWS_Col_ID, _id);
        cv.put(DBtblNEWS_Col_Update,UpdatedStatus);

        int i = db.update(DB_TABLE_NEWS_PAPER,cv,DBtblNEWS_Col_ID+" = " +_id,null);
        return  i;
    }


    public void insertData (){
        SQLiteDatabase database = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBtblNEWS_Col_NEWSPAPER , "Ceylon Today" );
        contentValues.put(DBtblNEWS_Col_Location_Latitude , "6.832447" );
        contentValues.put(DBtblNEWS_Col_Location_Longitude , "79.983035" );
        contentValues.put(DBtblNEWS_Col_Update , " Updated" );
        contentValues.put(DBtblNEWS_Col_Closed , "Not Closed" );
        contentValues.put(DBtblNEWS_Col_Payment , "Paied" );


        long result =  database.insert(DB_TABLE_NEWS_PAPER,null,contentValues);

        database.close();
    }



}
