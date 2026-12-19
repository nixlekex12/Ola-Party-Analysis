package com.bytedance.sdk.component.sUS.pvs.pvs.pvs;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.sUS.pvs.so;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class Jd extends SQLiteOpenHelper {
    final Context pvs;

    public Jd(Context r4) {
        super(r4, "ttadlog.db", null, 1);
        this.pvs = r4;
    }

    private void icD(SQLiteDatabase r5) {
        ArrayList<String> r0 = vG(r5);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L12;
        Iterator<String> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        r5.execSQL(String.format("DROP TABLE IF EXISTS %s ;", new Object[]{r1.next()}));
        goto L8
    L13:
        return;
    }

    private void pvs(SQLiteDatabase r2) {
        r2.execSQL(com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.pvs.icD(so.yiw().Jd().icD()));
        r2.execSQL(com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.Jd.vG(so.yiw().Jd().pvs()));
        r2.execSQL(com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.yiw.vG(so.yiw().Jd().Jd()));
        r2.execSQL(com.bytedance.sdk.component.sUS.pvs.pvs.pvs.pvs.sUS.pvs(so.yiw().Jd().NB()));
        r2.execSQL(com.bytedance.sdk.component.sUS.pvs.sUS.sUS.icD());
    }

    private ArrayList<String> vG(SQLiteDatabase r4) {
        ArrayList<String> r0 = new ArrayList();
        Cursor r5 = r4.rawQuery("select name from sqlite_master where type='table' order by name", null);     // Catch: Exception -> L14
        if (r5 == null) goto L13;
    L6:
        if (r5.moveToNext() == false) goto L12;
        String r1 = r5.getString(0);     // Catch: Exception -> L14
        if (r1.equals("android_metadata") == true) goto L6;
        if (r1.equals("sqlite_sequence") == true) goto L6;
        r0.add(r1);     // Catch: Exception -> L14
        goto L6
    L12:
        r5.close();     // Catch: Exception -> L14
    L13:
        return r0;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r1) {
        pvs(r1);     // Catch: Throwable -> L4
        return;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r1, int r2, int r3) {
        if (r2 <= r3) goto L5;
        icD(r1);     // Catch: Throwable -> L7
        pvs(r1);     // Catch: Throwable -> L7
        return;
    L5:
        pvs(r1);     // Catch: Throwable -> L7
        return;
    }
}
