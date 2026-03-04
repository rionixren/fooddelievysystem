package DB;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;



import java.util.ArrayList;

import adaptor.Constants;

public class DataBaseFoodMenu extends SQLiteOpenHelper {
    private final String LOCK = "lock";
    private static final String id = null;
    // Database Version
    private static final int DATABASE_VERSION = 1;
    // Database Name
    private static final String DATABASE_NAME = "Food_Menu";



    // table name
    private static final String TABLE_CATEGORIES = "categories";
    // Table Columns names
    private static final String KEY_ID = "id";
    private static final String KEY_CATEGORY_ID = "category_id";
    private static final String KEY_LOGIN_NAME = "name";
    private static final String KEY_LOGIN_IMAGE = "back_image";
    private static final String KEY_LOGIN_logo_image = "logo_image";









    public DataBaseFoodMenu(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // TODO Auto-generated method stub


        String CREATE_TABLE_LOGIN_DETAILS = "CREATE TABLE "
                + TABLE_CATEGORIES + "(" + KEY_ID
                + " INTEGER PRIMARY KEY," + KEY_CATEGORY_ID + " TEXT," + KEY_LOGIN_NAME + " TEXT,"+ KEY_LOGIN_IMAGE + " TEXT,"
                + KEY_LOGIN_logo_image + " TEXT" + ")";


        db.execSQL(CREATE_TABLE_LOGIN_DETAILS);



    }

    // Upgrading database
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop older table if existed

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CATEGORIES);


        // Create tables again
        onCreate(db);
    }

    private SQLiteDatabase getdb() {
        SQLiteDatabase db = getWritableDatabase();
        db.setLockingEnabled(true);
        return db;
    }




public void insertInLoginDetails(Constants objects) {
        synchronized (LOCK) {
            SQLiteDatabase db = getdb();
            ContentValues values = new ContentValues();
            values.put(KEY_ID, id);
            values.put(KEY_CATEGORY_ID, objects.getCategory_id());
            values.put(KEY_LOGIN_NAME, objects.getName());
            values.put(KEY_LOGIN_IMAGE, objects.getBack_image());
            values.put(KEY_LOGIN_logo_image, objects.getLogo_image());
            long id = db.insert(TABLE_CATEGORIES, null, values);
            Log.v("DB", " Inserted record id is " + id);
            db.close();
        }

    }






    public ArrayList<Constants> getAllObjects() {
        ArrayList<Constants> myList = new ArrayList<>();
        synchronized (LOCK) {
            SQLiteDatabase db = getdb();
            Cursor cursor = db.query(TABLE_CATEGORIES, null, null, null, null, null, null);
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    long id = cursor.getLong(cursor.getColumnIndex(KEY_ID));
                    String cat_id = cursor.getString(cursor.getColumnIndex(KEY_CATEGORY_ID));
                    String name = cursor.getString(cursor.getColumnIndex(KEY_LOGIN_NAME));
                    String image = cursor.getString(cursor.getColumnIndex(KEY_LOGIN_IMAGE));
                    String image_logo = cursor.getString(cursor.getColumnIndex(KEY_LOGIN_logo_image));
                    Log.v("dbq", " id " + name + " name " + image +"cat_id " + cat_id);

                    Constants objects = new Constants(cat_id,name,image,image_logo);
                    objects.category_id = cat_id;
                    objects.name = name;
                    objects.back_image = image;
                    objects.logo_image = image_logo;
                    myList.add(objects);
                }
                cursor.close();
            }
            db.close();
        }
        return myList;
    }









    public void deleteAllStatus() {
        synchronized (LOCK) {
            SQLiteDatabase db = getdb();
            db.execSQL("delete from " + TABLE_CATEGORIES);
            db.close();
        }
    }



}
