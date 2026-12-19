package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzagr extends zzagv {
    private static final Class zza = null;

    static {
        zza = Collections.unmodifiableList(Collections.emptyList()).getClass();
    }

    private zzagr() {
        super(null);
    }

    /* synthetic */ zzagr(zzagq r1) {
        super(null);
    }

    @Override // com.google.android.libraries.places.internal.zzagv
    final void zza(Object r4, long r5) {
        List r0 = (List) zzait.zzf(r4, r5);
        if ((r0 instanceof zzagp) == false) goto L6;
        Object r1 = ((zzagp) r0).zzd();
    L17:
        zzait.zzs(r4, r5, r1);
        return;
    L6:
        if (zza.isAssignableFrom(r0.getClass()) == false) goto L9;
        return;
    L9:
        if ((r0 instanceof zzaho) == true) goto L11;
    L16:
        r1 = Collections.unmodifiableList(r0);
        goto L17
    L11:
        if ((r0 instanceof zzagh) == false) goto L16;
        zzagh r2 = (zzagh) r0;
        if (r2.zzc() == false) goto L19;
        r2.zzb();
        return;
    }

    @Override // com.google.android.libraries.places.internal.zzagv
    final void zzb(Object r5, Object r6, long r7) {
        List r8 = (List) zzait.zzf(r6, r7);
        int r0 = r8.size();
        List r1 = (List) zzait.zzf(r5, r7);
        if (r1.isEmpty() == false) goto L15;
        if ((r1 instanceof zzagp) == false) goto L8;
        List r2 = new zzago(r0);
    L13:
        zzait.zzs(r5, r7, r2);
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
        zzait.zzs(r5, r7, r8);
        return;
    L8:
        if ((r1 instanceof zzaho) == true) goto L10;
    L12:
        r2 = new ArrayList(r0);
        goto L13
    L10:
        if ((r1 instanceof zzagh) == false) goto L12;
        r2 = ((zzagh) r1).zzf(r0);
        goto L13
    L15:
        if (zza.isAssignableFrom(r1.getClass()) == false) goto L19;
        ArrayList r10 = new ArrayList(r1.size() + r0);
        r10.addAll(r1);
        List r11 = r10;
    L17:
        zzait.zzs(r5, r7, r11);
        r3 = r11;
        goto L28
    L19:
        if ((r1 instanceof zzaio) == false) goto L21;
        zzago r12 = new zzago(r1.size() + r0);
        int r13 = r12.size();
        r12.addAll(r13, (zzaio) r1);
        r11 = r12;
        goto L17
    L21:
        boolean r14 = r1 instanceof zzaho;
        r3 = r1;
        if (r14 == false) goto L28;
        boolean r15 = r1 instanceof zzagh;
        r3 = r1;
        if (r15 == false) goto L28;
        zzagh r16 = (zzagh) r1;
        r3 = r1;
        if (r16.zzc() == true) goto L28;
        r2 = r16.zzf(r1.size() + r0);
        goto L13
    }
}
