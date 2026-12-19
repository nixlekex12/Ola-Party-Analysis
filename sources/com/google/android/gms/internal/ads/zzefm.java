package com.google.android.gms.internal.ads;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzefm {
    private final zzbdm zza;
    private final Context zzb;
    private final zzeer zzc;
    private final VersionInfoParcel zzd;

    public zzefm(Context r1, VersionInfoParcel r2, zzbdm r3, zzeer r4) {
        this.zzb = r1;
        this.zzd = r2;
        this.zza = r3;
        this.zzc = r4;
    }

    final /* synthetic */ Void zza(boolean r18, SQLiteDatabase r19) throws Exception {
        if (r18 == false) goto L5;
        this.zzb.deleteDatabase("OfflineUpload.db");
    L29:
        return null;
    L5:
        ArrayList r12 = new ArrayList();
        Cursor r2 = r19.query("offline_signal_contents", new String[]{"serialized_proto_data"}, null, null, null, null, null);
    L7:
        if (r2.moveToNext() == false) goto L13;
        r12.add(zzbdv.zzaf.zza.zzx(r2.getBlob(r2.getColumnIndexOrThrow("serialized_proto_data"))));     // Catch: zzhcd -> L11
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Unable to deserialize proto from offline signals database:");
        com.google.android.gms.ads.internal.util.client.zzm.zzg(e.getMessage());
        goto L7
    L13:
        r2.close();
        Context r0 = this.zzb;
        zzbdv.zzaf.zzc r3 = zzbdv.zzaf.zzi();
        r3.zzv(r0.getPackageName());
        r3.zzy(Build.MODEL);
        r3.zzA(zzefg.zza(r19, 0));
        r3.zzh(r12);
        r3.zzE(zzefg.zza(r19, 1));
        r3.zzx(zzefg.zza(r19, 3));
        r3.zzF(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis());
        r3.zzB(zzefg.zzb(r19, 2));
        final zzbdv.zzaf r4 = r3.zzbn();
        int r5 = r12.size();
        long r13 = 0;
        int r8 = 0;
    L14:
        if (r8 >= r5) goto L22;
        zzbdv.zzaf.zza r9 = (zzbdv.zzaf.zza) r12.get(r8);
        if (r9.zzk() != zzbdv.zzq.zzb) goto L20;
        if (r9.zze() <= r13) goto L20;
        r13 = r9.zze();
    L20:
        r8 = r8 + 1;
        goto L14
    L22:
        if (r13 == 0) goto L24;
        ContentValues r1 = new ContentValues();
        r1.put("value", Long.valueOf(r13));
        r19.update("offline_signal_statistics", r1, "statistic_name = 'last_successful_request_time'", null);
    L24:
        this.zza.zzc(new zzefk(r4));
        VersionInfoParcel r6 = this.zzd;
        zzbdv.zzar.zza r7 = zzbdv.zzar.zzd();
        r7.zzg(r6.buddyApkVersion);
        r7.zzi(this.zzd.clientJarVersion);
        if (true == this.zzd.isClientJar) goto L27;
        int r10 = 2;
    L28:
        r7.zzh(r10);
        final zzbdv.zzar r11 = r7.zzbn();
        this.zza.zzc(new zzefl(r11));
        this.zza.zzb(zzbdo.zzU);
        zzefg.zze(r19);
        goto L29
    L27:
        r10 = 0;
        goto L28
    }

    public final void zzb(final boolean r3) {
        this.zzc.zza(new zzefj(this, r3));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Error in offline signals database startup: ".concat(String.valueOf(e.getMessage())));
    }
}
