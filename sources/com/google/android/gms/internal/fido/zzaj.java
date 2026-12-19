package com.google.android.gms.internal.fido;

import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaj {
    private final String zza;
    private final zzah zzb;
    private zzah zzc;

    /* synthetic */ zzaj(String r2, zzai r3) {
        zzah r4 = new zzah(null);
        this.zzb = r4;
        this.zzc = r4;
        r2.getClass();
        this.zza = r2;
    }

    public final String toString() {
        StringBuilder r0 = new StringBuilder(32);
        r0.append(this.zza);
        r0.append('{');
        zzah r1 = this.zzb.zzc;
        String r2 = "";
    L3:
        if (r1 == null) goto L13;
        Object r3 = r1.zzb;
        boolean r4 = r1 instanceof zzaf;
        r0.append(r2);
        String r5 = r1.zza;
        if (r5 == null) goto L7;
        r0.append(r5);
        r0.append('=');
    L7:
        if (r3 != null) goto L9;
    L11:
        r0.append(r3);
    L12:
        r1 = r1.zzc;
        r2 = ", ";
        goto L3
    L9:
        if (r3.getClass().isArray() == false) goto L11;
        String r6 = Arrays.deepToString(new Object[]{r3});
        r0.append(r6, 1, r6.length() - 1);
        goto L12
    L13:
        r0.append('}');
        return r0.toString();
    }

    public final zzaj zza(String r2, int r3) {
        String r4 = String.valueOf(r3);
        zzaf r5 = new zzaf(null);
        this.zzc.zzc = r5;
        this.zzc = r5;
        r5.zzb = r4;
        r5.zza = "errorCode";
        return this;
    }

    public final zzaj zzb(String r3, @CheckForNull Object r4) {
        zzah r0 = new zzah(null);
        this.zzc.zzc = r0;
        this.zzc = r0;
        r0.zzb = r4;
        r0.zza = r3;
        return this;
    }
}
