package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes3.dex */
public final class zzala implements zzadu {
    public static final zzaea zza = null;
    private zzadx zzb;
    private zzali zzc;
    private boolean zzd;

    static {
        zza = new zzakz();
    }

    public zzala() {
    }

    @EnsuresNonNullIf
    private final boolean zza(zzadv r9) throws IOException {
        zzalc r0 = new zzalc();
        if (r0.zzb(r9, true) == true) goto L5;
    L24:
        return false;
    L5:
        if ((r0.zza & 2) != 2) goto L24;
        int r1 = Math.min(r0.zze, 8);
        zzfu r2 = new zzfu(r1);
        zzadi r10 = (zzadi) r9;
        r10.zzm(r2.zzM(), 0, r1, false);
        r2.zzK(0);
        if (r2.zzb() >= 5) goto L10;
    L15:
        r2.zzK(0);
        if (zzafg.zzd(1, r2, true) == false) goto L20;
        zzali r11 = new zzalk();
    L14:
        this.zzc = r11;
        return true;
    L20:
        r2.zzK(0);
        if (zzale.zzd(r2) == false) goto L24;
        r11 = new zzale();
        goto L14
    L10:
        if (r2.zzm() != 127) goto L15;
        if (r2.zzu() != 1179402563) goto L15;
        r11 = new zzaky();
        goto L14
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r5, zzaeq r6) throws IOException {
        zzeq.zzb(this.zzb);
        if (this.zzc != null) goto L10;
        if (zza(r5) == false) goto L8;
        r5.zzj();
        goto L10
    L8:
        throw zzch.zza("Failed to determine bitstream type", null);
    L10:
        if (this.zzd == true) goto L13;
        zzafa r0 = this.zzb.zzw(0, 1);
        this.zzb.zzD();
        this.zzc.zzh(this.zzb, r0);
        this.zzd = true;
    L13:
        return this.zzc.zze(r5, r6);
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r1) {
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r2, long r4) {
        zzali r0 = this.zzc;
        if (r0 == null) goto L6;
        r0.zzj(r2, r4);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r1) throws IOException {
        return zza(r1);
    L4:
        return false;
    }
}
