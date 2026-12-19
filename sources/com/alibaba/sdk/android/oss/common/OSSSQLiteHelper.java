package com.alibaba.sdk.android.oss.common;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes.dex */
public class OSSSQLiteHelper extends SQLiteOpenHelper {
    public OSSSQLiteHelper(Context r4) {
        this(r4, "oss_android_sdk.db", null, 1);
    }

    public OSSSQLiteHelper(Context r1, String r2, SQLiteDatabase.CursorFactory r3, int r4) {
        super(r1, r2, r3, r4);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r2) {
        r2.execSQL("create table if not exists part_info(id INTEGER primary key,upload_id VARCHAR(255),num INTEGER,crc64 INTEGER,size INTEGER,etag VARCHAR(255))");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r1, int r2, int r3) {
    }
}
