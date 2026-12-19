package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
class zzgzy extends zzgzx {
    protected final byte[] zza;

    zzgzy(byte[] r2) {
        super(null);
        r2.getClass();
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzhac) == true) goto L9;
        return false;
    L9:
        if (zzd() == ((zzhac) r5).zzd()) goto L12;
        return false;
    L12:
        if (zzd() != 0) goto L15;
        return true;
    L15:
        if ((r5 instanceof zzgzy) == false) goto L24;
        zzgzy r6 = (zzgzy) r5;
        int r0 = zzr();
        int r1 = r6.zzr();
        if (r0 == 0) goto L22;
        if (r1 == 0) goto L22;
        if (r0 == r1) goto L22;
        return false;
    L22:
        return zzg(r6, 0, zzd());
    L24:
        return r5.equals(this);
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    public byte zza(int r2) {
        return this.zza[r2];
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    byte zzb(int r2) {
        return this.zza[r2];
    }

    protected int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    protected void zze(byte[] r2, int r3, int r4, int r5) {
        System.arraycopy(this.zza, r3, r2, r4, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzgzx
    final boolean zzg(zzhac r6, int r7, int r8) {
        if (r8 > r6.zzd()) goto L21;
        int r0 = r7 + r8;
        if (r0 > r6.zzd()) goto L19;
        if ((r6 instanceof zzgzy) == false) goto L17;
        zzgzy r9 = (zzgzy) r6;
        byte[] r1 = this.zza;
        byte[] r2 = r9.zza;
        int r3 = zzc() + r8;
        int r10 = zzc();
        int r11 = r9.zzc() + r7;
    L9:
        if (r10 >= r3) goto L14;
        if (r1[r10] != r2[r11]) goto L12;
        r10 = r10 + 1;
        r11 = r11 + 1;
        goto L9
    L12:
        return false;
    L14:
        return true;
    L17:
        return r6.zzk(r7, r0).equals(zzk(0, r8));
    L19:
        throw new IllegalArgumentException("Ran off end of other: " + r7 + ", " + r8 + ", " + r6.zzd());
    L21:
        throw new IllegalArgumentException("Length too large: " + r8 + zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    protected final int zzi(int r2, int r3, int r4) {
        int r0 = zzc() + r3;
        return zzhcb.zzb(r2, this.zza, r0, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    protected final int zzj(int r2, int r3, int r4) {
        int r0 = zzc() + r3;
        byte[] r5 = this.zza;
        return zzhff.zzf(r2, r5, r0, r4 + r0);
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    public final zzhac zzk(int r4, int r5) {
        int r6 = zzhac.zzq(r4, r5, zzd());
        if (r6 != 0) goto L7;
        return zzhac.zzb;
    L7:
        return new zzgzu(this.zza, zzc() + r4, r6);
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    public final zzham zzl() {
        return zzham.zzJ(this.zza, zzc(), zzd(), true);
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    protected final String zzm(Charset r5) {
        return new String(this.zza, zzc(), zzd(), r5);
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    public final ByteBuffer zzn() {
        return ByteBuffer.wrap(this.zza, zzc(), zzd()).asReadOnlyBuffer();
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    final void zzo(zzgzq r4) throws IOException {
        r4.zza(this.zza, zzc(), zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    public final boolean zzp() {
        int r0 = zzc();
        int r1 = zzd() + r0;
        return zzhff.zzj(this.zza, r0, r1);
    }
}
