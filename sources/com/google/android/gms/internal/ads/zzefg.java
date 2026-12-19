package com.google.android.gms.internal.ads;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes3.dex */
public final class zzefg {
    public static int zza(SQLiteDatabase r2, int r3) {
        int r0 = 0;
        if (r3 != 2) goto L5;
        return 0;
    L5:
        Cursor r4 = zzg(r2, r3);
        if (r4.getCount() <= 0) goto L8;
        r4.moveToNext();
        r0 = r4.getInt(r4.getColumnIndexOrThrow("value"));
    L8:
        r4.close();
        return r0;
    }

    public static long zzb(SQLiteDatabase r2, int r3) {
        Cursor r4 = zzg(r2, 2);
        if (r4.getCount() <= 0) goto L5;
        r4.moveToNext();
        long r0 = r4.getLong(r4.getColumnIndexOrThrow("value"));
    L6:
        r4.close();
        return r0;
    L5:
        r0 = 0;
        goto L6
    }

    public static void zzc(SQLiteDatabase r3, long r4, byte[] r6) {
        ContentValues r0 = new ContentValues();
        r0.put("timestamp", Long.valueOf(r4));
        r0.put("serialized_proto_data", r6);
        if (r3.update("offline_signal_contents", r0, "timestamp = ?", new String[]{String.valueOf(r4)}) != 0) goto L6;
        r3.insert("offline_signal_contents", null, r0);
        return;
    }

    public static void zzd(SQLiteDatabase r3) {
        zzh(r3, "failed_requests", 0);
        zzh(r3, "total_requests", 0);
        zzh(r3, "completed_requests", 0);
        ContentValues r0 = new ContentValues();
        r0.put("statistic_name", "last_successful_request_time");
        r0.put("value", 0L);
        r3.insert("offline_signal_statistics", null, r0);
    }

    public static void zze(SQLiteDatabase r2) {
        r2.delete("offline_signal_contents", null, null);
        zzi(r2, "failed_requests", 0);
        zzi(r2, "total_requests", 0);
        zzi(r2, "completed_requests", 0);
    }

    public static void zzf(SQLiteDatabase r4, boolean r5, boolean r6) {
        if (r6 == true) goto L7;
        String r7 = String.format("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = '%s'", new Object[]{"total_requests"});
    L5:
        r4.execSQL(r7);
        return;
    L7:
        r4.execSQL(String.format("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = '%s'", new Object[]{"completed_requests"}));
        if (r5 == true) goto L10;
        r7 = String.format("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = '%s'", new Object[]{"failed_requests"});
        goto L5
    }

    private static Cursor zzg(SQLiteDatabase r9, int r10) {
        String[] r3 = {"value"};
        String[] r5 = new String[1];
        if (r10 == 0) goto L10;
        if (r10 != 1) goto L6;
        r5[0] = "total_requests";
    L12:
        return r9.query("offline_signal_statistics", r3, "statistic_name = ?", r5, null, null, null);
    L6:
        if (r10 == 2) goto L8;
        r5[0] = "completed_requests";
        goto L12
    L8:
        r5[0] = "last_successful_request_time";
        goto L12
    L10:
        r5[0] = "failed_requests";
        goto L12
    }

    private static void zzh(SQLiteDatabase r1, String r2, int r3) {
        ContentValues r4 = new ContentValues();
        r4.put("statistic_name", r2);
        r4.put("value", 0);
        r1.insert("offline_signal_statistics", null, r4);
    }

    private static void zzi(SQLiteDatabase r3, String r4, int r5) {
        ContentValues r6 = new ContentValues();
        r6.put("value", 0);
        r3.update("offline_signal_statistics", r6, "statistic_name = ?", new String[]{r4});
    }
}
