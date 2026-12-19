package com.tradplus.ads.base.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes4.dex */
public class TradPlusDB {
    private DBHelper dbHelper;

    private static class DBHelper extends SQLiteOpenHelper {
        public DBHelper(Context r1, String r2, SQLiteDatabase.CursorFactory r3, int r4) {
            super(r1, r2, r3, r4);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase r1) {
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase r1) {
            r1.enableWriteAheadLogging();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase r1, int r2, int r3) {
        }
    }

    TradPlusDB(Context r5) {
        this.dbHelper = new DBHelper(r5, "tradplus.db", null, 1);
    }

    SQLiteDatabase getDatabase() {
        return this.dbHelper.getWritableDatabase();
    }
}
