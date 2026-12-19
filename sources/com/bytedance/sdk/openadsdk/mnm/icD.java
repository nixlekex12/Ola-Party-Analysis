package com.bytedance.sdk.openadsdk.mnm;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    public static String pvs() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,url TEXT ,replaceholder INTEGER default 0, retry INTEGER default 0, ad_id TEXT , url_type INTEGER default 0, error_code TEXT ,error_msg TEXT )").toString();
    }

    public static void pvs(SQLiteDatabase r1) throws SQLException {
        r1.execSQL("ALTER TABLE trackurl ADD COLUMN ad_id TEXT ");
        r1.execSQL("ALTER TABLE trackurl ADD COLUMN error_code TEXT ");
        r1.execSQL("ALTER TABLE trackurl ADD COLUMN error_msg TEXT ");
        r1.execSQL("ALTER TABLE trackurl ADD COLUMN url_type INTEGER default 0");
    }
}
