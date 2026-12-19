package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzamk {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;

    private zzamk(int r1, int r2, int r3, int r4, int r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    @Nullable
    public static zzamk zza(String r12) {
        zzeq.zzd(r12.startsWith("Format:"));
        String[] r13 = TextUtils.split(r12.substring(7), ",");
        int r2 = 0;
        int r4 = -1;
        int r5 = -1;
        int r6 = -1;
        int r7 = -1;
    L3:
        int r8 = r13.length;
        if (r2 >= r8) goto L31;
        String r3 = zzfxm.zza(r13[r2].trim());
        switch(r3.hashCode()) {
            case 100571: goto L18;
            case 3556653: goto L15;
            case 109757538: goto L12;
            case 109780401: goto L9;
            default: goto L20;
        };
    L20:
        byte r9 = -1;
    L21:
        if (r9 == 0) goto L29;
        if (r9 == 1) goto L28;
        if (r9 == 2) goto L27;
        if (r9 != 3) goto L30;
        r7 = r2;
    L30:
        r2 = r2 + 1;
        goto L3
    L27:
        r6 = r2;
        goto L30
    L28:
        r5 = r2;
        goto L30
    L29:
        r4 = r2;
        goto L30
    L9:
        if (r3.equals("style") == false) goto L20;
        r9 = 2;
        goto L21
    L12:
        if (r3.equals("start") == false) goto L20;
        r9 = 0;
        goto L21
    L15:
        if (r3.equals("text") == false) goto L20;
        r9 = 3;
        goto L21
    L18:
        if (r3.equals("end") == false) goto L20;
        r9 = 1;
        goto L21
    L31:
        if (r4 == (-1)) goto L36;
        if (r5 == (-1)) goto L44;
        if (r7 != (-1)) goto L35;
        return null;
    L35:
        return new zzamk(r4, r5, r6, r7, r8);
    L44:
        return null;
    L36:
        return null;
    }
}
