package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdxv {
    private final zzdxf zza;
    private final zzdsq zzb;
    private final Object zzc;

    @GuardedBy
    private final List zzd;

    @GuardedBy
    private boolean zze;

    zzdxv(zzdxf r2, zzdsq r3) {
        this.zzc = new Object();
        this.zza = r2;
        this.zzb = r3;
        this.zzd = new ArrayList();
    }

    static /* bridge */ /* synthetic */ void zzb(zzdxv r0, List r1) {
        r0.zzd(r1);
    }

    private final void zzd(List r13) {
        Object r0 = this.zzc;
        monitor-enter(r0);
    L33:
        th = move-exception;
        throw th;
    L5:
        if (this.zze == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L33
        return;
    L8:
        Iterator r14 = r13.iterator();     // Catch: Throwable -> L33
    L10:
        if (r14.hasNext() == false) goto L30;
        zzbnn r1 = (zzbnn) r14.next();     // Catch: Throwable -> L33
        zzbeg r3 = zzbep.zzjq;     // Catch: Throwable -> L33
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L19;
        zzdsp r4 = this.zzb.zza(r1.zza);     // Catch: Throwable -> L33
        if (r4 == null) goto L19;
        zzbtt r5 = r4.zzc;     // Catch: Throwable -> L33
        if (r5 == null) goto L19;
        String r6 = r5.toString();     // Catch: Throwable -> L33
    L20:
        String r7 = r6;
        zzbeg r8 = zzbep.zzjr;     // Catch: Throwable -> L33
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue() == false) goto L28;
        zzdsp r9 = this.zzb.zza(r1.zza);     // Catch: Throwable -> L33
        if (r9 == null) goto L28;
        if (r9.zzd == false) goto L28;
        boolean r11 = true;
    L29:
        List r2 = this.zzd;     // Catch: Throwable -> L33
        String r10 = r1.zza;     // Catch: Throwable -> L33
        String r12 = this.zzb.zzb(r10);     // Catch: Throwable -> L33
        boolean r15 = r1.zzb;     // Catch: Throwable -> L33
        String r16 = r1.zzd;     // Catch: Throwable -> L33
        int r17 = r1.zzc;     // Catch: Throwable -> L33
        r2.add(new zzdxu(r10, r7, r12, r15 ? 1 : 0, r16, r17, r11));     // Catch: Throwable -> L33
    L28:
        r11 = false;
    L19:
        r6 = "";
        goto L20
    L30:
        this.zze = true;     // Catch: Throwable -> L33
        monitor-exit(r0);     // Catch: Throwable -> L33
    }

    public final JSONArray zza() throws JSONException {
        JSONArray r0 = new JSONArray();
        Object r1 = this.zzc;
        monitor-enter(r1);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.zze == false) goto L7;
    L12:
        Iterator r2 = this.zzd.iterator();     // Catch: Throwable -> L17
    L14:
        if (r2.hasNext() == false) goto L10;
        r0.put(((zzdxu) r2.next()).zza());     // Catch: Throwable -> L17
    L10:
        monitor-exit(r1);     // Catch: Throwable -> L17
        return r0;
    L7:
        if (this.zza.zzt() == false) goto L9;
        zzd(this.zza.zzg());     // Catch: Throwable -> L17
        goto L12
    L9:
        zzc();     // Catch: Throwable -> L17
        goto L10
    }

    public final void zzc() {
        zzdxt r0 = new zzdxt(this);
        this.zza.zzs(r0);
    }
}
