package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzub {
    public final String zza;
    public final boolean zzb;
    public final boolean zzc;

    public zzub(String r1, boolean r2, boolean r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (r5.getClass() != zzub.class) goto L17;
        zzub r6 = (zzub) r5;
        if (TextUtils.equals(this.zza, r6.zza) == false) goto L17;
        if (this.zzb != r6.zzb) goto L17;
        if (this.zzc != r6.zzc) goto L17;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() + 31;
        int r2 = 1237;
        if (true == this.zzb) goto L5;
        int r1 = 1237;
    L6:
        int r3 = ((r0 * 31) + r1) * 31;
        if (true != this.zzc) goto L11;
        r2 = 1231;
    L11:
        return r3 + r2;
    L5:
        r1 = 1231;
        goto L6
    }
}
