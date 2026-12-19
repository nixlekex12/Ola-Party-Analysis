package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class zzhdu {
    private final ArrayDeque zza;

    private zzhdu() {
        this.zza = new ArrayDeque();
    }

    /* synthetic */ zzhdu(zzhdt r1) {
        this.zza = new ArrayDeque();
    }

    static /* bridge */ /* synthetic */ zzhac zza(zzhdu r2, zzhac r3, zzhac r4) {
        r2.zzb(r3);
        r2.zzb(r4);
        zzhac r5 = (zzhac) r2.zza.pop();
    L4:
        if (r2.zza.isEmpty() == true) goto L6;
        r5 = new zzhdy((zzhac) r2.zza.pop(), r5, null);
        goto L4
    L6:
        return r5;
    }

    private final void zzb(zzhac r6) {
        if (r6.zzh() == false) goto L26;
        int r0 = zzc(r6.zzd());
        ArrayDeque r2 = this.zza;
        int r1 = zzhdy.zzc(r0 + 1);
        if (r2.isEmpty() == false) goto L7;
    L23:
        this.zza.push(r6);
        return;
    L7:
        if (((zzhac) this.zza.peek()).zzd() >= r1) goto L23;
        int r3 = zzhdy.zzc(r0);
        zzhac r4 = (zzhac) this.zza.pop();
    L10:
        zzhdx r5 = null;
        if (this.zza.isEmpty() == true) goto L15;
        if (((zzhac) this.zza.peek()).zzd() >= r3) goto L15;
        r4 = new zzhdy((zzhac) this.zza.pop(), r4, r5);
    L15:
        zzhdy r7 = new zzhdy(r4, r6, r5);
    L17:
        if (this.zza.isEmpty() == true) goto L21;
        int r8 = zzc(r7.zzd()) + 1;
        ArrayDeque r9 = this.zza;
        int r10 = zzhdy.zzc(r8);
        if (((zzhac) r9.peek()).zzd() >= r10) goto L21;
        r7 = new zzhdy((zzhac) this.zza.pop(), r7, r5);
    L21:
        this.zza.push(r7);
        return;
    L26:
        if ((r6 instanceof zzhdy) == false) goto L30;
        zzhdy r11 = (zzhdy) r6;
        zzb(zzhdy.zzg(r11));
        zzb(zzhdy.zzC(r11));
        return;
    L30:
        throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(r6.getClass())));
    }

    private static final int zzc(int r1) {
        int r2 = Arrays.binarySearch(zzhdy.zza, r1);
        if (r2 < 0) goto L5;
        return r2;
    L5:
        return (-(r2 + 1)) - 1;
    }
}
