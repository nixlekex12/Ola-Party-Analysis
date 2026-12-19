package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzheq {
    zzheq() {
    }

    abstract int zza(Object r1);

    abstract int zzb(Object r1);

    abstract Object zzc(Object r1);

    abstract Object zzd(Object r1);

    abstract Object zze(Object r1, Object r2);

    abstract Object zzf();

    abstract Object zzg(Object r1);

    abstract void zzh(Object r1, int r2, int r3);

    abstract void zzi(Object r1, int r2, long r3);

    abstract void zzj(Object r1, int r2, Object r3);

    abstract void zzk(Object r1, int r2, zzhac r3);

    abstract void zzl(Object r1, int r2, long r3);

    abstract void zzm(Object r1);

    abstract void zzn(Object r1, Object r2);

    abstract void zzo(Object r1, Object r2);

    abstract void zzp(Object r1, zzhfi r2) throws IOException;

    abstract void zzq(Object r1, zzhfi r2) throws IOException;

    final boolean zzr(Object r8, zzhdr r9) throws IOException {
        int r0 = r9.zzd();
        int r1 = r0 >>> 3;
        int r2 = r0 & 7;
        if (r2 == 0) goto L33;
        if (r2 != 1) goto L6;
        zzi(r8, r1, r9.zzk());
        return true;
    L6:
        if (r2 != 2) goto L8;
        zzk(r8, r1, r9.zzp());
        return true;
    L8:
        if (r2 == 3) goto L18;
        if (r2 != 4) goto L11;
        return false;
    L11:
        if (r2 != 5) goto L15;
        zzh(r8, r1, r9.zzf());
        return true;
    L15:
        throw zzhcd.zza();
    L18:
        Object r3 = zzf();
        int r4 = r1 << 3;
    L20:
        if (r9.zzc() == Integer.MAX_VALUE) goto L24;
        if (zzr(r3, r9) == true) goto L20;
    L24:
        if ((4 | r4) != r9.zzd()) goto L28;
        zzg(r3);
        zzj(r8, r1, r3);
        return true;
    L28:
        throw zzhcd.zzb();
    L33:
        zzl(r8, r1, r9.zzl());
        return true;
    }

    abstract boolean zzs(zzhdr r1);
}
