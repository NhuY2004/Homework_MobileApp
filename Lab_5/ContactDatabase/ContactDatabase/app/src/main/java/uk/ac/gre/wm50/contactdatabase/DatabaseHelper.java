package uk.ac.gre.wm50.contactdatabase;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "details_db";
    public static final String TABLE_NAME = "details";

    public static final String ID_COLUMN = "person_id";
    public static final String NAME_COLUMN = "name";
    public static final String DOB_COLUMN = "dob";
    public static final String EMAIL_COLUMN = "email";

    private final SQLiteDatabase database;

    private static final String DATABASE_CREATE = String.format(
      "CREATE TABLE %s (" +
      "   %s INTEGER PRIMARY KEY AUTOINCREMENT, " +
      "   %s TEXT, " +
      "   %s TEXT, " +
      "   %s TEXT)",
      TABLE_NAME, ID_COLUMN, NAME_COLUMN, DOB_COLUMN, EMAIL_COLUMN);

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
        database = getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(DATABASE_CREATE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);

        Log.v(this.getClass().getName(), DATABASE_NAME + " database upgrade to version " +
                newVersion + " - old data lost");
        onCreate(db);
    }

    public long insertDetails(String name, String dob, String email) {
        ContentValues rowValues = new ContentValues();

        rowValues.put(NAME_COLUMN, name);
        rowValues.put(DOB_COLUMN, dob);
        rowValues.put(EMAIL_COLUMN, email);

        return database.insertOrThrow(TABLE_NAME, null, rowValues);
    }

    public String getDetails() {
        Cursor results = database.query(TABLE_NAME,
                new String[] {ID_COLUMN, NAME_COLUMN, DOB_COLUMN, EMAIL_COLUMN},
                null, null, null, null, NAME_COLUMN);

        StringBuilder resultText = new StringBuilder();

        if (results != null) {
            try {
                if (results.moveToFirst()) {
                    do {
                        int id = results.getInt(results.getColumnIndexOrThrow(ID_COLUMN));
                        String name = results.getString(results.getColumnIndexOrThrow(NAME_COLUMN));
                        String dob = results.getString(results.getColumnIndexOrThrow(DOB_COLUMN));
                        String email = results.getString(results.getColumnIndexOrThrow(EMAIL_COLUMN));

                        resultText.append(id).append(" ")
                                  .append(name).append(" ")
                                  .append(dob).append(" ")
                                  .append(email).append("\n");
                    } while (results.moveToNext());
                }
            } finally {
                results.close();
            }
        }

        return resultText.toString();
    }
}
