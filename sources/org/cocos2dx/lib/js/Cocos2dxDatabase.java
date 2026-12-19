package org.cocos2dx.lib.js;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.io.File;
import java.io.IOException;
import org.cocos2dx.lib.Log;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxDatabase {
    private SQLiteDatabase mDatabase;
    private String mDatabaseName;
    private String mTableName;

    public Cocos2dxDatabase() {
    }

    private boolean checkStorage(int r3) {
        File r0 = new File(Cocos2dxHelper.getCocos2dxWritablePath(r3) + this.mDatabaseName);
        if (r0.exists() == true) goto L18;
        r0.createNewFile();     // Catch: IOException -> L6
    L6:
        e = move-exception;
        e.printStackTrace();
        return false;
    L18:
        this.mDatabase = SQLiteDatabase.openOrCreateDatabase(r0, null);     // Catch: Exception -> L13
        return createSQLTable();
    L13:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    private boolean createSQLTable() {
        this.mDatabase.execSQL("CREATE TABLE IF NOT EXISTS " + this.mTableName + "(key TEXT PRIMARY KEY,value TEXT);");     // Catch: SQLException -> L4
        return true;
    L4:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public void clear() {
        this.mDatabase.execSQL("delete from " + this.mTableName);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    public void destory() {
        if (this.mDatabase == null) goto L5;
        Log.i("Cocos2dxDatabase", "destroy, close DB");
        this.mDatabase.close();
        this.mDatabase = null;
        return;
    L5:
        Log.w("Cocos2dxDatabase", "destroy, mDatabase is null");
    }

    public String getAllData() {
        JSONObject r0 = new JSONObject();
        Cursor r1 = this.mDatabase.rawQuery("select key,value from " + this.mTableName, null);     // Catch: Exception -> L9
        int r2 = r1.getColumnIndex("key");     // Catch: Exception -> L9
        int r3 = r1.getColumnIndex("value");     // Catch: Exception -> L9
    L5:
        if (r1.moveToNext() == false) goto L7;
        r0.put(r1.getString(r2), r1.getString(r3));     // Catch: Exception -> L9
        goto L5
    L7:
        r1.close();     // Catch: Exception -> L9
    L12:
        return r0.toString();
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L12
    }

    public String getItem(String r6) {
        String r0 = null;
        Cursor r7 = this.mDatabase.rawQuery("select value from " + this.mTableName + " where key=?", new String[]{r6});     // Catch: Exception -> L11
    L5:
        if (r7.moveToNext() == false) goto L9;
        if (r0 != null) goto L7;
        r0 = r7.getString(r7.getColumnIndex("value"));     // Catch: Exception -> L11
        goto L5
    L7:
        Log.e("Cocos2dxDatabase", "The key contains more than one value.");     // Catch: Exception -> L11
    L9:
        r7.close();     // Catch: Exception -> L11
    L13:
        return r0;
    L11:
        e = move-exception;
        e.printStackTrace();
        goto L13
    }

    public String getKey(int r5) {
        String r0 = null;
        Cursor r1 = this.mDatabase.rawQuery("select key from " + this.mTableName + " order by rowid asc", null);     // Catch: Exception -> L17
        if (r5 >= 0) goto L6;
    L16:
        return null;
    L6:
        if (r5 >= r1.getCount()) goto L16;
        int r2 = 0;
    L10:
        if (r1.moveToNext() == false) goto L14;
        if (r2 == r5) goto L12;
        r2 = r2 + 1;     // Catch: Exception -> L17
        goto L10
    L12:
        r0 = r1.getString(r1.getColumnIndex("key"));     // Catch: Exception -> L17
    L14:
        r1.close();     // Catch: Exception -> L17
    L19:
        return r0;
    L17:
        e = move-exception;
        e.printStackTrace();
        goto L19
    }

    public int getLength() {
        int r0 = 0;
        Cursor r1 = this.mDatabase.rawQuery("select count(*) as nums from " + this.mTableName, null);     // Catch: Exception -> L8
        if (r1.moveToNext() == false) goto L6;
        r0 = r1.getInt(r1.getColumnIndex("nums"));     // Catch: Exception -> L8
    L6:
        r1.close();     // Catch: Exception -> L8
    L10:
        return r0;
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }

    public boolean init(int r1, String r2, String r3) {
        this.mDatabaseName = r2;
        this.mTableName = r3;
        return checkStorage(r1);
    }

    public void removeItem(String r5) {
        this.mDatabase.execSQL("delete from " + this.mTableName + " where key=?", new Object[]{r5});     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    public void setItem(String r5, String r6) {
        this.mDatabase.execSQL("replace into " + this.mTableName + "(key,value)values(?,?)", new Object[]{r5, r6});     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }
}
