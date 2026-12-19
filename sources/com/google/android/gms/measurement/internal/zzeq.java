package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
final class zzeq extends SQLiteOpenHelper {
    final /* synthetic */ zzer zza;

    zzeq(zzer r2, Context r3, String r4) {
        this.zza = r2;
        super(r3, "google_app_measurement_local.db", null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    @WorkerThread
    public final SQLiteDatabase getWritableDatabase() throws SQLiteException {
        return super.getWritableDatabase();
    L12:
        e = move-exception;
        throw e;
    L4:
        this.zza.zzs.zzaz().zzd().zza("Opening the local database failed, dropping and recreating it");
        this.zza.zzs.zzf();
        if (this.zza.zzs.zzav().getDatabasePath("google_app_measurement_local.db").delete() == true) goto L14;
        this.zza.zzs.zzaz().zzd().zzb("Failed to delete corrupted local db file", "google_app_measurement_local.db");
    L14:
        return super.getWritableDatabase();
    L9:
        e = move-exception;
        this.zza.zzs.zzaz().zzd().zzb("Failed to open local database. Events will bypass local storage", e);
        return null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    @WorkerThread
    public final void onCreate(SQLiteDatabase r2) {
        zzam.zzb(this.zza.zzs.zzaz(), r2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    @WorkerThread
    public final void onDowngrade(SQLiteDatabase r1, int r2, int r3) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    @WorkerThread
    public final void onOpen(SQLiteDatabase r8) {
        zzam.zza(this.zza.zzs.zzaz(), r8, "messages", "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)", "type,entry", null);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    @WorkerThread
    public final void onUpgrade(SQLiteDatabase r1, int r2, int r3) {
    }
}
