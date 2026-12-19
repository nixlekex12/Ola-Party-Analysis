package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzbdv;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzao {
    private final String zza;

    /* synthetic */ zzao(zzam r1, zzan r2) {
        this.zza = zzam.zzc(r1);
    }

    public final zzbdv.zza.EnumC0351zza zza() {
        String r0 = this.zza;
        switch(r0.hashCode()) {
            case -1999289321: goto L15;
            case -1372958932: goto L12;
            case 543046670: goto L9;
            case 1951953708: goto L6;
            default: goto L17;
        };
    L17:
        byte r1 = -1;
    L18:
        if (r1 == 0) goto L31;
        if (r1 == 1) goto L29;
        if (r1 == 2) goto L27;
        if (r1 == 3) goto L25;
        return zzbdv.zza.EnumC0351zza.zza;
    L25:
        return zzbdv.zza.EnumC0351zza.zzh;
    L27:
        return zzbdv.zza.EnumC0351zza.zzg;
    L29:
        return zzbdv.zza.EnumC0351zza.zzd;
    L31:
        return zzbdv.zza.EnumC0351zza.zzb;
    L6:
        if (r0.equals("BANNER") == false) goto L17;
        r1 = 0;
        goto L18
    L9:
        if (r0.equals("REWARDED") == false) goto L17;
        r1 = 3;
        goto L18
    L12:
        if (r0.equals("INTERSTITIAL") == false) goto L17;
        r1 = 1;
        goto L18
    L15:
        if (r0.equals("NATIVE") == false) goto L17;
        r1 = 2;
        goto L18
    }

    public final String zzb() {
        return this.zza.toLowerCase(Locale.ROOT);
    }

    public final Set zzc() {
        HashSet r0 = new HashSet();
        r0.add(this.zza.toLowerCase(Locale.ROOT));
        return r0;
    }
}
