package com.bykv.vk.openvk.preload.geckox.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b extends SQLiteOpenHelper {
    private static volatile b a;

    private b(Context r3, String r4) {
        super(r3, r4, null, 1);
    }

    public static b a(Context r5) {
        if (a != null) goto L25;
        monitor-enter(b.class);
    L21:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L19;
        Context r2 = r5.getApplicationContext();     // Catch: Throwable -> L21
        StringBuilder r3 = new StringBuilder("geckox_clean_statistic");     // Catch: Throwable -> L21
        if (TextUtils.isEmpty(com.bykv.vk.openvk.preload.geckox.utils.a.a) == true) goto L11;
    L10:
        String r6 = com.bykv.vk.openvk.preload.geckox.utils.a.a;     // Catch: Throwable -> L21
    L18:
        r3.append(r6);     // Catch: Throwable -> L21
        r3.append(".db");     // Catch: Throwable -> L21
        a = new b(r2, r3.toString());     // Catch: Throwable -> L21
        goto L19
    L11:
        String r4 = com.bykv.vk.openvk.preload.geckox.utils.a.a();     // Catch: Throwable -> L21
        com.bykv.vk.openvk.preload.geckox.utils.a.a = r4;     // Catch: Throwable -> L21
        if (TextUtils.isEmpty(r4) == false) goto L10;
        String r7 = com.bykv.vk.openvk.preload.geckox.utils.a.b();     // Catch: Throwable -> L21
        com.bykv.vk.openvk.preload.geckox.utils.a.a = r7;     // Catch: Throwable -> L21
        if (TextUtils.isEmpty(r7) == false) goto L10;
        r6 = com.bykv.vk.openvk.preload.geckox.utils.a.c(r5);     // Catch: Throwable -> L21
        com.bykv.vk.openvk.preload.geckox.utils.a.a = r6;     // Catch: Throwable -> L21
    L19:
        monitor-exit(b.class);     // Catch: Throwable -> L21
    L25:
        return a;
    }

    public final List<StatisticModel.PackageStatisticModel> a() {
        ArrayList r1 = new ArrayList();
        Cursor r2 = null;
        Cursor r3 = getWritableDatabase().query("geckox_clean_statistic", null, null, null, null, null, null);     // Catch: Exception -> L17
        if (r3 != null) goto L23;
        return r1;
    L23:
    L15:
        e = e;
        r2 = r3;
    L18:
        GeckoLogger.w("clean-channel", "get all statistic failed!", e);
        r3 = r2;
    L19:
        CloseableUtils.close(r3);
        return r1;
    L7:
        if (r3.moveToNext() == false) goto L13;
        String r0 = r3.getString(r3.getColumnIndex("access_key"));     // Catch: Exception -> L15
        String r4 = r3.getString(r3.getColumnIndex("channel"));     // Catch: Exception -> L15
        int r5 = r3.getInt(r3.getColumnIndex("clean_type"));     // Catch: Exception -> L15
        int r6 = r3.getInt(r3.getColumnIndex("status"));     // Catch: Exception -> L15
        long r7 = r3.getInt(r3.getColumnIndex("pkg_id"));     // Catch: Exception -> L15
        int r9 = r3.getInt(r3.getColumnIndex("err_code"));     // Catch: Exception -> L15
        String r10 = r3.getString(r3.getColumnIndex("err_msg"));     // Catch: Exception -> L15
        int r11 = r3.getInt(r3.getColumnIndex("clean_strategy"));     // Catch: Exception -> L15
        long r12 = r3.getLong(r3.getColumnIndex("clean_duration"));     // Catch: Exception -> L15
        StatisticModel.PackageStatisticModel r14 = new StatisticModel.PackageStatisticModel();     // Catch: Exception -> L15
        r14.accessKey = r0;     // Catch: Exception -> L15
        r14.channel = r4;     // Catch: Exception -> L15
        r14.statsType = Integer.valueOf(r6);     // Catch: Exception -> L15
        r14.id = Long.valueOf(r7);     // Catch: Exception -> L15
        if (r9 != 0) goto L11;
        String r8 = null;
    L12:
        r14.errCode = r8;     // Catch: Exception -> L15
        r14.errMsg = r10;     // Catch: Exception -> L15
        r14.cleanType = Integer.valueOf(r5);     // Catch: Exception -> L15
        r14.cleanDuration = Long.valueOf(r12);     // Catch: Exception -> L15
        r14.cleanStrategy = Integer.valueOf(r11);     // Catch: Exception -> L15
        r1.add(r14);     // Catch: Exception -> L15
        goto L23
    L11:
        r8 = String.valueOf(r9);     // Catch: Exception -> L15
        goto L12
    L13:
        getWritableDatabase().delete("geckox_clean_statistic", null, null);     // Catch: Exception -> L15
    L17:
        e = e;
        goto L18
    }

    final void a(String r3, String r4, int r5, int r6, long r7, int r9, String r10, long r11) {
        ContentValues r0 = new ContentValues();
        r0.put("access_key", r3);
        r0.put("channel", r4);
        r0.put("clean_type", Integer.valueOf(r5));
        r0.put("status", Integer.valueOf(r6));
        r0.put("pkg_id", Long.valueOf(r7));
        r0.put("err_code", Integer.valueOf(r9));
        r0.put("err_msg", r10);
        r0.put("clean_duration", Long.valueOf(r11));
        r0.put("clean_strategy", 1);
        getWritableDatabase().insert("geckox_clean_statistic", null, r0);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        GeckoLogger.w("clean-channel", "insert failed", e);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase r2) {
        r2.execSQL("create table if not exists geckox_clean_statistic (id integer primary key autoincrement,access_key text,channel text,clean_type integer,status integer,pkg_id integer,err_code integer,clean_strategy integer,clean_duration integer,err_msg text)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase r1, int r2, int r3) {
    }
}
