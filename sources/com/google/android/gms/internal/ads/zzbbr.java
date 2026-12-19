package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbbr {
    private final int zza;
    private final zzbbo zzb;

    public zzbbr(int r2) {
        this.zzb = new zzbbt();
        this.zza = r2;
    }

    public final String zza(ArrayList r8) {
        StringBuilder r0 = new StringBuilder();
        int r1 = r8.size();
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L5;
        r0.append(((String) r8.get(r3)).toLowerCase(Locale.US));
        r0.append('\n');
        r3 = r3 + 1;
        goto L3
    L5:
        String[] r9 = r0.toString().split("\n");
        if (r9.length != 0) goto L8;
        return "";
    L8:
        zzbbq r2 = new zzbbq();
        PriorityQueue r4 = new PriorityQueue(this.zza, new zzbbp(this));
        int r5 = 0;
    L10:
        if (r5 >= r9.length) goto L15;
        String[] r6 = zzbbs.zzb(r9[r5], false);
        if (r6.length == 0) goto L14;
        zzbbw.zzc(r6, this.zza, 6, r4);
    L14:
        r5 = r5 + 1;
        goto L10
    L15:
        Iterator r10 = r4.iterator();
    L17:
        if (r10.hasNext() == false) goto L24;
        zzbbv r7 = (zzbbv) r10.next();
        byte[] r11 = this.zzb.zzb(r7.zzb);     // Catch: IOException -> L21
        r2.zzb.write(r11);     // Catch: IOException -> L21
    L21:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error while writing hash to byteStream", e);
    L24:
        return r2.toString();
    }
}
