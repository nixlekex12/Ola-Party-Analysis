package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzghv {
    private static final CopyOnWriteArrayList zza = null;

    static {
        zza = new CopyOnWriteArrayList();
    }

    public static zzghu zza(String r3) throws GeneralSecurityException {
        Iterator r0 = zza.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        zzghu r1 = (zzghu) r0.next();
        if (r1.zza() == false) goto L4;
        return r1;
    L9:
        throw new GeneralSecurityException("No KMS client does support: ".concat(String.valueOf(r3)));
    }
}
