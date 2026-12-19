package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
final class zzarx {
    long zza;
    final String zzb;
    final String zzc;
    final long zzd;
    final long zze;
    final long zzf;
    final long zzg;
    final List zzh;

    zzarx(String r14, zzaqn r15) {
        String r2 = r15.zzb;
        long r3 = r15.zzc;
        long r5 = r15.zzd;
        long r7 = r15.zze;
        long r9 = r15.zzf;
        List r0 = r15.zzh;
        if (r0 != null) goto L9;
        Map r16 = r15.zzg;
        r0 = new ArrayList(r16.size());
        Iterator r17 = r16.entrySet().iterator();
    L7:
        if (r17.hasNext() == false) goto L9;
        Map.Entry r1 = (Map.Entry) r17.next();
        r0.add(new zzaqw((String) r1.getKey(), (String) r1.getValue()));
    L9:
        this(r14, r2, r3, r5, r7, r9, r0);
    }

    private zzarx(String r2, String r3, long r4, long r6, long r8, long r10, List r12) {
        this.zzb = r2;
        if (true != "".equals(r3)) goto L5;
        r3 = null;
    L5:
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r6;
        this.zzf = r8;
        this.zzg = r10;
        this.zzh = r12;
    }

    static zzarx zza(zzary r16) throws IOException {
        if (zzasa.zze(r16) != 538247942) goto L17;
        String r3 = zzasa.zzh(r16);
        String r4 = zzasa.zzh(r16);
        long r5 = zzasa.zzf(r16);
        long r7 = zzasa.zzf(r16);
        long r9 = zzasa.zzf(r16);
        long r11 = zzasa.zzf(r16);
        int r0 = zzasa.zze(r16);
        if (r0 < 0) goto L15;
        if (r0 != 0) goto L8;
        List r1 = Collections.emptyList();
    L9:
        List r13 = r1;
        int r2 = 0;
    L10:
        if (r2 >= r0) goto L13;
        r13.add(new zzaqw(zzasa.zzh(r16).intern(), zzasa.zzh(r16).intern()));
        r2 = r2 + 1;
        goto L10
    L13:
        return new zzarx(r3, r4, r5, r7, r9, r11, r13);
    L8:
        r1 = new ArrayList();
        goto L9
    L15:
        throw new IOException("readHeaderList size=" + r0);
    L17:
        throw new IOException();
    }
}
