package com.bykv.vk.openvk.component.video.pvs.icD.icD;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes.dex */
public class Jd extends SQLiteOpenHelper {
    public Jd(Context r4) {
        super(r4, "tt_open_sdk_video.db", null, 3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r2) {
        r2.execSQL("CREATE TABLE IF NOT EXISTS video_http_header_t(_id INTEGER PRIMARY KEY AUTOINCREMENT,key TEXT,mime TEXT,contentLength INTEGER,flag INTEGER,extra TEXT)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r2, int r3, int r4) {
        if (r3 != 1) goto L7;
        r2.execSQL("ALTER TABLE video_http_header_t ADD COLUMN flag INTEGER DEFAULT 0");
        r2.execSQL("ALTER TABLE video_http_header_t ADD COLUMN extra TEXT DEFAULT ''");
        return;
    L7:
        if (r3 != 2) goto L10;
        r2.execSQL("ALTER TABLE video_http_header_t ADD COLUMN extra TEXT DEFAULT ''");
        return;
    L10:
        r2.execSQL("DROP TABLE IF EXISTS video_http_header_t");
        onCreate(r2);
    }
}
