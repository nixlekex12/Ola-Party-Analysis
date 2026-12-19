package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzpn {
    public static final zzpn zza = null;
    public final int zzb;
    public final int zzc;

    @Nullable
    private final zzgbh zzd;

    static {
        if (zzgd.zza < 33) goto L8;
        zzgbg r3 = new zzgbg();
        int r4 = 1;
    L5:
        if (r4 > 10) goto L7;
        r3.zzf(Integer.valueOf(zzgd.zzh(r4)));
        r4 = r4 + 1;
        goto L5
    L7:
        zzpn r0 = new zzpn(2, r3.zzi());
    L9:
        zza = r0;
        return;
    L8:
        r0 = new zzpn(2, 10);
        goto L9
    }

    public zzpn(int r1, int r2) {
        this.zzb = r1;
        this.zzc = r2;
    }

    @RequiresApi
    public zzpn(int r2, Set r3) {
        this.zzb = r2;
        zzgbh r4 = zzgbh.zzl(r3);
        this.zzd = r4;
        zzgdi r5 = r4.zze();
        int r6 = 0;
    L4:
        if (r5.hasNext() == false) goto L6;
        r6 = Math.max(r6, Integer.bitCount(((Integer) r5.next()).intValue()));
        goto L4
    L6:
        this.zzc = r6;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzpn) == true) goto L8;
        return false;
    L8:
        zzpn r6 = (zzpn) r5;
        if (this.zzb == r6.zzb) goto L11;
    L15:
        return false;
    L11:
        if (this.zzc != r6.zzc) goto L15;
        if (zzgd.zzG(this.zzd, r6.zzd) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        zzgbh r0 = this.zzd;
        if (r0 != null) goto L5;
        int r1 = 0;
    L6:
        int r2 = this.zzb;
        int r3 = r2 * 31;
        return ((r3 + this.zzc) * 31) + r1;
    L5:
        r1 = r0.hashCode();
        goto L6
    }

    public final String toString() {
        return "AudioProfile[format=" + this.zzb + ", maxChannelCount=" + this.zzc + ", channelMasks=" + String.valueOf(this.zzd) + "]";
    }

    public final int zza(int r3, zzk r4) {
        if (this.zzd == null) goto L7;
        return this.zzc;
    L7:
        if (zzgd.zza >= 29) goto L9;
        int r5 = this.zzb;
        Integer r6 = (Integer) zzpp.zzb.getOrDefault(Integer.valueOf(r5), 0);
        r6.getClass();
        return r6.intValue();
    L9:
        return zzpl.zza(this.zzb, r3, r4);
    }

    public final boolean zzb(int r3) {
        if (this.zzd == null) goto L5;
        int r4 = zzgd.zzh(r3);
        if (r4 != 0) goto L13;
        return false;
    L13:
        return this.zzd.contains(Integer.valueOf(r4));
    L5:
        if (r3 > this.zzc) goto L8;
        return true;
    L8:
        return false;
    }
}
