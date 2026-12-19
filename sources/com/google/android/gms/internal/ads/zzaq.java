package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaq {
    public final zzt zza;

    /* synthetic */ zzaq(zzt r1, int r2, int r3, float r4, long r5, zzap r7) {
        String r6 = "width must be positive, but is: " + r2;
        boolean r8 = true;
        if (r2 <= 0) goto L5;
        boolean r9 = true;
    L6:
        zzeq.zze(r9, r6);
        String r10 = "height must be positive, but is: " + r3;
        if (r3 > 0) goto L10;
        r8 = false;
    L10:
        zzeq.zze(r8, r10);
        this.zza = r1;
        return;
    L5:
        r9 = false;
        goto L6
    }
}
