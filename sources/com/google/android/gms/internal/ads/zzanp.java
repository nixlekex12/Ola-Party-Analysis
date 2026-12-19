package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzanp implements zzalq {
    private final List zza;
    private final long[] zzb;
    private final long[] zzc;

    public zzanp(List r7) {
        this.zza = Collections.unmodifiableList(new ArrayList(r7));
        int r0 = r7.size();
        this.zzb = new long[r0 + r0];
        int r1 = 0;
    L4:
        if (r1 >= r7.size()) goto L6;
        zzane r2 = (zzane) r7.get(r1);
        long[] r3 = this.zzb;
        int r5 = r1 + r1;
        r3[r5] = r2.zzb;
        r3[r5 + 1] = r2.zzc;
        r1 = r1 + 1;
        goto L4
    L6:
        long[] r8 = this.zzb;
        long[] r9 = Arrays.copyOf(r8, r8.length);
        this.zzc = r9;
        Arrays.sort(r9);
    }

    @Override // com.google.android.gms.internal.ads.zzalq
    public final int zza() {
        return this.zzc.length;
    }

    @Override // com.google.android.gms.internal.ads.zzalq
    public final long zzb(int r4) {
        boolean r0 = true;
        if (r4 < 0) goto L5;
        boolean r2 = true;
    L6:
        zzeq.zzd(r2);
        if (r4 < this.zzc.length) goto L10;
        r0 = false;
    L10:
        zzeq.zzd(r0);
        return this.zzc[r4];
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzalq
    public final List zzc(long r10) {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r3 >= this.zza.size()) goto L14;
        long[] r4 = this.zzb;
        int r5 = r3 + r3;
        if (r4[r5] > r10) goto L13;
        if (r10 >= r4[r5 + 1]) goto L13;
        zzane r6 = (zzane) this.zza.get(r3);
        zzei r7 = r6.zza;
        if (r7.zzg != (-3.4028235E38f)) goto L12;
        r1.add(r6);
        goto L13
    L12:
        r0.add(r7);
    L13:
        r3 = r3 + 1;
        goto L4
    L14:
        Collections.sort(r1, new zzano());
    L16:
        if (r2 >= r1.size()) goto L18;
        zzeg r11 = ((zzane) r1.get(r2)).zza.zzb();
        r11.zze((-1) - r2, 1);
        r0.add(r11.zzp());
        r2 = r2 + 1;
        goto L16
    L18:
        return r0;
    }
}
