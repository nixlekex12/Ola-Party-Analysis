package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
final class zzhar extends zzhao {
    private final OutputStream zzg;

    zzhar(OutputStream r1, int r2) {
        super(r2);
        if (r1 == null) goto L7;
        this.zzg = r1;
        return;
    L7:
        throw new NullPointerException("out");
    }

    private final void zzJ() throws IOException {
        int r0 = this.zzc;
        this.zzg.write(this.zza, 0, r0);
        this.zzc = 0;
    }

    private final void zzK(int r3) throws IOException {
        if ((this.zzb - this.zzc) >= r3) goto L6;
        zzJ();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzL() throws IOException {
        if (this.zzc <= 0) goto L6;
        zzJ();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzM(byte r3) throws IOException {
        if (this.zzc != this.zzb) goto L5;
        zzJ();
    L5:
        zzc(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzN(int r2, boolean r3) throws IOException {
        zzK(11);
        zzf(r2 << 3);
        zzc(r3 ? 1 : 0);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzO(int r1, zzhac r2) throws IOException {
        zzu((r1 << 3) | 2);
        zzu(r2.zzd());
        r2.zzo(this);
    }

    @Override // com.google.android.gms.internal.ads.zzhat, com.google.android.gms.internal.ads.zzgzq
    public final void zza(byte[] r1, int r2, int r3) throws IOException {
        zzr(r1, r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzh(int r2, int r3) throws IOException {
        zzK(14);
        zzf((r2 << 3) | 5);
        zzd(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzi(int r2) throws IOException {
        zzK(4);
        zzd(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzj(int r2, long r3) throws IOException {
        zzK(18);
        zzf((r2 << 3) | 1);
        zze(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzk(long r2) throws IOException {
        zzK(8);
        zze(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzl(int r2, int r3) throws IOException {
        zzK(20);
        zzf(r2 << 3);
        if (r3 < 0) goto L6;
        zzf(r3);
        return;
    L6:
        zzg(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzm(int r3) throws IOException {
        if (r3 < 0) goto L5;
        zzu(r3);
        return;
    L5:
        zzw(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    final void zzn(int r1, zzhde r2, zzhdz r3) throws IOException {
        zzu((r1 << 3) | 2);
        zzu(((zzgzi) r2).zzaM(r3));
        r3.zzj(r2, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzo(int r2, zzhde r3) throws IOException {
        zzu(11);
        zzt(2, r2);
        zzu(26);
        zzu(r3.zzaY());
        r3.zzda(this);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzp(int r2, zzhac r3) throws IOException {
        zzu(11);
        zzt(2, r2);
        zzO(3, r3);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzq(int r1, String r2) throws IOException {
        zzu((r1 << 3) | 2);
        zzx(r2);
    }

    public final void zzr(byte[] r4, int r5, int r6) throws IOException {
        int r0 = this.zzb;
        int r1 = this.zzc;
        int r2 = r0 - r1;
        if (r2 < r6) goto L7;
        System.arraycopy(r4, r5, this.zza, r1, r6);
        this.zzc += r6;
    L5:
        this.zzd += r6;
        return;
    L7:
        System.arraycopy(r4, r5, this.zza, r1, r2);
        int r7 = r5 + r2;
        this.zzc = this.zzb;
        this.zzd += r2;
        zzJ();
        r6 = r6 - r2;
        if (r6 > this.zzb) goto L10;
        System.arraycopy(r4, r7, this.zza, 0, r6);
        this.zzc = r6;
        goto L5
    L10:
        this.zzg.write(r4, r7, r6);
        goto L5
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzs(int r1, int r2) throws IOException {
        zzu((r1 << 3) | r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzt(int r2, int r3) throws IOException {
        zzK(20);
        zzf(r2 << 3);
        zzf(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzu(int r2) throws IOException {
        zzK(5);
        zzf(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzv(int r2, long r3) throws IOException {
        zzK(20);
        zzf(r2 << 3);
        zzg(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final void zzw(long r2) throws IOException {
        zzK(10);
        zzg(r2);
    }

    public final void zzx(String r6) throws IOException {
        int r0 = r6.length() * 3;     // Catch: zzhfe -> L22
        int r1 = zzhat.zzD(r0);     // Catch: zzhfe -> L22
        int r2 = r1 + r0;     // Catch: zzhfe -> L22
        int r3 = this.zzb;     // Catch: zzhfe -> L22
        if (r2 <= r3) goto L7;
        byte[] r4 = new byte[r0];     // Catch: zzhfe -> L22
        int r5 = zzhff.zzd(r6, r4, 0, r0);     // Catch: zzhfe -> L22
        zzu(r5);     // Catch: zzhfe -> L22
        zzr(r4, 0, r5);     // Catch: zzhfe -> L22
        return;
    L7:
        if (r2 <= (r3 - this.zzc)) goto L9;
        zzJ();     // Catch: zzhfe -> L22
    L9:
        int r7 = zzhat.zzD(r6.length());     // Catch: zzhfe -> L22
        int r8 = this.zzc;     // Catch: zzhfe -> L22
        if (r7 != r1) goto L13;
        int r9 = r8 + r7;
        this.zzc = r9;     // Catch: ArrayIndexOutOfBoundsException -> L16 zzhfe -> L19
        int r10 = zzhff.zzd(r6, this.zza, r9, this.zzb - r9);     // Catch: ArrayIndexOutOfBoundsException -> L16 zzhfe -> L19
        this.zzc = r8;     // Catch: ArrayIndexOutOfBoundsException -> L16 zzhfe -> L19
        int r11 = (r10 - r8) - r7;     // Catch: ArrayIndexOutOfBoundsException -> L16 zzhfe -> L19
        zzf(r11);     // Catch: ArrayIndexOutOfBoundsException -> L16 zzhfe -> L19
        this.zzc = r10;     // Catch: ArrayIndexOutOfBoundsException -> L16 zzhfe -> L19
    L14:
        this.zzd += r11;     // Catch: ArrayIndexOutOfBoundsException -> L16 zzhfe -> L19
        return;
    L13:
        r11 = zzhff.zze(r6);     // Catch: ArrayIndexOutOfBoundsException -> L16 zzhfe -> L19
        zzf(r11);     // Catch: ArrayIndexOutOfBoundsException -> L16 zzhfe -> L19
        this.zzc = zzhff.zzd(r6, this.zza, this.zzc, r11);     // Catch: ArrayIndexOutOfBoundsException -> L16 zzhfe -> L19
    L19:
        e = move-exception;
        this.zzd -= this.zzc - r8;     // Catch: zzhfe -> L22
        this.zzc = r8;     // Catch: zzhfe -> L22
        throw e;     // Catch: zzhfe -> L22
    L16:
        e = move-exception;
        throw new zzhaq(e);     // Catch: zzhfe -> L22
    L22:
        e = move-exception;
        zzH(r6, e);
    }
}
