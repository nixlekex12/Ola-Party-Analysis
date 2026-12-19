package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzuq implements zzwg {
    private final zzaea zza;

    @Nullable
    private zzadu zzb;

    @Nullable
    private zzadv zzc;

    public zzuq(zzaea r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzwg
    public final int zza(zzaeq r3) throws IOException {
        zzadu r0 = this.zzb;
        r0.getClass();
        zzadv r1 = this.zzc;
        r1.getClass();
        return r0.zzb(r1, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzwg
    public final long zzb() {
        zzadv r0 = this.zzc;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzwg
    public final void zzc() {
        zzadu r0 = this.zzb;
        if (r0 != null) goto L6;
        return;
    L6:
        if ((r0 instanceof zzajg) == false) goto L9;
        ((zzajg) r0).zza();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzwg
    public final void zzd(zzu r8, Uri r9, Map r10, long r11, long r13, zzadx r15) throws IOException {
        zzadi r6 = new zzadi(r8, r11, r13);
        this.zzc = r6;
        if (this.zzb == null) goto L5;
        return;
    L5:
        zzadu[] r12 = this.zza.zza(r9, r10);
        int r14 = r12.length;
        zzgaz r16 = zzgbc.zzi(r14);
        int r17 = 0;
        boolean r18 = false;
        if (r14 != 1) goto L8;
        this.zzb = r12[0];
    L48:
        this.zzb.zzd(r15);
        return;
    L8:
        int r1 = 0;
    L9:
        if (r1 >= r14) goto L38;
        zzadu r2 = r12[r1];
    L21:
        th = move-exception;
        if (this.zzb == null) goto L25;
    L26:
        r18 = true;
    L27:
        zzeq.zzf(r18);
        r6.zzj();
        throw th;
    L25:
        if (r6.zzf() != r11) goto L27;
    L12:
        if (r2.zzf(r6) == false) goto L15;
        this.zzb = r2;     // Catch: Throwable -> L21 EOFException -> L29
        goto L30
    L14:
        zzeq.zzf(true);
        r6.zzj();
        goto L38
    L15:
        r16.zzh(r2.zzc());     // Catch: Throwable -> L21 EOFException -> L29
        if (this.zzb == null) goto L19;
    L35:
        boolean r3 = true;
    L36:
        zzeq.zzf(r3);
        r6.zzj();
        r1 = r1 + 1;
        goto L9
    L19:
        if (r6.zzf() == r11) goto L35;
    L34:
        r3 = false;
    L30:
        if (this.zzb != null) goto L35;
        if (r6.zzf() != r11) goto L34;
    L38:
        if (this.zzb != null) goto L48;
        StringBuilder r19 = new StringBuilder();
    L40:
        int r110 = r12.length;
        if (r17 >= r110) goto L47;
        r19.append(r12[r17].getClass().getSimpleName());
        if (r17 >= (r110 - 1)) goto L45;
        r19.append(", ");
    L45:
        r17 = r17 + 1;
        goto L40
    L47:
        throw new zzxs("None of the available extractors (" + r19.toString() + ") could read the stream.", r9, r16.zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzwg
    public final void zze() {
        if (this.zzb == null) goto L5;
        this.zzb = null;
    L5:
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzwg
    public final void zzf(long r2, long r4) {
        zzadu r0 = this.zzb;
        r0.getClass();
        r0.zze(r2, r4);
    }
}
