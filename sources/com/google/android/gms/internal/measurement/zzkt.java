package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzkt extends zzkx {
    private static final Class zza = null;

    static {
        zza = Collections.unmodifiableList(Collections.emptyList()).getClass();
    }

    private zzkt() {
        super(null);
    }

    /* synthetic */ zzkt(zzks r1) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzkx
    final void zza(Object r4, long r5) {
        List r0 = (List) zzmv.zzf(r4, r5);
        if ((r0 instanceof zzkr) == false) goto L6;
        Object r1 = ((zzkr) r0).zze();
    L17:
        zzmv.zzs(r4, r5, r1);
        return;
    L6:
        if (zza.isAssignableFrom(r0.getClass()) == false) goto L9;
        return;
    L9:
        if ((r0 instanceof zzlq) == true) goto L11;
    L16:
        r1 = Collections.unmodifiableList(r0);
        goto L17
    L11:
        if ((r0 instanceof zzkj) == false) goto L16;
        zzkj r2 = (zzkj) r0;
        if (r2.zzc() == false) goto L19;
        r2.zzb();
        return;
    }

    @Override // com.google.android.gms.internal.measurement.zzkx
    final void zzb(Object r5, Object r6, long r7) {
        List r8 = (List) zzmv.zzf(r6, r7);
        int r0 = r8.size();
        List r1 = (List) zzmv.zzf(r5, r7);
        if (r1.isEmpty() == false) goto L15;
        if ((r1 instanceof zzkr) == false) goto L8;
        List r2 = new zzkq(r0);
    L13:
        zzmv.zzs(r5, r7, r2);
        List r3 = r2;
    L28:
        int r4 = r3.size();
        int r9 = r8.size();
        if (r4 <= 0) goto L32;
        if (r9 <= 0) goto L32;
        r3.addAll(r8);
    L32:
        if (r4 <= 0) goto L35;
        r8 = r3;
    L35:
        zzmv.zzs(r5, r7, r8);
        return;
    L8:
        if ((r1 instanceof zzlq) == true) goto L10;
    L12:
        r2 = new ArrayList(r0);
        goto L13
    L10:
        if ((r1 instanceof zzkj) == false) goto L12;
        r2 = ((zzkj) r1).zzd(r0);
        goto L13
    L15:
        if (zza.isAssignableFrom(r1.getClass()) == false) goto L19;
        ArrayList r10 = new ArrayList(r1.size() + r0);
        r10.addAll(r1);
        List r11 = r10;
    L17:
        zzmv.zzs(r5, r7, r11);
        r3 = r11;
        goto L28
    L19:
        if ((r1 instanceof zzmq) == false) goto L21;
        zzkq r12 = new zzkq(r1.size() + r0);
        int r13 = r12.size();
        r12.addAll(r13, (zzmq) r1);
        r11 = r12;
        goto L17
    L21:
        boolean r14 = r1 instanceof zzlq;
        r3 = r1;
        if (r14 == false) goto L28;
        boolean r15 = r1 instanceof zzkj;
        r3 = r1;
        if (r15 == false) goto L28;
        zzkj r16 = (zzkj) r1;
        r3 = r1;
        if (r16.zzc() == true) goto L28;
        r2 = r16.zzd(r1.size() + r0);
        goto L13
    }
}
