package com.google.android.gms.ads.internal.util;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbh {
    private final String[] zza;
    private final double[] zzb;
    private final double[] zzc;
    private final int[] zzd;
    private int zze;

    /* synthetic */ zzbh(zzbf r3, zzbg r4) {
        int r5 = zzbf.zzc(r3).size();
        this.zza = (String[]) zzbf.zze(r3).toArray(new String[r5]);
        this.zzb = zzc(zzbf.zzc(r3));
        this.zzc = zzc(zzbf.zzd(r3));
        this.zzd = new int[r5];
        this.zze = 0;
    }

    private static final double[] zzc(List r5) {
        int r0 = r5.size();
        double[] r1 = new double[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1[r2] = ((Double) r5.get(r2)).doubleValue();
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    public final List zza() {
        zzbh r0 = this;
        ArrayList r2 = new ArrayList(r0.zza.length);
        int r1 = 0;
    L3:
        String[] r3 = r0.zza;
        if (r1 >= r3.length) goto L6;
        String r6 = r3[r1];
        double[] r4 = r0.zzc;
        double[] r5 = r0.zzb;
        int[] r7 = r0.zzd;
        double r8 = r4[r1];
        double r10 = r5[r1];
        int r13 = r7[r1];
        r2.add(new zzbe(r6, r8, r10, ((double) r13) / ((double) r0.zze), r13));
        r1 = r1 + 1;
        r0 = this;
        goto L3
    L6:
        return r2;
    }

    public final void zzb(double r7) {
        this.zze++;
        int r0 = 0;
    L3:
        double[] r1 = this.zzc;
        if (r0 >= r1.length) goto L14;
        double r2 = r1[r0];
        if (r2 > r7) goto L11;
        if (r7 >= this.zzb[r0]) goto L11;
        int[] r3 = this.zzd;
        r3[r0] = r3[r0] + 1;
    L11:
        if (r7 < r2) goto L17;
        r0 = r0 + 1;
        goto L3
    L17:
        return;
    }
}
