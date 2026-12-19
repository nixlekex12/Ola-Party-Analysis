package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzur implements zzxf {
    public final zzxf zza;
    final /* synthetic */ zzus zzb;
    private boolean zzc;

    public zzur(zzus r1, zzxf r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzxf
    public final int zza(zzlj r13, zzin r14, int r15) {
        zzus r0 = this.zzb;
        if (r0.zzq() == false) goto L6;
        return -3;
    L6:
        if (this.zzc == false) goto L9;
        r14.zzc(4);
        return -4;
    L9:
        long r1 = r0.zzb();
        int r16 = this.zza.zza(r13, r14, r15);
        if (r16 != (-5)) goto L22;
        zzan r17 = r13.zza;
        r17.getClass();
        int r18 = r17.zzD;
        int r2 = 0;
        if (r18 != 0) goto L17;
        if (r17.zzE == 0) goto L21;
        r18 = 0;
    L21:
        return -5;
    L17:
        if (this.zzb.zzb != Long.MIN_VALUE) goto L20;
        r2 = r17.zzE;
    L20:
        zzal r19 = r17.zzb();
        r19.zzF(r18);
        r19.zzG(r2);
        r13.zza = r19.zzad();
        goto L21
    L22:
        long r8 = this.zzb.zzb;
        if (r8 == Long.MIN_VALUE) goto L34;
        if (r16 == (-4)) goto L26;
    L27:
        if (r16 != (-3)) goto L34;
        if (r1 != Long.MIN_VALUE) goto L34;
        if (r14.zzd == true) goto L34;
    L32:
        r14.zzb();
        r14.zzc(4);
        this.zzc = true;
        return -4;
    L26:
        if (r14.zze >= r8) goto L32;
    L34:
        return r16;
    }

    @Override // com.google.android.gms.internal.ads.zzxf
    public final int zzb(long r2) {
        if (this.zzb.zzq() == false) goto L7;
        return -3;
    L7:
        return this.zza.zzb(r2);
    }

    public final void zzc() {
        this.zzc = false;
    }

    @Override // com.google.android.gms.internal.ads.zzxf
    public final void zzd() throws IOException {
        this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzxf
    public final boolean zze() {
        if (this.zzb.zzq() == false) goto L5;
        return false;
    L5:
        if (this.zza.zze() == false) goto L10;
        return true;
    L10:
        return false;
    }
}
