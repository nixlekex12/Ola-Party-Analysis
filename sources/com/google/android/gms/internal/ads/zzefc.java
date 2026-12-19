package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzefc implements zzgfp {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzefd zzb;

    zzefc(zzefd r1, boolean r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r1) {
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Failed to get signals bundle");
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r8) {
        Bundle r9 = (Bundle) r8;
        if (this.zzb.zzf() == false) goto L5;
        return;
    L5:
        Object r0 = r9.get("ad_types");
        if ((r0 instanceof List) == false) goto L9;
        List r1 = (List) r0;
    L11:
        ArrayList r2 = new ArrayList(r1.size());
        Iterator r3 = r1.iterator();
    L13:
        if (r3.hasNext() == false) goto L17;
        Object r4 = r3.next();
        if ((r4 instanceof String) == false) goto L13;
        r2.add((String) r4);
        goto L13
    L17:
        List r5 = Collections.unmodifiableList(r2);
    L19:
        final ArrayList r6 = new ArrayList();
        Iterator r7 = r5.iterator();
    L21:
        if (r7.hasNext() == false) goto L48;
        String r10 = (String) r7.next();
        switch(r10.hashCode()) {
            case -1396342996: goto L35;
            case -1052618729: goto L32;
            case -239580146: goto L29;
            case 604727084: goto L26;
            default: goto L37;
        };
    L37:
        byte r11 = -1;
    L38:
        if (r11 == 0) goto L46;
        if (r11 == 1) goto L45;
        if (r11 == 2) goto L44;
        if (r11 == 3) goto L43;
        zzbdv.zzd.zza r12 = zzbdv.zzd.zza.zza;
    L47:
        r6.add(r12);
        goto L21
    L43:
        r12 = zzbdv.zzd.zza.zzj;
        goto L47
    L44:
        r12 = zzbdv.zzd.zza.zzf;
        goto L47
    L45:
        r12 = zzbdv.zzd.zza.zzc;
        goto L47
    L46:
        r12 = zzbdv.zzd.zza.zzb;
        goto L47
    L26:
        if (r10.equals("interstitial") == false) goto L37;
        r11 = 1;
        goto L38
    L29:
        if (r10.equals("rewarded") == false) goto L37;
        r11 = 3;
        goto L38
    L32:
        if (r10.equals("native") == false) goto L37;
        r11 = 2;
        goto L38
    L35:
        if (r10.equals("banner") == false) goto L37;
        r11 = 0;
        goto L38
    L48:
        final zzbdv.zzaf.zzd r13 = zzefd.zzb(this.zzb, r9);
        final zzbdv.zzab r14 = zzefd.zza(this.zzb, r9);
        zzefd r15 = this.zzb;
        final boolean r16 = this.zza;
        zzfkw r17 = new zzefb(this, r16, r6, r14, r13);
        r15.zza.zza(r17);
        return;
    L9:
        if ((r0 instanceof String[]) == false) goto L18;
        r1 = Arrays.asList((String[]) r0);
        goto L11
    L18:
        r5 = Collections.emptyList();
        goto L19
    }
}
