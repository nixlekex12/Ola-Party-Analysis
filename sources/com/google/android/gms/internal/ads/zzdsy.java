package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.annotation.CheckForNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdsy {
    private final Map zza;
    private JSONObject zzb;
    private final Executor zzc;
    private boolean zzd;
    private JSONObject zze;

    public zzdsy(Executor r2) {
        this.zza = new ConcurrentHashMap();
        this.zzc = r2;
    }

    private final synchronized void zzg() {
        monitor-enter(this);
        this.zzd = true;     // Catch: Throwable -> L33
        zzcbs r0 = com.google.android.gms.ads.internal.zzu.zzo().zzi().zzh();     // Catch: Throwable -> L33
        if (r0 == null) goto L31;
        JSONObject r1 = r0.zzf();     // Catch: Throwable -> L33
        if (r1 == null) goto L31;
        zzbeg r2 = zzbep.zzdZ;     // Catch: Throwable -> L33
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == false) goto L12;
        JSONObject r3 = r1.optJSONObject("common_settings");     // Catch: Throwable -> L33
    L13:
        this.zzb = r3;     // Catch: Throwable -> L33
        this.zze = r1.optJSONObject("ad_unit_patterns");     // Catch: Throwable -> L33
        JSONArray r4 = r1.optJSONArray("ad_unit_id_settings");     // Catch: Throwable -> L33
        if (r4 == null) goto L31;
        int r5 = 0;
    L16:
        if (r5 >= r4.length()) goto L31;
        JSONObject r6 = r4.optJSONObject(r5);     // Catch: Throwable -> L33
        if (r6 == null) goto L30;
        String r7 = r6.optString("ad_unit_id");     // Catch: Throwable -> L33
        String r8 = r6.optString("format");     // Catch: Throwable -> L33
        JSONObject r9 = r6.optJSONObject("request_signals");     // Catch: Throwable -> L33
        if (r7 == null) goto L30;
        if (r9 == null) goto L30;
        if (r8 == null) goto L30;
        if (this.zza.containsKey(r8) == false) goto L28;
        Map r10 = (Map) this.zza.get(r8);     // Catch: Throwable -> L33
    L29:
        r10.put(r7, r9);     // Catch: Throwable -> L33
        goto L30
    L28:
        ConcurrentHashMap r11 = new ConcurrentHashMap();     // Catch: Throwable -> L33
        this.zza.put(r8, r11);     // Catch: Throwable -> L33
        r10 = r11;
    L30:
        r5 = r5 + 1;
        goto L16
    L12:
        r3 = null;
    L31:
        monitor-exit(this);
        return;
    L33:
        th = move-exception;
        throw th;
    }

    @CheckForNull
    public final JSONObject zza() {
        zzbeg r0 = zzbep.zzdZ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L7;
        return null;
    L7:
        return this.zzb;
    }

    @CheckForNull
    public final JSONObject zzb(String r3, String r4) {
        zzbeg r0 = zzbep.zzdY;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L24;
        if (r3 == null) goto L19;
        if (r4 != null) goto L8;
        return null;
    L8:
        if (this.zzd == true) goto L10;
        zzg();
    L10:
        Map r1 = (Map) this.zza.get(r4);
        if (r1 == null) goto L22;
        JSONObject r2 = (JSONObject) r1.get(r3);
        if (r2 == null) goto L15;
        return r2;
    L15:
        String r5 = zzdta.zza(this.zze, r3, r4);
        if (r5 != null) goto L18;
        return null;
    L18:
        return (JSONObject) r1.get(r5);
    L22:
        return null;
    L19:
        return null;
    L24:
        return null;
    }

    public final void zzc() {
        com.google.android.gms.ads.internal.zzu.zzo().zzi().zzr(new zzdsv(this));
        Runnable r0 = new zzdsw(this);
        this.zzc.execute(r0);
    }

    final /* synthetic */ void zzd() {
        zzg();
    }

    final /* synthetic */ void zze() {
        Runnable r0 = new zzdsx(this);
        this.zzc.execute(r0);
    }

    final /* synthetic */ void zzf() {
        zzg();
    }
}
