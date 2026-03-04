package DB;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class DBHelper extends SQLiteOpenHelper {
	
	public static final String DB_NAME = "myapp.db";
	
	public static final int DB_VERSION = 1;

	public DBHelper(Context context) {
		super(context, DB_NAME, null, DB_VERSION);
	}

	@Override
	public void onCreate(SQLiteDatabase db) {
		createTestTable(db);
		createOrderTable(db);
		createFavoriteTable(db);
	}

	@Override
	public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
		Log.v("DB", "Database onUpgrade FROM " + oldVersion + " to " + newVersion);
		if(newVersion > oldVersion){
			db.execSQL("DROP TABLE IF EXISTS " + DBInterfaces.Tables.TESTTABLE);
			db.execSQL("DROP TABLE IF EXISTS " + DBInterfaces.Tables.ORDERS);
			db.execSQL("DROP TABLE IF EXISTS " + DBInterfaces.Tables.FAVORITE);
			Log.v("DB", "Database dropped... Recreating again... ");
			onCreate(db);
		}
	}
	private void createFavoriteTable(SQLiteDatabase db){
		db.execSQL(
				"CREATE TABLE IF NOT EXISTS  "
						+ DBInterfaces.Tables.FAVORITE + " ( "
						+ DBInterfaces.FAVORITE.ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
						+ DBInterfaces.FAVORITE.NAME    + " TEXT"
						+ " ) "
		);
		Log.v("DB", " Table "  + DBInterfaces.Tables.ORDERS + " has been created...");
	}
	
	private void createTestTable(SQLiteDatabase db){
		db.execSQL(
				"CREATE TABLE IF NOT EXISTS  "
					+ DBInterfaces.Tables.TESTTABLE + " ( "
					+ DBInterfaces.TESTTABLE.ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
					+ DBInterfaces.TESTTABLE.PRICE + " TEXT,"
					+ DBInterfaces.TESTTABLE.NAME    + " TEXT ,"
					+ DBInterfaces.TESTTABLE.COUNTER + " INTEGER,"
					+ DBInterfaces.TESTTABLE.IMAGE    + " BLOB"
					+ " ) "
				);
		Log.v("DB", " Table "  + DBInterfaces.Tables.TESTTABLE + " has been created...");
	}

	private void createOrderTable(SQLiteDatabase db){
		db.execSQL(
				"CREATE TABLE IF NOT EXISTS  "
						+ DBInterfaces.Tables.ORDERS + " ( "
						+ DBInterfaces.ORDERS.ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
						+ DBInterfaces.ORDERS.PRICE + " TEXT,"
						+ DBInterfaces.ORDERS.NAME    + " TEXT ,"
						+ DBInterfaces.ORDERS.QUANTITY + " INTEGER,"
						+ DBInterfaces.ORDERS.IMAGE    + " BLOB"
						+ " ) "
		);
		Log.v("DB", " Table "  + DBInterfaces.Tables.ORDERS + " has been created...");
	}

}
