package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzhco extends zzhcs {
    private static final Class zza = null;

    static {
        zza = Collections.unmodifiableList(Collections.emptyList()).getClass();
    }

    private zzhco() {
        throw null;
    }

    /* synthetic */ zzhco(zzhcn r1) {
        super(null);
    }

    private static List zzf(Object r3, long r4, int r6) {
        List r0 = (List) zzhfa.zzh(r3, r4);
        if (r0.isEmpty() == false) goto L15;
        if ((r0 instanceof zzhcm) == false) goto L8;
        List r1 = new zzhcl(r6);
    L13:
        zzhfa.zzv(r3, r4, r1);
        return r1;
    L8:
        if ((r0 instanceof zzhdn) == true) goto L10;
    L12:
        r1 = new ArrayList(r6);
        goto L13
    L10:
        if ((r0 instanceof zzhca) == false) goto L12;
        r1 = ((zzhca) r0).zzf(r6);
        goto L13
    L15:
        if (zza.isAssignableFrom(r0.getClass()) == false) goto L19;
        ArrayList r2 = new ArrayList(r0.size() + r6);
        r2.addAll(r0);
        List r5 = r2;
    L17:
        zzhfa.zzv(r3, r4, r5);
        return r5;
    L19:
        if ((r0 instanceof zzhev) == false) goto L22;
        zzhcl r7 = new zzhcl(r0.size() + r6);
        int r8 = r7.size();
        r7.addAll(r8, (zzhev) r0);
        r5 = r7;
        goto L17
    L22:
        if ((r0 instanceof zzhdn) == true) goto L24;
        return r0;
    L24:
        if ((r0 instanceof zzhca) == false) goto L33;
        zzhca r9 = (zzhca) r0;
        if (r9.zzc() == true) goto L34;
        zzhca r10 = r9.zzf(r0.size() + r6);
        zzhfa.zzv(r3, r4, r10);
        return r10;
    L34:
        return r0;
    L33:
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzhcs
    final List zza(Object r2, long r3) {
        return zzf(r2, r3, 10);
    }

    @Override // com.google.android.gms.internal.ads.zzhcs
    final void zzb(Object r4, long r5) {
        List r0 = (List) zzhfa.zzh(r4, r5);
        if ((r0 instanceof zzhcm) == false) goto L6;
        Object r1 = ((zzhcm) r0).zzd();
    L17:
        zzhfa.zzv(r4, r5, r1);
        return;
    L6:
        if (zza.isAssignableFrom(r0.getClass()) == false) goto L9;
        return;
    L9:
        if ((r0 instanceof zzhdn) == true) goto L11;
    L16:
        r1 = Collections.unmodifiableList(r0);
        goto L17
    L11:
        if ((r0 instanceof zzhca) == false) goto L16;
        zzhca r2 = (zzhca) r0;
        if (r2.zzc() == false) goto L19;
        r2.zzb();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzhcs
    final void zzc(Object r4, Object r5, long r6) {
        List r7 = (List) zzhfa.zzh(r5, r6);
        List r0 = zzf(r4, r6, r7.size());
        int r1 = r0.size();
        int r2 = r7.size();
        if (r1 <= 0) goto L6;
        if (r2 <= 0) goto L6;
        r0.addAll(r7);
    L6:
        if (r1 <= 0) goto L8;
        r7 = r0;
    L8:
        zzhfa.zzv(r4, r6, r7);
    }
}
