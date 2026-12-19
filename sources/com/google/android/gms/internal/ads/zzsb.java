package com.google.android.gms.internal.ads;

import com.huawei.hms.support.api.entity.core.JosStatusCodes;

/* JADX INFO: loaded from: classes3.dex */
public final class zzsb implements zzrk {
    protected zzsb(zzsa r1) {
    }

    protected static int zza(int r2, int r3, int r4) {
        return zzgea.zzb(((((long) r2) * ((long) r3)) * ((long) r4)) / 1000000);
    }

    protected static int zzb(int r0) {
        switch(r0) {
            case 5: goto L29;
            case 6: goto L27;
            case 7: goto L25;
            case 8: goto L23;
            case 9: goto L21;
            case 10: goto L19;
            case 11: goto L17;
            case 12: goto L15;
            case 13: goto L4;
            case 14: goto L13;
            case 15: goto L11;
            case 16: goto L9;
            case 17: goto L7;
            case 18: goto L27;
            case 19: goto L4;
            case 20: goto L5;
            default: goto L4;
        };
    L5:
        return 63750;
    L7:
        return 336000;
    L9:
        return 256000;
    L11:
        return JosStatusCodes.RTN_CODE_COMMON_ERROR;
    L13:
        return 3062500;
    L15:
        return 7000;
    L17:
        return 16000;
    L19:
        return 100000;
    L21:
        return 40000;
    L23:
        return 2250000;
    L25:
        return 192000;
    L27:
        return 768000;
    L29:
        return 80000;
    L4:
        throw new IllegalArgumentException();
    }
}
