package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdvf implements zzflu {
    private final Map zza;
    private final zzdux zzb;
    private final Clock zzc;
    private final Map zzd;

    public zzdvf(zzdux r3, Set r4, Clock r5) {
        this.zzb = r3;
        this.zza = new HashMap();
        this.zzd = new HashMap();
        Iterator r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        zzdve r7 = (zzdve) r6.next();
        this.zzd.put(zzdve.zza(r7), r7);
        goto L4
    L6:
        this.zzc = r5;
    }

    private final void zze(zzfln r6, boolean r7) {
        zzfln r0 = zzdve.zzb((zzdve) this.zzd.get(r6));
        if (this.zza.containsKey(r0) == true) goto L5;
        return;
    L5:
        if (true == r7) goto L7;
        String r8 = "f.";
    L8:
        Clock r1 = this.zzc;
        Map r2 = this.zza;
        long r3 = r1.elapsedRealtime() - ((Long) r2.get(r0)).longValue();
        zzdux r4 = this.zzb;
        Map r5 = this.zzd;
        Map r9 = r4.zzb();
        String r10 = zzdve.zzc((zzdve) r5.get(r6));
        String r11 = String.valueOf(Long.toString(r3));
        r9.put("label.".concat(r10), r8.concat(r11));
        return;
    L7:
        r8 = "s.";
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final void zzd(zzfln r5, String r6) {
        if (this.zza.containsKey(r5) == false) goto L6;
        Clock r0 = this.zzc;
        Map r1 = this.zza;
        long r2 = r0.elapsedRealtime() - ((Long) r1.get(r5)).longValue();
        zzdux r3 = this.zzb;
        String r7 = String.valueOf(r6);
        Map r4 = r3.zzb();
        String r8 = String.valueOf(Long.toString(r2));
        r4.put("task.".concat(r7), "s.".concat(r8));
    L6:
        if (this.zzd.containsKey(r5) == false) goto L9;
        zze(r5, true);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final void zzdC(zzfln r1, String r2) {
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final void zzdD(zzfln r6, String r7, Throwable r8) {
        if (this.zza.containsKey(r6) == false) goto L6;
        Clock r9 = this.zzc;
        Map r0 = this.zza;
        long r1 = r9.elapsedRealtime() - ((Long) r0.get(r6)).longValue();
        zzdux r10 = this.zzb;
        String r11 = String.valueOf(r7);
        Map r12 = r10.zzb();
        String r2 = String.valueOf(Long.toString(r1));
        r12.put("task.".concat(r11), "f.".concat(r2));
    L6:
        if (this.zzd.containsKey(r6) == false) goto L9;
        zze(r6, false);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final void zzdE(zzfln r3, String r4) {
        Long r5 = Long.valueOf(this.zzc.elapsedRealtime());
        this.zza.put(r3, r5);
    }
}
