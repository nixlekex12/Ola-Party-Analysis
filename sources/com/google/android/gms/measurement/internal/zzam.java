package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class zzam {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v2 */
    @WorkerThread
    static void zza(zzey r14, SQLiteDatabase r15, String r16, String r17, String r18, String[] r19) throws SQLiteException {
        if (r14 == null) goto L52;
        int r12 = 0;
        ?? r13 = 0;
        Cursor r1 = r15.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{r16}, null, null, null);     // Catch: Throwable -> L12 SQLiteException -> L14
        boolean r0 = r1.moveToFirst();     // Catch: SQLiteException -> L10 Throwable -> L46
        r1.close();
        if (r0 == true) goto L59;
    L19:
        r15.execSQL(r17);
    L59:
        HashSet r2 = new HashSet();     // Catch: SQLiteException -> L43
        Cursor r3 = r15.rawQuery("SELECT * FROM " + r16 + " LIMIT 0", null);     // Catch: SQLiteException -> L43
        Collections.addAll(r2, r3.getColumnNames());     // Catch: Throwable -> L40
        r3.close();     // Catch: SQLiteException -> L43
        String[] r4 = r18.split(",");     // Catch: SQLiteException -> L43
        int r5 = r4.length;     // Catch: SQLiteException -> L43
        int r6 = 0;
    L23:
        if (r6 >= r5) goto L29;
        String r7 = r4[r6];     // Catch: SQLiteException -> L43
        if (r2.remove(r7) == false) goto L28;
        r6 = r6 + 1;     // Catch: SQLiteException -> L43
        goto L23
    L28:
        throw new SQLiteException("Table " + r16 + " is missing required column: " + r7);     // Catch: SQLiteException -> L43
    L29:
        if (r19 == null) goto L37;
    L31:
        if (r12 >= r19.length) goto L37;
        if (r2.remove(r19[r12]) == true) goto L35;
        r15.execSQL(r19[r12 + 1]);     // Catch: SQLiteException -> L43
    L35:
        r12 = r12 + 2;     // Catch: SQLiteException -> L43
    L37:
        if (r2.isEmpty() == true) goto L66;
        r14.zzk().zzc("Table has extra columns. table, columns", r16, TextUtils.join(", ", r2));     // Catch: SQLiteException -> L43
        return;
    L66:
        return;
    L40:
        th = move-exception;
        r3.close();     // Catch: SQLiteException -> L43
        throw th;     // Catch: SQLiteException -> L43
    L43:
        e = move-exception;
        r14.zzd().zzb("Failed to verify columns on table that was just created", r16);
        throw e;
    L10:
        e = e;
    L16:
        r14.zzk().zzc("Error querying for table", r16, e);     // Catch: Throwable -> L46
        if (r1 == null) goto L19;
        r1.close();
        goto L19
    L46:
        th = th;
        r13 = r17;
    L48:
        if (r13 == 0) goto L50;
        r13.close();
    L50:
        throw th;
    L14:
        e = e;
        r1 = null;
    L12:
        th = th;
        goto L48
    L52:
        throw new IllegalArgumentException("Monitor must not be null");
    }

    static void zzb(zzey r3, SQLiteDatabase r4) {
        if (r3 == null) goto L17;
        File r0 = new File(r4.getPath());
        if (r0.setReadable(false, false) == true) goto L7;
        r3.zzk().zza("Failed to turn off database read permission");
    L7:
        if (r0.setWritable(false, false) == true) goto L10;
        r3.zzk().zza("Failed to turn off database write permission");
    L10:
        if (r0.setReadable(true, true) == true) goto L13;
        r3.zzk().zza("Failed to turn on database read permission for owner");
    L13:
        if (r0.setWritable(true, true) == true) goto L18;
        r3.zzk().zza("Failed to turn on database write permission for owner");
        return;
    L18:
        return;
    L17:
        throw new IllegalArgumentException("Monitor must not be null");
    }
}
