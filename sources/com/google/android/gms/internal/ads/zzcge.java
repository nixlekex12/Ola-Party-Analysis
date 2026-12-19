package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzcge implements zzhb {
    private final zzhb zza;
    private final long zzb;
    private final zzhb zzc;
    private long zzd;
    private Uri zze;

    zzcge(zzhb r1, int r2, zzhb r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r9, int r10, int r11) throws IOException {
        long r0 = this.zzd;
        long r2 = this.zzb;
        if (r0 >= r2) goto L5;
        int r1 = this.zza.zza(r9, r10, (int) Math.min(r11, r2 - r0));
        long r3 = this.zzd + ((long) r1);
        this.zzd = r3;
        int r4 = r1;
        r0 = r3;
    L7:
        if (r0 < this.zzb) goto L10;
        int r12 = this.zzc.zza(r9, r10 + r4, r11 - r4);
        int r5 = r4 + r12;
        this.zzd += (long) r12;
        return r5;
    L10:
        return r4;
    L5:
        r4 = 0;
        goto L7
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final long zzb(zzhh r21) throws IOException {
        this.zze = r21.zza;
        long r5 = r21.zze;
        long r2 = this.zzb;
        zzhh r10 = null;
        if (r5 < r2) goto L5;
        zzhh r3 = null;
    L9:
        long r4 = r21.zzf;
        if (r4 != (-1)) goto L12;
    L14:
        long r15 = Math.max(this.zzb, r21.zze);
        long r6 = r21.zzf;
        if (r6 == (-1)) goto L17;
        long r17 = Math.min(r6, (r21.zze + r6) - this.zzb);
    L18:
        r10 = new zzhh(r21.zza, r15, r17, null);
    L19:
        long r7 = 0;
        if (r3 == null) goto L22;
        long r8 = this.zza.zzb(r3);
    L23:
        if (r10 == null) goto L25;
        r7 = this.zzc.zzb(r10);
    L25:
        this.zzd = r21.zze;
        if (r8 != (-1)) goto L28;
    L32:
        return -1;
    L28:
        if (r7 == (-1)) goto L32;
        return r8 + r7;
    L22:
        r8 = 0;
        goto L23
    L17:
        r17 = -1;
        goto L18
    L12:
        if ((r21.zze + r4) > this.zzb) goto L14;
    L5:
        long r9 = r21.zzf;
        long r11 = r2 - r5;
        if (r9 == (-1)) goto L8;
        r11 = Math.min(r9, r11);
    L8:
        r3 = new zzhh(r21.zza, r5, r11, null);
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final Uri zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzd() throws IOException {
        this.zza.zzd();
        this.zzc.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final Map zze() {
        return zzgbf.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzf(zzie r1) {
    }
}
