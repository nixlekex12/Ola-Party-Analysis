package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhld implements zzhkp {
    private static final zzhkp zza = null;
    private final List zzb;
    private final List zzc;

    static {
        zza = zzhkq.zza(Collections.emptySet());
    }

    /* synthetic */ zzhld(List r1, List r2, zzhlb r3) {
        this.zzb = r1;
        this.zzc = r2;
    }

    public static zzhlc zza(int r2, int r3) {
        return new zzhlc(r2, r3, null);
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzc();
    }

    public final Set zzc() {
        int r0 = this.zzb.size();
        ArrayList r1 = new ArrayList(this.zzc.size());
        int r2 = this.zzc.size();
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L5;
        Collection r5 = (Collection) ((zzhky) this.zzc.get(r4)).zzb();
        r0 = r0 + r5.size();
        r1.add(r5);
        r4 = r4 + 1;
        goto L3
    L5:
        HashSet r6 = zzhkm.zza(r0);
        int r7 = this.zzb.size();
        int r8 = 0;
    L6:
        if (r8 >= r7) goto L8;
        Object r9 = ((zzhky) this.zzb.get(r8)).zzb();
        r9.getClass();
        r6.add(r9);
        r8 = r8 + 1;
        goto L6
    L8:
        int r10 = r1.size();
    L9:
        if (r3 >= r10) goto L16;
        Iterator r11 = ((Collection) r1.get(r3)).iterator();
    L12:
        if (r11.hasNext() == false) goto L14;
        Object r12 = r11.next();
        r12.getClass();
        r6.add(r12);
        goto L12
    L14:
        r3 = r3 + 1;
        goto L9
    L16:
        return Collections.unmodifiableSet(r6);
    }
}
