package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgyn {
    public static final zzgyn zza = null;
    public static final zzgyn zzb = null;
    public static final zzgyn zzc = null;
    public static final zzgyn zzd = null;
    public static final zzgyn zze = null;
    public static final zzgyn zzf = null;
    public static final zzgyn zzg = null;
    private final zzgym zzh;

    static {
        zza = new zzgyn(new zzgyo());
        zzb = new zzgyn(new zzgys());
        zzc = new zzgyn(new zzgyu());
        zzd = new zzgyn(new zzgyt());
        zze = new zzgyn(new zzgyp());
        zzf = new zzgyn(new zzgyr());
        zzg = new zzgyn(new zzgyq());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zzgyn(zzgyv r4) {
        zzgyg r1 = null;
        Object[] r2 = 0;
        Object[] r3 = 0;
        if (zzgod.zzb() == false) goto L5;
        zzgym r0 = new zzgyl(r4, r2 == true ? 1 : 0);
    L7:
        this.zzh = r0;
        return;
    L5:
        if ("The Android Project".equals(System.getProperty("java.vendor")) == false) goto L9;
        r0 = new zzgyh(r4, r1);
        goto L7
    L9:
        r0 = new zzgyj(r4, r3 == true ? 1 : 0);
        goto L7
    }

    public static List zzb(String... r3) {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= r3.length) goto L9;
        Provider r2 = Security.getProvider(r3[r1]);
        if (r2 == null) goto L8;
        r0.add(r2);
    L8:
        r1 = r1 + 1;
        goto L4
    L9:
        return r0;
    }

    public final Object zza(String r2) throws GeneralSecurityException {
        return this.zzh.zza(r2);
    }
}
