package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzlm {
    private static final zzli zza = null;
    private static final zzlh zzb = null;

    static {
        zza = new zzlk();
        zzb = new zzll();
    }

    public static zzle zza(Set r3) {
        zzle r1 = new zzle(zza, null);
        r1.zza(zzb);
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r1.zzg((zzkv) r4.next());
        goto L4
    L6:
        return r1;
    }
}
