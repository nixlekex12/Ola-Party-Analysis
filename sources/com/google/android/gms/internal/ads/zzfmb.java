package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zzfmb {
    public static zzfmc zza(Context r2, zzfmu r3) {
        if (zzfmq.zza() == false) goto L35;
        zzfmu r0 = zzfmu.zza;
        int r1 = r3.ordinal();
        if (r1 != 4) goto L7;
    L29:
        zzbfv r4 = zzbgd.zzc;
    L31:
        if (((Boolean) r4.zze()).booleanValue() == false) goto L35;
        return new zzfme(r2, r3);
    L7:
        if (r1 == 5) goto L29;
        if (r1 != 6) goto L11;
    L28:
        r4 = zzbgd.zzd;
        goto L31
    L11:
        if (r1 == 18) goto L28;
        if (r1 == 20) goto L28;
        if (r1 == 23) goto L28;
        if (r1 == 31) goto L28;
        if (r1 == 32) goto L28;
        if (r1 != 39) goto L23;
    L27:
        r4 = zzbgd.zze;
        goto L31
    L23:
        if (r1 == 40) goto L27;
        switch(r1) {
            case 13: goto L26;
            case 14: goto L29;
            case 15: goto L29;
            case 16: goto L29;
            default: goto L35;
        };
    L26:
        r4 = zzbgd.zzb;
    L35:
        return new zzfnr();
    }

    public static zzfmc zzb(Context r0, zzfmu r1, zzfmw r2, com.google.android.gms.ads.internal.client.zzl r3) {
        zzfmc r4 = zza(r0, r1);
        if ((r4 instanceof zzfme) == false) goto L8;
        r4.zzj();
        r4.zzd(r2);
        r4.zzg(com.google.android.gms.ads.nonagon.signalgeneration.zzp.zza(r3.zzm));
        if (zzfmm.zzf(r3.zzp) == false) goto L8;
        r4.zzf(r3.zzp);
    L8:
        return r4;
    }
}
