package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzehq {
    private final List zza;
    private final Map zzb;
    private final String zzc;
    private zzfgw zzd;
    private zzfgt zze;
    private com.google.android.gms.ads.internal.client.zzu zzf;

    public zzehq(String r2) {
        this.zzb = Collections.synchronizedMap(new HashMap());
        this.zza = Collections.synchronizedList(new ArrayList());
        this.zzc = r2;
    }

    private static String zzj(zzfgt r2) {
        zzbeg r0 = zzbep.zzdA;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        return r2.zzaq;
    L7:
        return r2.zzx;
    }

    private final synchronized void zzk(zzfgt r13, int r14) {
        monitor-enter(this);
        Map r0 = this.zzb;     // Catch: Throwable -> L25
        String r1 = zzj(r13);     // Catch: Throwable -> L25
        if (r0.containsKey(r1) == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        Bundle r7 = new Bundle();     // Catch: Throwable -> L25
        Iterator<String> r2 = r13.zzw.keys();     // Catch: Throwable -> L25
    L9:
        if (r2.hasNext() == false) goto L13;
        String r3 = r2.next();     // Catch: Throwable -> L25
        r7.putString(r3, r13.zzw.getString(r3));     // Catch: JSONException -> L28 Throwable -> L25
        goto L9
    L13:
        zzbeg r4 = zzbep.zzgX;     // Catch: Throwable -> L25
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L16;
        String r5 = r13.zzG;     // Catch: Throwable -> L25
        String r6 = r13.zzH;     // Catch: Throwable -> L25
        String r8 = r13.zzI;     // Catch: Throwable -> L25
        String r9 = r13.zzJ;     // Catch: Throwable -> L25
    L17:
        String r10 = r13.zzF;     // Catch: Throwable -> L25
        com.google.android.gms.ads.internal.client.zzu r11 = new com.google.android.gms.ads.internal.client.zzu(r10, 0, null, r7, r5, r6, r8, r9);     // Catch: Throwable -> L25
        this.zza.add(r14, r11);     // Catch: IndexOutOfBoundsException -> L20 Throwable -> L25
    L22:
        this.zzb.put(r1, r11);     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L20:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AdapterResponseInfoCollector.addAdapterResponseInfoEntryAtLocation");     // Catch: Throwable -> L25
        goto L22
    L16:
        r5 = "";
        r6 = "";
        r8 = "";
        r9 = "";
    L25:
        th = move-exception;
        throw th;
    }

    private final void zzl(zzfgt r3, long r4, @Nullable com.google.android.gms.ads.internal.client.zze r6, boolean r7) {
        Map r0 = this.zzb;
        String r1 = zzj(r3);
        if (r0.containsKey(r1) == true) goto L6;
        return;
    L6:
        if (this.zze != null) goto L8;
        this.zze = r3;
    L8:
        com.google.android.gms.ads.internal.client.zzu r5 = (com.google.android.gms.ads.internal.client.zzu) this.zzb.get(r1);
        r5.zzb = r4;
        r5.zzc = r6;
        zzbeg r8 = zzbep.zzgY;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue() == false) goto L13;
        if (r7 == false) goto L14;
        this.zzf = r5;
        return;
    L14:
        return;
    }

    @Nullable
    public final com.google.android.gms.ads.internal.client.zzu zza() {
        return this.zzf;
    }

    public final zzcze zzb() {
        return new zzcze(this.zze, "", this, this.zzd, this.zzc);
    }

    public final List zzc() {
        return this.zza;
    }

    public final void zzd(zzfgt r2) {
        zzk(r2, this.zza.size());
    }

    public final void zze(zzfgt r4) {
        Object r5 = this.zzb.get(zzj(r4));
        int r6 = this.zza.indexOf(r5);
        if (r6 >= 0) goto L5;
    L6:
        r6 = this.zza.indexOf(this.zzf);
    L7:
        if (r6 >= 0) goto L9;
        return;
    L9:
        if (r6 >= this.zzb.size()) goto L17;
        this.zzf = (com.google.android.gms.ads.internal.client.zzu) this.zza.get(r6);
    L12:
        r6 = r6 + 1;
        if (r6 >= this.zza.size()) goto L18;
        com.google.android.gms.ads.internal.client.zzu r0 = (com.google.android.gms.ads.internal.client.zzu) this.zza.get(r6);
        r0.zzb = 0;
        r0.zzc = null;
        goto L12
    L18:
        return;
    L17:
        return;
    L5:
        if (r6 < this.zzb.size()) goto L7;
        goto L6
    }

    public final void zzf(zzfgt r7, long r8, @Nullable com.google.android.gms.ads.internal.client.zze r10) {
        zzl(r7, r8, r10, false);
    }

    public final void zzg(zzfgt r7, long r8, @Nullable com.google.android.gms.ads.internal.client.zze r10) {
        zzl(r7, r8, null, true);
    }

    public final synchronized void zzh(String r5, List r6) {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb.containsKey(r5) == false) goto L16;
        com.google.android.gms.ads.internal.client.zzu r0 = (com.google.android.gms.ads.internal.client.zzu) this.zzb.get(r5);     // Catch: Throwable -> L18
        int r1 = this.zza.indexOf(r0);     // Catch: Throwable -> L18
        this.zza.remove(r1);     // Catch: IndexOutOfBoundsException -> L9 Throwable -> L18
    L11:
        this.zzb.remove(r5);     // Catch: Throwable -> L18
        Iterator r7 = r6.iterator();     // Catch: Throwable -> L18
    L12:
        if (r7.hasNext() == false) goto L16;
        zzk((zzfgt) r7.next(), r1);     // Catch: Throwable -> L18
        r1 = r1 + 1;
        goto L12
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AdapterResponseInfoCollector.replaceAdapterResponseInfoEntry");     // Catch: Throwable -> L18
    L16:
        monitor-exit(this);
    }

    public final void zzi(zzfgw r1) {
        this.zzd = r1;
    }
}
