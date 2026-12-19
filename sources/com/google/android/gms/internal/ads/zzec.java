package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class zzec implements zzdz {
    private int zzb;
    private float zzc;
    private float zzd;
    private zzdx zze;
    private zzdx zzf;
    private zzdx zzg;
    private zzdx zzh;
    private boolean zzi;

    @Nullable
    private zzeb zzj;
    private ByteBuffer zzk;
    private ShortBuffer zzl;
    private ByteBuffer zzm;
    private long zzn;
    private long zzo;
    private boolean zzp;

    public zzec() {
        this.zzc = 1.0f;
        this.zzd = 1.0f;
        zzdx r0 = zzdx.zza;
        this.zze = r0;
        this.zzf = r0;
        this.zzg = r0;
        this.zzh = r0;
        ByteBuffer r1 = zzdz.zza;
        this.zzk = r1;
        this.zzl = r1.asShortBuffer();
        this.zzm = r1;
        this.zzb = -1;
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final zzdx zza(zzdx r4) throws zzdy {
        if (r4.zzd != 2) goto L10;
        int r0 = this.zzb;
        if (r0 != (-1)) goto L7;
        r0 = r4.zzb;
    L7:
        this.zze = r4;
        zzdx r2 = new zzdx(r0, r4.zzc, 2);
        this.zzf = r2;
        this.zzi = true;
        return r2;
    L10:
        throw new zzdy("Unhandled input format:", r4);
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final ByteBuffer zzb() {
        zzeb r0 = this.zzj;
        if (r0 == null) goto L11;
        int r1 = r0.zza();
        if (r1 <= 0) goto L11;
        if (this.zzk.capacity() >= r1) goto L9;
        ByteBuffer r2 = ByteBuffer.allocateDirect(r1).order(ByteOrder.nativeOrder());
        this.zzk = r2;
        this.zzl = r2.asShortBuffer();
    L10:
        r0.zzd(this.zzl);
        this.zzo += (long) r1;
        this.zzk.limit(r1);
        this.zzm = this.zzk;
        goto L11
    L9:
        this.zzk.clear();
        this.zzl.clear();
    L11:
        ByteBuffer r3 = this.zzm;
        this.zzm = zzdz.zza;
        return r3;
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final void zzc() {
        if (zzg() == false) goto L10;
        zzdx r0 = this.zze;
        this.zzg = r0;
        zzdx r1 = this.zzf;
        this.zzh = r1;
        if (this.zzi == false) goto L7;
        this.zzj = new zzeb(r0.zzb, r0.zzc, this.zzc, this.zzd, r1.zzb);
        goto L10
    L7:
        zzeb r2 = this.zzj;
        if (r2 == null) goto L10;
        r2.zzc();
    L10:
        this.zzm = zzdz.zza;
        this.zzn = 0;
        this.zzo = 0;
        this.zzp = false;
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final void zzd() {
        zzeb r0 = this.zzj;
        if (r0 == null) goto L5;
        r0.zze();
    L5:
        this.zzp = true;
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final void zze(ByteBuffer r8) {
        if (r8.hasRemaining() == true) goto L5;
        return;
    L5:
        zzeb r0 = this.zzj;
        r0.getClass();
        ShortBuffer r1 = r8.asShortBuffer();
        int r2 = r8.remaining();
        this.zzn += (long) r2;
        r0.zzf(r1);
        r8.position(r8.position() + r2);
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final void zzf() {
        this.zzc = 1.0f;
        this.zzd = 1.0f;
        zzdx r0 = zzdx.zza;
        this.zze = r0;
        this.zzf = r0;
        this.zzg = r0;
        this.zzh = r0;
        ByteBuffer r1 = zzdz.zza;
        this.zzk = r1;
        this.zzl = r1.asShortBuffer();
        this.zzm = r1;
        this.zzb = -1;
        this.zzi = false;
        this.zzj = null;
        this.zzn = 0;
        this.zzo = 0;
        this.zzp = false;
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final boolean zzg() {
        if (this.zzf.zzb != (-1)) goto L5;
        return false;
    L5:
        if (Math.abs(this.zzc - 1.0f) < 1.0E-4f) goto L7;
    L12:
        return true;
    L7:
        if (Math.abs(this.zzd - 1.0f) >= 1.0E-4f) goto L12;
        if (this.zzf.zzb == this.zze.zzb) goto L15;
        return true;
    L15:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final boolean zzh() {
        if (this.zzp == false) goto L10;
        zzeb r0 = this.zzj;
        if (r0 != null) goto L7;
        return true;
    L7:
        if (r0.zza() != 0) goto L10;
        return true;
    L10:
        return false;
    }

    public final long zzi(long r17) {
        long r5 = this.zzo;
        if (r5 < 1024) goto L10;
        long r1 = this.zzn;
        zzeb r3 = this.zzj;
        r3.getClass();
        long r4 = r1 - ((long) r3.zzb());
        int r2 = this.zzh.zzb;
        int r6 = this.zzg.zzb;
        if (r2 != r6) goto L8;
        return zzgd.zzt(r17, r4, r5, RoundingMode.FLOOR);
    L8:
        return zzgd.zzt(r17, r4 * ((long) r2), r5 * ((long) r6), RoundingMode.FLOOR);
    L10:
        return (long) (((double) this.zzc) * r17);
    }

    public final void zzj(float r2) {
        if (this.zzd == r2) goto L6;
        this.zzd = r2;
        this.zzi = true;
        return;
    }

    public final void zzk(float r2) {
        if (this.zzc == r2) goto L6;
        this.zzc = r2;
        this.zzi = true;
        return;
    }
}
