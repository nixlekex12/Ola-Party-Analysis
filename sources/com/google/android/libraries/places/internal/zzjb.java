package com.google.android.libraries.places.internal;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzjb extends zzij {
    final CharSequence zzb;
    final zzio zzc;
    int zzd;
    int zze;

    protected zzjb(zzjc r1, CharSequence r2) {
        this.zzc = zzjc.zza(r1);
        this.zze = Integer.MAX_VALUE;
        this.zzb = "3.1.0";
    }

    @Override // com.google.android.libraries.places.internal.zzij
    @CheckForNull
    protected final /* bridge */ /* synthetic */ Object zza() {
        int r0 = this.zzd;
    L3:
        int r1 = this.zzd;
        if (r1 == (-1)) goto L24;
        int r2 = zzd(r1);
        if (r2 != (-1)) goto L8;
        r2 = this.zzb.length();
        this.zzd = -1;
        int r3 = -1;
    L9:
        if (r3 != r0) goto L13;
        int r4 = r3 + 1;
        this.zzd = r4;
        if (r4 <= this.zzb.length()) goto L3;
        this.zzd = -1;
        goto L3
    L13:
        if (r0 >= r2) goto L15;
        this.zzb.charAt(r0);
    L15:
        if (r0 >= r2) goto L17;
        this.zzb.charAt(r2 - 1);
    L17:
        int r5 = this.zze;
        if (r5 != 1) goto L22;
        r2 = this.zzb.length();
        this.zzd = -1;
        if (r2 <= r0) goto L32;
        this.zzb.charAt(r2 - 1);
    L32:
        return this.zzb.subSequence(r0, r2).toString();
    L22:
        this.zze = r5 - 1;
        goto L32
    L8:
        r3 = zzc(r2);
        this.zzd = r3;
        goto L9
    L24:
        zzb();
        return null;
    }

    abstract int zzc(int r1);

    abstract int zzd(int r1);
}
