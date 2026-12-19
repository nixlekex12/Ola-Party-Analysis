package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzhdi implements zzhdz {
    private final zzhde zza;
    private final zzheq zzb;
    private final boolean zzc;
    private final zzhaz zzd;

    private zzhdi(zzheq r1, zzhaz r2, zzhde r3) {
        this.zzb = r1;
        this.zzc = r2.zzj(r3);
        this.zzd = r2;
        this.zza = r3;
    }

    static zzhdi zzc(zzheq r1, zzhaz r2, zzhde r3) {
        return new zzhdi(r1, r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final int zza(Object r3) {
        zzheq r0 = this.zzb;
        int r1 = r0.zzb(r0.zzd(r3));
        if (this.zzc == true) goto L5;
        return r1;
    L5:
        return r1 + this.zzd.zzb(r3).zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final int zzb(Object r3) {
        int r0 = this.zzb.zzd(r3).hashCode();
        if (this.zzc == true) goto L5;
        return r0;
    L5:
        return (r0 * 53) + this.zzd.zzb(r3).zza.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final Object zze() {
        zzhde r0 = this.zza;
        if ((r0 instanceof zzhbo) == false) goto L7;
        return ((zzhbo) r0).zzbj();
    L7:
        return r0.zzcY().zzbs();
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final void zzf(Object r2) {
        this.zzb.zzm(r2);
        this.zzd.zzf(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final void zzg(Object r2, Object r3) {
        zzheb.zzr(this.zzb, r2, r3);
        if (this.zzc == false) goto L6;
        zzheb.zzq(this.zzd, r2, r3);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final void zzh(Object r11, zzhdr r12, zzhay r13) throws IOException {
        zzheq r0 = this.zzb;
        Object r1 = r0.zzc(r11);
        zzhaz r2 = this.zzd;
        zzhbd r3 = r2.zzc(r11);
    L44:
    L41:
        th = move-exception;
        r0.zzn(r11, r1);
        throw th;
    L4:
        if (r12.zzc() == Integer.MAX_VALUE) goto L17;
        int r4 = r12.zzd();     // Catch: Throwable -> L41
        if (r4 != 11) goto L9;
        int r5 = 0;
        Object r6 = null;
        zzhac r7 = null;
    L21:
        if (r12.zzc() == Integer.MAX_VALUE) goto L34;
        int r8 = r12.zzd();     // Catch: Throwable -> L41
        if (r8 == 16) goto L25;
        if (r8 == 26) goto L28;
        if (r12.zzQ() == true) goto L21;
    L28:
        if (r6 != null) goto L29;
        r7 = r12.zzp();     // Catch: Throwable -> L41
        goto L21
    L29:
        r2.zzg(r12, r6, r13, r3);     // Catch: Throwable -> L41
        goto L21
    L25:
        r5 = r12.zzj();     // Catch: Throwable -> L41
        r6 = r2.zzd(r13, this.zza, r5);     // Catch: Throwable -> L41
    L34:
        if (r12.zzd() != 12) goto L40;
        if (r7 == null) goto L44;
        if (r6 != null) goto L37;
        r0.zzk(r1, r5, r7);     // Catch: Throwable -> L41
        goto L44
    L37:
        r2.zzh(r7, r6, r13, r3);     // Catch: Throwable -> L41
        goto L44
    L40:
        throw zzhcd.zzb();     // Catch: Throwable -> L41
    L9:
        if ((r4 & 7) != 2) goto L14;
        Object r9 = r2.zzd(r13, this.zza, r4 >>> 3);     // Catch: Throwable -> L41
        if (r9 != null) goto L12;
        boolean r10 = r0.zzr(r1, r12);     // Catch: Throwable -> L41
    L15:
        if (r10 == false) goto L17;
    L12:
        r2.zzg(r12, r9, r13, r3);     // Catch: Throwable -> L41
        goto L44
    L14:
        r10 = r12.zzQ();     // Catch: Throwable -> L41
    L17:
        r0.zzn(r11, r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final void zzi(Object r1, byte[] r2, int r3, int r4, zzgzn r5) throws IOException {
        zzhbo r6 = (zzhbo) r1;
        if (r6.zzt != zzher.zzc()) goto L6;
        r6.zzt = zzher.zzf();
    L6:
        zzhbk r7 = (zzhbk) r1;
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final void zzj(Object r6, zzhfi r7) throws IOException {
        Iterator r0 = this.zzd.zzb(r6).zzg();
    L4:
        if (r0.hasNext() == false) goto L18;
        Map.Entry r1 = (Map.Entry) r0.next();
        zzhbc r2 = (zzhbc) r1.getKey();
        if (r2.zze() != zzhfh.zzi) goto L17;
        if (r2.zzg() == true) goto L17;
        if (r2.zzf() == true) goto L17;
        boolean r3 = r1 instanceof zzhch;
        int r4 = r2.zza();
        if (r3 == false) goto L14;
        Object r5 = ((zzhch) r1).zza().zzb();
    L15:
        r7.zzw(r4, r5);
        goto L4
    L14:
        r5 = r1.getValue();
    L17:
        throw new IllegalStateException("Found invalid MessageSet item.");
    L18:
        zzheq r8 = this.zzb;
        r8.zzp(r8.zzd(r6), r7);
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final boolean zzk(Object r3, Object r4) {
        zzheq r0 = this.zzb;
        if (r0.zzd(r3).equals(r0.zzd(r4)) == true) goto L7;
        return false;
    L7:
        if (this.zzc == true) goto L9;
        return true;
    L9:
        return this.zzd.zzb(r3).equals(this.zzd.zzb(r4));
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final boolean zzl(Object r2) {
        return this.zzd.zzb(r2).zzl();
    }
}
