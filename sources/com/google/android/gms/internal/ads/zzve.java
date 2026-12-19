package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzve implements zzhb {
    private final zzhb zza;
    private final int zzb;
    private final zzvd zzc;
    private final byte[] zzd;
    private int zze;

    public zzve(zzhb r3, int r4, zzvd r5) {
        if (r4 <= 0) goto L5;
        boolean r1 = true;
    L6:
        zzeq.zzd(r1);
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = new byte[1];
        this.zze = r4;
        return;
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r7, int r8, int r9) throws IOException {
        int r0 = this.zze;
        if (r0 != 0) goto L23;
        int r4 = 0;
        if (this.zza.zza(this.zzd, 0, 1) == (-1)) goto L15;
        int r1 = (this.zzd[0] & 255) << 4;
        if (r1 == 0) goto L22;
        byte[] r2 = new byte[r1];
        int r3 = r1;
    L11:
        if (r3 <= 0) goto L16;
        int r5 = this.zza.zza(r2, r4, r3);
        if (r5 == (-1)) goto L15;
        r4 = r4 + r5;
        r3 = r3 - r5;
    L16:
        if (r1 <= 0) goto L20;
        int r6 = r1 - 1;
        if (r2[r6] != 0) goto L20;
        r1 = r6;
    L20:
        if (r1 <= 0) goto L22;
        this.zzc.zza(new zzfu(r2, r1));
    L22:
        r0 = this.zzb;
        this.zze = r0;
    L15:
        return -1;
    L23:
        int r10 = this.zza.zza(r7, r8, Math.min(r0, r9));
        if (r10 == (-1)) goto L26;
        this.zze -= r10;
    L26:
        return r10;
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final long zzb(zzhh r1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    @Nullable
    public final Uri zzc() {
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzd() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final Map zze() {
        return this.zza.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzf(zzie r2) {
        r2.getClass();
        this.zza.zzf(r2);
    }
}
