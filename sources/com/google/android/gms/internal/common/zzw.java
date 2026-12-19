package com.google.android.gms.internal.common;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzw extends zzj {
    final CharSequence zzb;
    final zzo zzc;
    final boolean zzd;
    int zze;
    int zzf;

    protected zzw(zzx r2, CharSequence r3) {
        this.zzc = zzx.zza(r2);
        this.zzd = zzx.zzg(r2);
        this.zzf = Integer.MAX_VALUE;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.common.zzj
    @CheckForNull
    protected final /* bridge */ /* synthetic */ Object zza() {
    L2:
        int r0 = this.zze;
    L3:
        int r1 = this.zze;
        if (r1 == (-1)) goto L28;
        int r2 = zzd(r1);
        if (r2 != (-1)) goto L8;
        r2 = this.zzb.length();
        this.zze = -1;
        int r3 = -1;
    L9:
        if (r3 != r0) goto L13;
        int r4 = r3 + 1;
        this.zze = r4;
        if (r4 <= this.zzb.length()) goto L3;
        this.zze = -1;
        goto L3
    L13:
        if (r0 >= r2) goto L15;
        this.zzb.charAt(r0);
    L15:
        if (r0 >= r2) goto L18;
        this.zzb.charAt(r2 - 1);
    L18:
        if (this.zzd == false) goto L21;
        if (r0 == r2) goto L2;
    L21:
        int r5 = this.zzf;
        if (r5 != 1) goto L26;
        r2 = this.zzb.length();
        this.zze = -1;
        if (r2 <= r0) goto L39;
        this.zzb.charAt(r2 - 1);
    L39:
        return this.zzb.subSequence(r0, r2).toString();
    L26:
        this.zzf = r5 - 1;
        goto L39
    L8:
        r3 = zzc(r2);
        this.zze = r3;
        goto L9
    L28:
        zzb();
        return null;
    }

    abstract int zzc(int r1);

    abstract int zzd(int r1);
}
