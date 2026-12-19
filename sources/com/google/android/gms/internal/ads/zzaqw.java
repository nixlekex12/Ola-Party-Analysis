package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaqw {
    private final String zza;
    private final String zzb;

    public zzaqw(String r1, String r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (zzaqw.class != r5.getClass()) goto L15;
        zzaqw r6 = (zzaqw) r5;
        if (TextUtils.equals(this.zza, r6.zza) == false) goto L15;
        if (TextUtils.equals(this.zzb, r6.zzb) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        return "Header[name=" + this.zza + ",value=" + this.zzb + "]";
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
