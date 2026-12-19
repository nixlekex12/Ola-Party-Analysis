package com.google.android.gms.internal.ads;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzefz extends SQLiteOpenHelper {
    private final Context zza;
    private final zzgge zzb;

    public zzefz(Context r4, zzgge r5) {
        zzbeg r0 = zzbep.zziv;
        super(r4, "AdMobOfflineBufferedPings.db", null, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).intValue());
        this.zza = r4;
        this.zzb = r5;
    }

    static /* synthetic */ Void zzb(com.google.android.gms.ads.internal.util.client.zzr r0, SQLiteDatabase r1) throws Exception {
        zzj(r1, r0);
        return null;
    }

    static /* synthetic */ void zzf(SQLiteDatabase r4, String r5, com.google.android.gms.ads.internal.util.client.zzr r6) {
        ContentValues r0 = new ContentValues();
        r0.put("event_state", 1);
        r4.update("offline_buffered_pings", r0, "gws_query_id = ?", new String[]{r5});
        zzj(r4, r6);
    }

    static final void zzi(SQLiteDatabase r2, String r3) {
        r2.delete("offline_buffered_pings", "gws_query_id = ? AND event_state = ?", new String[]{r3, Integer.toString(0)});
    }

    private static void zzj(SQLiteDatabase r11, com.google.android.gms.ads.internal.util.client.zzr r12) {
        r11.beginTransaction();
        Cursor r1 = r11.query("offline_buffered_pings", new String[]{RemoteMessageConst.Notification.URL}, "event_state = 1", null, null, null, "timestamp ASC", null);     // Catch: Throwable -> L15
        int r2 = r1.getCount();     // Catch: Throwable -> L15
        String[] r3 = new String[r2];     // Catch: Throwable -> L15
        int r4 = 0;
        int r5 = 0;
    L5:
        if (r1.moveToNext() == false) goto L10;
        int r6 = r1.getColumnIndex(RemoteMessageConst.Notification.URL);     // Catch: Throwable -> L15
        if (r6 == (-1)) goto L9;
        r3[r5] = r1.getString(r6);     // Catch: Throwable -> L15
    L9:
        r5 = r5 + 1;     // Catch: Throwable -> L15
        goto L5
    L10:
        r1.close();     // Catch: Throwable -> L15
        r11.delete("offline_buffered_pings", "event_state = ?", new String[]{Integer.toString(1)});     // Catch: Throwable -> L15
        r11.setTransactionSuccessful();     // Catch: Throwable -> L15
        r11.endTransaction();
    L12:
        if (r4 >= r2) goto L14;
        r12.zza(r3[r4]);
        r4 = r4 + 1;
        goto L12
    L14:
        return;
    L15:
        th = move-exception;
        r11.endTransaction();
        throw th;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase r2) {
        r2.execSQL("CREATE TABLE offline_buffered_pings (timestamp INTEGER PRIMARY_KEY, gws_query_id TEXT, url TEXT, event_state INTEGER)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase r1, int r2, int r3) {
        r1.execSQL("DROP TABLE IF EXISTS offline_buffered_pings");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase r1, int r2, int r3) {
        r1.execSQL("DROP TABLE IF EXISTS offline_buffered_pings");
    }

    final /* synthetic */ Void zza(zzegb r4, SQLiteDatabase r5) throws Exception {
        ContentValues r0 = new ContentValues();
        r0.put("timestamp", Long.valueOf(r4.zza));
        r0.put("gws_query_id", r4.zzb);
        r0.put(RemoteMessageConst.Notification.URL, r4.zzc);
        r0.put("event_state", Integer.valueOf(r4.zzd - 1));
        r5.insert("offline_buffered_pings", null, r0);
        com.google.android.gms.ads.internal.zzu.zzp();
        com.google.android.gms.ads.internal.util.zzbt r6 = com.google.android.gms.ads.internal.util.zzt.zzz(this.zza);
        if (r6 != null) goto L9;
    L8:
        return null;
    L9:
        r6.zze(ObjectWrapper.wrap(this.zza));     // Catch: RemoteException -> L6
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Failed to schedule offline ping sender.", e);
        goto L8
    }

    public final void zzc(final String r2) {
        zze(new zzefx(this, r2));
    }

    public final void zzd(final zzegb r2) {
        zze(new zzeft(this, r2));
    }

    final void zze(zzfkw r3) {
        Callable r0 = new zzefv(this);
        zzgft.zzr(this.zzb.zzb(r0), new zzefy(this, r3), this.zzb);
    }

    final void zzg(final SQLiteDatabase r2, final com.google.android.gms.ads.internal.util.client.zzr r3, final String r4) {
        Runnable r0 = new zzefw(r2, r4, r3);
        this.zzb.execute(r0);
    }

    public final void zzh(final com.google.android.gms.ads.internal.util.client.zzr r2, final String r3) {
        zze(new zzefu(this, r2, r3));
    }
}
