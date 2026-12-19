package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzado {
    public final String zza;

    private zzado(int r1, int r2, String r3) {
        this.zza = r3;
    }

    @Nullable
    public static zzado zza(zzfu r4) {
        r4.zzL(2);
        int r0 = r4.zzm();
        int r1 = r0 >> 1;
        int r2 = r0 & 1;
        int r5 = r4.zzm() >> 3;
        if (r1 == 4) goto L16;
        if (r1 == 5) goto L16;
        if (r1 == 7) goto L16;
        if (r1 != 8) goto L12;
        String r3 = "hev1";
    L17:
        int r6 = r5 | (r2 << 5);
        StringBuilder r7 = new StringBuilder();
        r7.append(r3);
        String r8 = ".0";
        r7.append(".0");
        r7.append(r1);
        if (r6 < 10) goto L21;
        r8 = ".";
    L21:
        r7.append(r8);
        r7.append(r6);
        return new zzado(r1, r6, r7.toString());
    L12:
        if (r1 != 9) goto L14;
        r3 = "avc3";
        goto L17
    L14:
        return null;
    L16:
        r3 = "dvhe";
        goto L17
    }
}
