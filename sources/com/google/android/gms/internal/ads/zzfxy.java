package com.google.android.gms.internal.ads;

import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfxy {
    private final String zza;
    private final zzfxw zzb;
    private zzfxw zzc;

    /* synthetic */ zzfxy(String r1, zzfxx r2) {
        zzfxw r3 = new zzfxw();
        this.zzb = r3;
        this.zzc = r3;
        r1.getClass();
        this.zza = r1;
    }

    public final String toString() {
        StringBuilder r0 = new StringBuilder(32);
        r0.append(this.zza);
        r0.append('{');
        zzfxw r1 = this.zzb.zzb;
        String r2 = "";
    L3:
        if (r1 == null) goto L11;
        Object r3 = r1.zza;
        r0.append(r2);
        if (r3 != null) goto L7;
    L9:
        r0.append(r3);
    L10:
        r1 = r1.zzb;
        r2 = ", ";
        goto L3
    L7:
        if (r3.getClass().isArray() == false) goto L9;
        String r4 = Arrays.deepToString(new Object[]{r3});
        r0.append(r4, 1, r4.length() - 1);
        goto L10
    L11:
        r0.append('}');
        return r0.toString();
    }

    public final zzfxy zza(@CheckForNull Object r3) {
        zzfxw r0 = new zzfxw();
        this.zzc.zzb = r0;
        this.zzc = r0;
        r0.zza = r3;
        return this;
    }
}
