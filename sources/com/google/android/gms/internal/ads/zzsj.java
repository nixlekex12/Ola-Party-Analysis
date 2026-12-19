package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
final class zzsj extends zzea {
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private byte[] zzh;
    private int zzi;
    private long zzj;

    public zzsj() {
        this.zzh = zzgd.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzea, com.google.android.gms.internal.ads.zzdz
    public final ByteBuffer zzb() {
        if (super.zzh() == false) goto L8;
        int r0 = this.zzi;
        if (r0 <= 0) goto L8;
        zzj(r0).put(this.zzh, 0, this.zzi).flip();
        this.zzi = 0;
    L8:
        return super.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final void zze(ByteBuffer r9) {
        int r0 = r9.position();
        int r1 = r9.limit();
        int r2 = r1 - r0;
        if (r2 == 0) goto L10;
        int r3 = Math.min(r2, this.zzg);
        this.zzj += (long) (r3 / this.zzb.zze);
        this.zzg -= r3;
        r9.position(r0 + r3);
        if (this.zzg > 0) goto L9;
        int r4 = r2 - r3;
        int r5 = (this.zzi + r4) - this.zzh.length;
        ByteBuffer r6 = zzj(r5);
        int r7 = Math.max(0, Math.min(r5, this.zzi));
        r6.put(this.zzh, 0, r7);
        int r8 = Math.max(0, Math.min(r5 - r7, r4));
        r9.limit(r9.position() + r8);
        r6.put(r9);
        r9.limit(r1);
        int r10 = r4 - r8;
        int r11 = this.zzi - r7;
        this.zzi = r11;
        byte[] r12 = this.zzh;
        System.arraycopy(r12, r7, r12, 0, r11);
        r9.get(this.zzh, this.zzi, r10);
        this.zzi += r10;
        r6.flip();
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzea, com.google.android.gms.internal.ads.zzdz
    public final boolean zzh() {
        if (super.zzh() == true) goto L5;
        return false;
    L5:
        if (this.zzi != 0) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzea
    public final zzdx zzi(zzdx r3) throws zzdy {
        if (r3.zzd != 2) goto L12;
        this.zzf = true;
        if (this.zzd == 0) goto L7;
        return r3;
    L7:
        if (this.zze == 0) goto L10;
        return r3;
    L10:
        return zzdx.zza;
    L12:
        throw new zzdy("Unhandled input format:", r3);
    }

    @Override // com.google.android.gms.internal.ads.zzea
    protected final void zzk() {
        if (this.zzf == false) goto L5;
        this.zzf = false;
        int r0 = this.zze;
        int r2 = this.zzb.zze;
        this.zzh = new byte[r0 * r2];
        this.zzg = this.zzd * r2;
    L5:
        this.zzi = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzea
    protected final void zzl() {
        if (this.zzf == false) goto L9;
        int r0 = this.zzi;
        if (r0 <= 0) goto L7;
        this.zzj += (long) (r0 / this.zzb.zze);
    L7:
        this.zzi = 0;
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzea
    protected final void zzm() {
        this.zzh = zzgd.zzf;
    }

    public final long zzo() {
        return this.zzj;
    }

    public final void zzp() {
        this.zzj = 0;
    }

    public final void zzq(int r1, int r2) {
        this.zzd = r1;
        this.zze = r2;
    }
}
