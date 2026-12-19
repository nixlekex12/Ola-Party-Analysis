package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzani {
    public final String zza;
    public final int zzb;
    public final String zzc;
    public final Set zzd;

    private zzani(String r1, int r2, String r3, Set r4) {
        this.zzb = r2;
        this.zza = r1;
        this.zzc = r3;
        this.zzd = r4;
    }

    public static zzani zza(String r5, int r6) {
        String r7 = r5.trim();
        int r1 = 1;
        zzeq.zzd(!r7.isEmpty());
        int r0 = r7.indexOf(" ");
        if (r0 != (-1)) goto L5;
        String r2 = "";
    L6:
        int r4 = zzgd.zza;
        String[] r8 = r7.split("\\.", -1);
        String r3 = r8[0];
        HashSet r9 = new HashSet();
    L8:
        if (r1 >= r8.length) goto L11;
        r9.add(r8[r1]);
        r1 = r1 + 1;
        goto L8
    L11:
        return new zzani(r3, r6, r2, r9);
    L5:
        String r10 = r7.substring(r0).trim();
        r7 = r7.substring(0, r0);
        r2 = r10;
        goto L6
    }

    public static zzani zzb() {
        return new zzani("", 0, "", Collections.emptySet());
    }
}
