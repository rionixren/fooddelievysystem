package DB;

import java.util.ArrayList;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import adaptor.Constants;

public class DbQuery {
	private static final String id =  null;
	String LOCK = "lock";
	private DBHelper dbHelper;

	public DbQuery(Context context) {
		dbHelper = new DBHelper(context);
	}
	public SQLiteDatabase getdb() {
		SQLiteDatabase db = dbHelper.getWritableDatabase();
		db.setLockingEnabled(true);
		return db;
	}
	public void insertInTest(Constants objects){
		synchronized (LOCK) {
			SQLiteDatabase db = getdb();
			ContentValues values = new ContentValues();
			values.put(DBInterfaces.TESTTABLE.ID, id);
			values.put(DBInterfaces.TESTTABLE.NAME, objects.ItemName);
			values.put(DBInterfaces.TESTTABLE.PRICE, objects.ItemPrice);
			values.put(DBInterfaces.TESTTABLE.IMAGE, objects.ImgResId);
			values.put(DBInterfaces.TESTTABLE.COUNTER, objects.counter);
			long id = db.insert(DBInterfaces.Tables.TESTTABLE, null, values);
			Log.v("DB", " Inserted record id is " + id);
			db.close();
		}
	}
	public void insertInOrder(Constants objects){
		synchronized (LOCK) {
			SQLiteDatabase db = getdb();
			ContentValues values = new ContentValues();
			values.put(DBInterfaces.ORDERS.ID, id);
			values.put(DBInterfaces.ORDERS.NAME, objects.ItemName);
			values.put(DBInterfaces.ORDERS.PRICE, objects.ItemPrice);
			values.put(DBInterfaces.ORDERS.IMAGE, objects.ImgResId);
			values.put(DBInterfaces.ORDERS.QUANTITY, objects.counter);
			long id = db.insert(DBInterfaces.Tables.ORDERS, null, values);
			Log.v("DB", " Inserted record id in order is " + id);
			db.close();
		}
	}

	public void clearDatabase() {
		SQLiteDatabase db = getdb();
		String delete = "DELETE FROM "+DBInterfaces.Tables.TESTTABLE;
		db.rawQuery(delete, null);
		db.delete(DBInterfaces.Tables.TESTTABLE, null, null);
	}
	public void insertData(Constants objects){
		SQLiteDatabase db = getdb();
		db.execSQL("INSERT INTO ORDERS SELECT * FROM TESTTABLE ");
		db.close();
	}

	public void remove(String name){
		SQLiteDatabase db = dbHelper.getWritableDatabase();
//		SQLiteDatabase db = getdb();
		db.delete(DBInterfaces.Tables.TESTTABLE, DBInterfaces.TESTTABLE.NAME + "=" + "'" + name + "'", null);
		db.close();
	}
	public void removeFavorite(String name){
		SQLiteDatabase db = dbHelper.getWritableDatabase();
		db.delete(DBInterfaces.Tables.FAVORITE, DBInterfaces.FAVORITE.NAME + "="+"'"+name+"'", null );
		db.close();
	}
	public void insertInFavorite(Constants objects){
		synchronized (LOCK) {
			SQLiteDatabase db = getdb();
			ContentValues values = new ContentValues();
			values.put(DBInterfaces.FAVORITE.ID, id);
			values.put(DBInterfaces.FAVORITE.NAME, objects.ItemName);
			long id = db.insert(DBInterfaces.Tables.FAVORITE, null, values);
			Log.v("DB", " Inserted record id is " + id);
			db.close();
		}
	}
	public  int searchFavorite(String name){
		int counter=0;
		SQLiteDatabase db = dbHelper.getWritableDatabase();
		Cursor cursor = db.query(DBInterfaces.Tables.FAVORITE, null, " name=?",
				new String[]{name}, null, null, null);
		if (cursor.getCount() < 1) // UserName Not Exist
		{
			cursor.close();
			return 0;
		}else {
			if(cursor!=null) {
				while (cursor.moveToNext()) {
					counter++;
				}
				cursor.close();
			}
		}
		return counter;
	}
	public  int search(String name){
		int counter=0;
		SQLiteDatabase db = dbHelper.getWritableDatabase();
		Cursor cursor = db.query(DBInterfaces.Tables.TESTTABLE, null, " name=?",
				new String[]{name}, null, null, null);
		if (cursor.getCount() < 1) // UserName Not Exist
		{
			cursor.close();
			return 0;
		}else {
			if(cursor!=null) {
				while (cursor.moveToNext()) {
				counter = cursor.getInt(cursor.getColumnIndex(DBInterfaces.TESTTABLE.COUNTER));
				}
				cursor.close();
			}
		}
		return counter;
	}
	public void update( String name ,int newCounter) {
		SQLiteDatabase db = dbHelper.getWritableDatabase();
		// Define the updated row content.
		ContentValues updatedValues = new ContentValues();
		// Assign values for each row.
		updatedValues.put(DBInterfaces.TESTTABLE.COUNTER, newCounter);

		String where = "name= ?";
		db.update(DBInterfaces.Tables.TESTTABLE, updatedValues, where, new String[] { name });
	}

	public ArrayList<Constants> getAllObjects(){
		ArrayList<Constants> list = new ArrayList<Constants>();
		synchronized (LOCK) {
			SQLiteDatabase db = getdb();
			Cursor cursor = db.query(DBInterfaces.Tables.TESTTABLE, null, null, null, null, null, null);
			if(cursor!=null){
				while(cursor.moveToNext()){
					long id = cursor.getLong(cursor.getColumnIndex(DBInterfaces.TESTTABLE.ID));
					String name = cursor.getString(cursor.getColumnIndex(DBInterfaces.TESTTABLE.NAME));
					String price = cursor.getString(cursor.getColumnIndex(DBInterfaces.TESTTABLE.PRICE));
					String image = cursor.getString(cursor.getColumnIndex(DBInterfaces.TESTTABLE.IMAGE));
					int counter = cursor.getInt(cursor.getColumnIndex(DBInterfaces.TESTTABLE.COUNTER));
					Log.v("dbq", " id " + id + " name " + name + " price " + price + " image " + image);

					Constants obj = new Constants();
					obj.ItemName = name;
					obj.ItemPrice = price;
					obj.ImgResId = image;
					obj.counter = counter;
					list.add(obj);
				}
				cursor.close();
			}	
			db.close();
		}
		return list;
	}
	public ArrayList<Constants> getAllOrdersObjects(){
		ArrayList<Constants> list = new ArrayList<Constants>();
		synchronized (LOCK) {
			SQLiteDatabase db = getdb();
			Cursor cursor = db.query(DBInterfaces.Tables.ORDERS, null, null, null, null, null, null);
			if(cursor!=null){
				while(cursor.moveToNext()){
					long id = cursor.getLong(cursor.getColumnIndex(DBInterfaces.ORDERS.ID));
					String name = cursor.getString(cursor.getColumnIndex(DBInterfaces.ORDERS.NAME));
					String price = cursor.getString(cursor.getColumnIndex(DBInterfaces.ORDERS.PRICE));
					String image = cursor.getString(cursor.getColumnIndex(DBInterfaces.ORDERS.IMAGE));
					int counter = cursor.getInt(cursor.getColumnIndex(DBInterfaces.ORDERS.QUANTITY));
					Log.v("dbq", " id " + id + " name " + name + " price " + price + " image " + image);

					Constants obj = new Constants();
					obj.ItemName = name;
					obj.ItemPrice = price;
					obj.ImgResId = image;
					obj.counter = counter;
					list.add(obj);
				}
				cursor.close();
			}
			db.close();
		}
		return list;
	}
}