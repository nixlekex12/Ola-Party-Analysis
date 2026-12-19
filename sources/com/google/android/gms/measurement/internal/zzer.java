package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzer extends zzf {
    private final zzeq zza;
    private boolean zzb;

    zzer(zzgi r3) {
        super(r3);
        Context r0 = this.zzs.zzav();
        this.zzs.zzf();
        this.zza = new zzeq(this, r0, "google_app_measurement_local.db");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v9 */
    @WorkerThread
    private final boolean zzq(int r17, byte[] r18) {
        zzg();
        ?? r2 = 0;
        if (this.zzb == false) goto L5;
        return false;
    L5:
        ContentValues r3 = new ContentValues();
        r3.put("type", Integer.valueOf(r17));
        r3.put("entry", r18);
        this.zzs.zzf();
        int r4 = 5;
        int r5 = 0;
        int r6 = 5;
    L6:
        if (r5 >= r4) goto L81;
        ?? r8 = 0;
        r8 = 0;
        r8 = 0;
        SQLiteDatabase r9 = null;
        r9 = null;
        SQLiteDatabase r10 = zzh();     // Catch: Throwable -> L44 SQLiteException -> L46 SQLiteDatabaseLockedException -> L57 SQLiteFullException -> L65
        if (r10 == null) goto L10;
        r10.beginTransaction();     // Catch: Throwable -> L36 SQLiteException -> L38 SQLiteFullException -> L41 SQLiteDatabaseLockedException -> L83
        ?? r11 = r10.rawQuery("select count(1) from messages", null);     // Catch: Throwable -> L36 SQLiteException -> L38 SQLiteFullException -> L41 SQLiteDatabaseLockedException -> L83
        long r12 = 0;
        if (r11 == 0) goto L26;
    L35:
        r8 = r11;
    L23:
        e = e;
    L43:
        r9 = r10;
        ?? r13 = r11;
    L67:
        this.zzs.zzaz().zzd().zzb("Error writing entry; local database full", e);     // Catch: Throwable -> L73
        this.zzb = true;     // Catch: Throwable -> L73
        if (r13 == 0) goto L70;
        r13.close();
    L70:
        if (r9 == null) goto L72;
    L71:
        r9.close();
    L72:
        r5 = r5 + 1;
        r2 = 0;
        r4 = 5;
    L21:
        e = e;
    L40:
        r9 = r10;
        r11 = r11;
    L48:
        if (r9 != null) goto L85;
    L52:
        this.zzs.zzaz().zzd().zzb("Error writing entry to local database", e);     // Catch: Throwable -> L73
        this.zzb = true;     // Catch: Throwable -> L73
        if (r11 == 0) goto L55;
        r11.close();
    L55:
        if (r9 == null) goto L72;
    L85:
        if (r9.inTransaction() == false) goto L52;
        r9.endTransaction();     // Catch: Throwable -> L73
    L73:
        th = th;
        r10 = r9;
    L75:
        r8 = r11;
    L76:
        if (r8 == 0) goto L78;
        r8.close();
    L78:
        if (r10 == null) goto L80;
        r10.close();
    L80:
        throw th;
    L19:
        th = th;
        goto L75
    L16:
        if (r11.moveToFirst() == false) goto L26;
        r12 = r11.getLong(r2);     // Catch: Throwable -> L19 SQLiteException -> L21 SQLiteFullException -> L23 SQLiteDatabaseLockedException -> L35
    L26:
        if (r12 < 100000) goto L30;
        this.zzs.zzaz().zzd().zza("Data loss, local db full");     // Catch: Throwable -> L19 SQLiteException -> L21 SQLiteFullException -> L23 SQLiteDatabaseLockedException -> L35
        long r14 = (100000 - r12) + 1;     // Catch: Throwable -> L19 SQLiteException -> L21 SQLiteFullException -> L23 SQLiteDatabaseLockedException -> L35
        String[] r7 = new String[1];     // Catch: Throwable -> L19 SQLiteException -> L21 SQLiteFullException -> L23 SQLiteDatabaseLockedException -> L35
        r7[r2] = Long.toString(r14);     // Catch: Throwable -> L19 SQLiteException -> L21 SQLiteFullException -> L23 SQLiteDatabaseLockedException -> L35
        long r15 = r10.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", r7);     // Catch: Throwable -> L19 SQLiteException -> L21 SQLiteFullException -> L23 SQLiteDatabaseLockedException -> L35
        if (r15 == r14) goto L30;
        this.zzs.zzaz().zzd().zzd("Different delete count than expected in local db. expected, received, difference", Long.valueOf(r14), Long.valueOf(r15), Long.valueOf(r14 - r15));     // Catch: Throwable -> L19 SQLiteException -> L21 SQLiteFullException -> L23 SQLiteDatabaseLockedException -> L35
    L30:
        r10.insertOrThrow("messages", null, r3);     // Catch: Throwable -> L19 SQLiteException -> L21 SQLiteFullException -> L23 SQLiteDatabaseLockedException -> L35
        r10.setTransactionSuccessful();     // Catch: Throwable -> L19 SQLiteException -> L21 SQLiteFullException -> L23 SQLiteDatabaseLockedException -> L35
        r10.endTransaction();     // Catch: Throwable -> L19 SQLiteException -> L21 SQLiteFullException -> L23 SQLiteDatabaseLockedException -> L35
    L31:
        if (r11 == 0) goto L33;
        r11.close();
    L33:
        r10.close();
        return true;
    L10:
        this.zzb = true;     // Catch: Throwable -> L36 SQLiteException -> L38 SQLiteFullException -> L41 SQLiteDatabaseLockedException -> L83
        return r2;
    L41:
        e = e;
        r11 = 0;
    L38:
        e = e;
        r11 = 0;
    L84:
        SystemClock.sleep(r6);     // Catch: Throwable -> L36
        r6 = r6 + 20;
        if (r8 == 0) goto L63;
        r8.close();
    L63:
        if (r10 == null) goto L72;
        r10.close();
    L36:
        th = th;
        goto L76
    L57:
        r10 = null;
    L65:
        e = e;
        r13 = 0;
    L46:
        e = e;
        r11 = 0;
    L44:
        th = th;
        r10 = null;
        goto L76
    L81:
        this.zzs.zzaz().zzj().zza("Failed to write entry to local database");
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zzf() {
        return false;
    }

    @VisibleForTesting
    @WorkerThread
    final SQLiteDatabase zzh() throws SQLiteException {
        if (this.zzb == false) goto L5;
        return null;
    L5:
        SQLiteDatabase r0 = this.zza.getWritableDatabase();
        if (r0 != null) goto L9;
        this.zzb = true;
        return null;
    L9:
        return r0;
    }

    public final List zzi(int r23) {
        zzg();
        Cursor r4 = null;
        if (this.zzb == false) goto L5;
        return null;
    L5:
        ArrayList r5 = new ArrayList();
        if (zzl() == false) goto L172;
        int r8 = 0;
        int r9 = 5;
    L8:
        if (r8 >= 5) goto L170;
        SQLiteDatabase r15 = zzh();     // Catch: Throwable -> L134 SQLiteException -> L136 SQLiteDatabaseLockedException -> L147 SQLiteFullException -> L155
        if (r15 != null) goto L196;
        this.zzb = true;     // Catch: Throwable -> L120 SQLiteException -> L123 SQLiteDatabaseLockedException -> L127 SQLiteFullException -> L130
    L127:
        SQLiteDatabase r14 = r15;
    L128:
        Cursor r11 = null;
    L129:
        SQLiteDatabase r16 = r14;
    L149:
        SystemClock.sleep(r9);     // Catch: Throwable -> L163
        r9 = r9 + 20;
        if (r11 == null) goto L153;
        r11.close();
    L153:
        if (r16 == null) goto L162;
    L154:
        r16.close();
    L162:
        r8 = r8 + 1;
    L130:
        e = e;
        r14 = r15;
    L132:
        r11 = null;
    L133:
        r16 = r14;
    L157:
        this.zzs.zzaz().zzd().zzb("Error reading entries from local database", e);     // Catch: Throwable -> L163
        this.zzb = true;     // Catch: Throwable -> L163
        if (r11 == null) goto L160;
        r11.close();
    L160:
        if (r16 == null) goto L162;
    L123:
        e = e;
        r14 = r15;
    L125:
        r11 = null;
    L126:
        r16 = r14;
    L138:
        if (r16 != null) goto L183;
    L142:
        this.zzs.zzaz().zzd().zzb("Error reading entries from local database", e);     // Catch: Throwable -> L163
        this.zzb = true;     // Catch: Throwable -> L163
        if (r11 == null) goto L145;
        r11.close();
    L145:
        if (r16 == null) goto L162;
    L183:
        if (r16.inTransaction() == false) goto L142;
        r16.endTransaction();     // Catch: Throwable -> L163
    L163:
        th = th;
        r4 = r11;
    L165:
        if (r4 == null) goto L167;
        r4.close();
    L167:
        if (r16 == null) goto L169;
        r16.close();
    L169:
        throw th;
    L120:
        th = th;
        r14 = r15;
    L122:
        r16 = r14;
        goto L165
    L13:
        return null;
    L196:
        r15.beginTransaction();     // Catch: Throwable -> L120 SQLiteException -> L123 SQLiteDatabaseLockedException -> L127 SQLiteFullException -> L130
        Cursor r12 = r15.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");     // Catch: Throwable -> L106
        long r20 = -1;
        if (r12.moveToFirst() == false) goto L22;
        long r13 = r12.getLong(0);     // Catch: Throwable -> L104
        r12.close();     // Catch: Throwable -> L97 SQLiteException -> L99 SQLiteDatabaseLockedException -> L101 SQLiteFullException -> L102
    L24:
        if (r13 == (-1)) goto L26;
        String r17 = "rowid<?";
        String[] r18 = {String.valueOf(r13)};     // Catch: Throwable -> L97 SQLiteException -> L99 SQLiteDatabaseLockedException -> L101 SQLiteFullException -> L102
    L27:
        r11 = r15.query("messages", new String[]{"rowid", "type", "entry"}, r17, r18, null, null, "rowid asc", Integer.toString(100));     // Catch: Throwable -> L97 SQLiteException -> L99 SQLiteDatabaseLockedException -> L101 SQLiteFullException -> L102
    L189:
    L94:
        r14 = r15;
    L95:
        e = e;
        r14 = r15;
    L92:
        e = e;
        r14 = r15;
    L89:
        th = th;
        r14 = r15;
    L91:
        r4 = r11;
        goto L122
    L29:
        if (r11.moveToNext() == false) goto L76;
        r20 = r11.getLong(0);     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
        int r0 = r11.getInt(1);     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
        byte[] r19 = r11.getBlob(2);     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
        if (r0 == 0) goto L32;
        if (r0 == 1) goto L45;
        if (r0 == 2) goto L58;
        if (r0 != 3) goto L74;
        zzew r1 = this.zzs.zzaz().zzk();     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
        String r110 = "Skipping app launch break";
    L73:
        r1.zza(r110);     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
        goto L189
    L74:
        r1 = this.zzs.zzaz().zzd();     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
        r110 = "Unknown record type in local database";
        goto L73
    L58:
        Parcel r111 = Parcel.obtain();     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
        r111.unmarshall(r19, 0, r19.length);     // Catch: Throwable -> L62 SafeParcelReader.ParseException -> L64
        r111.setDataPosition(0);     // Catch: Throwable -> L62 SafeParcelReader.ParseException -> L64
        SafeParcelable r2 = (zzab) zzab.CREATOR.createFromParcel(r111);     // Catch: Throwable -> L62 SafeParcelReader.ParseException -> L64
        r111.recycle();     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
    L66:
        if (r2 == null) goto L189;
    L36:
        r5.add(r2);     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
        goto L189
    L62:
        th = move-exception;
        r111.recycle();     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
        throw th;     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
    L64:
        this.zzs.zzaz().zzd().zza("Failed to load conditional user property from local database");     // Catch: Throwable -> L62
        r111.recycle();     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
        r2 = null;
        goto L66
    L45:
        Parcel r112 = Parcel.obtain();     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
        r112.unmarshall(r19, 0, r19.length);     // Catch: Throwable -> L49 SafeParcelReader.ParseException -> L51
        r112.setDataPosition(0);     // Catch: Throwable -> L49 SafeParcelReader.ParseException -> L51
        r2 = (zzll) zzll.CREATOR.createFromParcel(r112);     // Catch: Throwable -> L49 SafeParcelReader.ParseException -> L51
        r112.recycle();     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
    L53:
        if (r2 == null) goto L189;
    L49:
        th = move-exception;
        r112.recycle();     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
        throw th;     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
    L51:
        this.zzs.zzaz().zzd().zza("Failed to load user property from local database");     // Catch: Throwable -> L49
        r112.recycle();     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
        r2 = null;
        goto L53
    L32:
        Parcel r113 = Parcel.obtain();     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
        r113.unmarshall(r19, 0, r19.length);     // Catch: Throwable -> L38 SafeParcelReader.ParseException -> L40
        r113.setDataPosition(0);     // Catch: Throwable -> L38 SafeParcelReader.ParseException -> L40
        r2 = (zzav) zzav.CREATOR.createFromParcel(r113);     // Catch: Throwable -> L38 SafeParcelReader.ParseException -> L40
    L34:
        r113.recycle();     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
        if (r2 == null) goto L189;
    L38:
        th = move-exception;
        r113.recycle();     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
        throw th;     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
    L40:
        this.zzs.zzaz().zzd().zza("Failed to load event from local database");     // Catch: Throwable -> L38
        r113.recycle();     // Catch: Throwable -> L89 SQLiteException -> L92 SQLiteDatabaseLockedException -> L94 SQLiteFullException -> L95
        goto L189
    L76:
        r14 = r15;
    L87:
        e = e;
    L85:
        e = e;
    L83:
        th = th;
        goto L91
    L78:
        if (r14.delete("messages", "rowid <= ?", new String[]{Long.toString(r20)}) >= r5.size()) goto L80;
        this.zzs.zzaz().zzd().zza("Fewer entries removed from local database than expected");     // Catch: Throwable -> L83 SQLiteException -> L85 SQLiteFullException -> L87 SQLiteDatabaseLockedException -> L173
    L80:
        r14.setTransactionSuccessful();     // Catch: Throwable -> L83 SQLiteException -> L85 SQLiteFullException -> L87 SQLiteDatabaseLockedException -> L173
        r14.endTransaction();     // Catch: Throwable -> L83 SQLiteException -> L85 SQLiteFullException -> L87 SQLiteDatabaseLockedException -> L173
        goto L129
    L81:
        r11.close();
        r14.close();
        return r5;
    L26:
        r17 = null;
        r18 = null;
    L101:
        r14 = r15;
    L102:
        e = e;
        r14 = r15;
    L99:
        e = e;
        r14 = r15;
    L97:
        th = th;
        r14 = r15;
        goto L122
    L22:
        r12.close();     // Catch: Throwable -> L97 SQLiteException -> L99 SQLiteDatabaseLockedException -> L101 SQLiteFullException -> L102
        r13 = -1;
    L104:
        th = th;
        r14 = r15;
    L111:
        if (r12 != null) goto L194;
    L113:
        throw th;     // Catch: Throwable -> L114 SQLiteException -> L116 SQLiteFullException -> L118 SQLiteDatabaseLockedException -> L174
    L118:
        e = e;
    L116:
        e = e;
    L114:
        th = th;
        goto L122
    L194:
        r12.close();     // Catch: Throwable -> L114 SQLiteException -> L116 SQLiteFullException -> L118 SQLiteDatabaseLockedException -> L174
    L106:
        th = th;
        r14 = r15;
    L110:
        r12 = null;
    L108:
        th = th;
        r14 = r15;
        goto L110
    L147:
        r11 = null;
        r16 = null;
    L155:
        e = e;
        r11 = null;
        r16 = null;
    L136:
        e = e;
        r11 = null;
        r16 = null;
    L134:
        th = th;
        r16 = null;
        goto L165
    L170:
        this.zzs.zzaz().zzk().zza("Failed to read events from database in reasonable time");
        return null;
    L172:
        return r5;
    }

    @WorkerThread
    public final void zzj() {
        zzg();
        SQLiteDatabase r0 = zzh();     // Catch: SQLiteException -> L9
        if (r0 == null) goto L14;
        int r1 = r0.delete("messages", null, null);     // Catch: SQLiteException -> L9
        if (r1 <= 0) goto L15;
        this.zzs.zzaz().zzj().zzb("Reset local analytics data. records", Integer.valueOf(r1));     // Catch: SQLiteException -> L9
        return;
    L15:
        return;
    L14:
        return;
    L9:
        e = move-exception;
        this.zzs.zzaz().zzd().zzb("Error resetting local analytics data. error", e);
    }

    @WorkerThread
    public final boolean zzk() {
        return zzq(3, new byte[0]);
    }

    @VisibleForTesting
    final boolean zzl() {
        Context r0 = this.zzs.zzav();
        this.zzs.zzf();
        return r0.getDatabasePath("google_app_measurement_local.db").exists();
    }

    @WorkerThread
    public final boolean zzm() {
        zzg();
        if (this.zzb == false) goto L6;
        return false;
    L6:
        if (zzl() == false) goto L42;
        int r3 = 0;
        int r4 = 5;
    L8:
        if (r3 >= 5) goto L41;
        SQLiteDatabase r5 = null;
        SQLiteDatabase r6 = zzh();     // Catch: Throwable -> L17 SQLiteException -> L19 SQLiteFullException -> L21 SQLiteDatabaseLockedException -> L30
        if (r6 != null) goto L14;
        this.zzb = true;     // Catch: Throwable -> L17 SQLiteException -> L19 SQLiteFullException -> L21 SQLiteDatabaseLockedException -> L30
        return false;
    L14:
        r6.beginTransaction();     // Catch: Throwable -> L17 SQLiteException -> L19 SQLiteFullException -> L21 SQLiteDatabaseLockedException -> L30
        r6.delete("messages", "type == ?", new String[]{Integer.toString(3)});     // Catch: Throwable -> L17 SQLiteException -> L19 SQLiteFullException -> L21 SQLiteDatabaseLockedException -> L30
        r6.setTransactionSuccessful();     // Catch: Throwable -> L17 SQLiteException -> L19 SQLiteFullException -> L21 SQLiteDatabaseLockedException -> L30
        r6.endTransaction();     // Catch: Throwable -> L17 SQLiteException -> L19 SQLiteFullException -> L21 SQLiteDatabaseLockedException -> L30
        r6.close();
        return true;
    L30:
        SystemClock.sleep(r4);     // Catch: Throwable -> L17
        r4 = r4 + 20;
        if (0 == 0) goto L37;
    L33:
        r5.close();
    L37:
        r3 = r3 + 1;
    L21:
        e = move-exception;
        this.zzs.zzaz().zzd().zzb("Error deleting app launch break from local database", e);     // Catch: Throwable -> L17
        this.zzb = true;     // Catch: Throwable -> L17
        if (0 == 0) goto L37;
    L19:
        e = move-exception;
        if (0 != 0) goto L43;
    L27:
        this.zzs.zzaz().zzd().zzb("Error deleting app launch break from local database", e);     // Catch: Throwable -> L17
        this.zzb = true;     // Catch: Throwable -> L17
        if (0 == 0) goto L37;
    L43:
        if (r5.inTransaction() == false) goto L27;
        r5.endTransaction();     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        if (0 == 0) goto L40;
        r5.close();
    L40:
        throw th;
    L41:
        this.zzs.zzaz().zzk().zza("Error deleting app launch break from local database in reasonable time");
    L42:
        return false;
    }

    public final boolean zzn(zzab r3) {
        byte[] r4 = this.zzs.zzv().zzao(r3);
        if (r4.length <= 131072) goto L7;
        this.zzs.zzaz().zzh().zza("Conditional user property too long for local database. Sending directly to service");
        return false;
    L7:
        return zzq(2, r4);
    }

    public final boolean zzo(zzav r4) {
        Parcel r0 = Parcel.obtain();
        zzaw.zza(r4, r0, 0);
        byte[] r5 = r0.marshall();
        r0.recycle();
        if (r5.length <= 131072) goto L7;
        this.zzs.zzaz().zzh().zza("Event is too long for local database. Sending event directly to service");
        return false;
    L7:
        return zzq(0, r5);
    }

    public final boolean zzp(zzll r4) {
        Parcel r0 = Parcel.obtain();
        zzlm.zza(r4, r0, 0);
        byte[] r5 = r0.marshall();
        r0.recycle();
        if (r5.length <= 131072) goto L7;
        this.zzs.zzaz().zzh().zza("User property too long for local database. Sending directly to service");
        return false;
    L7:
        return zzq(1, r5);
    }
}
