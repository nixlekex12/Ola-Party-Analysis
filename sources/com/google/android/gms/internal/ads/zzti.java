package com.google.android.gms.internal.ads;

import androidx.annotation.IntRange;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
final class zzti extends zzin {
    private long zzg;
    private int zzh;
    private int zzi;

    public zzti() {
        super(2, 0);
        this.zzi = 32;
    }

    @Override // com.google.android.gms.internal.ads.zzin, com.google.android.gms.internal.ads.zzih
    public final void zzb() {
        super.zzb();
        this.zzh = 0;
    }

    public final int zzl() {
        return this.zzh;
    }

    public final long zzm() {
        return this.zzg;
    }

    public final void zzn(@IntRange int r1) {
        this.zzi = r1;
    }

    public final boolean zzo(zzin r5) {
        zzeq.zzd(!r5.zzd(1073741824));
        zzeq.zzd(!r5.zzd(268435456));
        zzeq.zzd(!r5.zzd(4));
        if (zzp() == true) goto L6;
    L16:
        int r0 = this.zzh;
        this.zzh = r0 + 1;
        if (r0 != 0) goto L21;
        this.zze = r5.zze;
        if (r5.zzd(1) == false) goto L21;
        zzc(1);
    L21:
        ByteBuffer r1 = r5.zzc;
        if (r1 == null) goto L24;
        zzi(r1.remaining());
        this.zzc.put(r1);
    L24:
        this.zzg = r5.zze;
        return true;
    L6:
        if (this.zzh >= this.zzi) goto L26;
        ByteBuffer r2 = r5.zzc;
        if (r2 == null) goto L16;
        ByteBuffer r3 = this.zzc;
        if (r3 == null) goto L16;
        if ((r3.position() + r2.remaining()) <= 3072000) goto L16;
        return false;
    L26:
        return false;
    }

    public final boolean zzp() {
        if (this.zzh <= 0) goto L6;
        return true;
    L6:
        return false;
    }
}
