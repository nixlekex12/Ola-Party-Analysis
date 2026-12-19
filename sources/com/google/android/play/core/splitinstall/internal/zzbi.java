package com.google.android.play.core.splitinstall.internal;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbi extends zzbj {
    zzbi(Object r2, Field r3, Class r4) {
        super(r2, r3, Array.newInstance(r4, 0).getClass());
    }

    private final Class zzf() {
        return zzd().getType().getComponentType();
    }

    public final void zza(Collection r6) {
        Object[] r0 = (Object[]) zzc();
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        Object[] r3 = (Object[]) Array.newInstance(zzf(), r6.size() + r2);
        if (r0 == null) goto L9;
        System.arraycopy(r0, 0, r3, 0, r0.length);
    L9:
        Iterator r7 = r6.iterator();
    L11:
        if (r7.hasNext() == false) goto L13;
        r3[r2] = r7.next();
        r2 = r2 + 1;
        goto L11
    L13:
        zze(r3);
        return;
    L5:
        r2 = r0.length;
        goto L6
    }

    public final void zzb(Collection r6) {
        Object[] r0 = (Object[]) zzc();
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        Object[] r3 = (Object[]) Array.newInstance(zzf(), r2 + r6.size());
        if (r0 == null) goto L9;
        System.arraycopy(r0, 0, r3, r6.size(), r0.length);
    L9:
        Iterator r7 = r6.iterator();
    L11:
        if (r7.hasNext() == false) goto L13;
        r3[r1] = r7.next();
        r1 = r1 + 1;
        goto L11
    L13:
        zze(r3);
        return;
    L5:
        r2 = r0.length;
        goto L6
    }
}
