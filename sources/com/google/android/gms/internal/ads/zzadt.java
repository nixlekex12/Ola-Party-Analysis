package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzadt implements zzafa {
    private final byte[] zza;

    public zzadt() {
        this.zza = new byte[4096];
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final /* synthetic */ int zzf(zzu r1, int r2, boolean r3) {
        return zzaey.zza(this, r1, r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final int zzg(zzu r2, int r3, boolean r4, int r5) throws IOException {
        int r6 = r2.zza(this.zza, 0, Math.min(4096, r3));
        if (r6 != (-1)) goto L8;
        if (r4 == false) goto L7;
        return -1;
    L7:
        throw new EOFException();
    L8:
        return r6;
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final void zzl(zzan r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final /* synthetic */ void zzq(zzfu r1, int r2) {
        zzaey.zzb(this, r1, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final void zzr(zzfu r1, int r2, int r3) {
        r1.zzL(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzafa
    public final void zzs(long r1, int r3, int r4, int r5, @Nullable zzaez r6) {
    }
}
