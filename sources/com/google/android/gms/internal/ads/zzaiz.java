package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
final class zzaiz {
    private final zzfu zza;
    private int zzb;

    public zzaiz() {
        this.zza = new zzfu(8);
    }

    private final long zzb(zzadv r8) throws IOException {
        zzadi r9 = (zzadi) r8;
        int r1 = 0;
        r9.zzm(this.zza.zzM(), 0, 1, false);
        int r0 = this.zza.zzM()[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r0 == 0) goto L13;
        int r3 = TJ.FLAG_FORCESSE3;
        int r4 = 0;
    L5:
        int r5 = r4 + 1;
        if ((r0 & r3) != 0) goto L8;
        r3 = r3 >> 1;
        r4 = r5;
        goto L5
    L8:
        int r2 = r0 & (~r3);
        r9.zzm(this.zza.zzM(), 1, r4, false);
    L9:
        if (r1 >= r4) goto L11;
        r1 = r1 + 1;
        r2 = (this.zza.zzM()[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + (r2 << 8);
        goto L9
    L11:
        this.zzb += r5;
        return r2;
    L13:
        return Long.MIN_VALUE;
    }

    public final boolean zza(zzadv r14) throws IOException {
        long r0 = r14.zzd();
        long r2 = 1024;
        if (r0 != (-1)) goto L5;
    L8:
        zzadi r5 = (zzadi) r14;
        r5.zzm(this.zza.zzM(), 0, 4, false);
        long r9 = this.zza.zzu();
        this.zzb = 4;
    L10:
        if (r9 == 440786851) goto L15;
        int r8 = (int) r2;
        int r11 = this.zzb + 1;
        this.zzb = r11;
        if (r11 == r8) goto L13;
        r5.zzm(this.zza.zzM(), 0, 1, false);
        r9 = ((r9 << 8) & (-256)) | ((long) (this.zza.zzM()[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        goto L10
    L13:
        return false;
    L15:
        long r3 = zzb(r14);
        long r10 = this.zzb;
        if (r3 == Long.MIN_VALUE) goto L35;
        long r12 = r10 + r3;
        if (r0 == (-1)) goto L23;
        if (r12 >= r0) goto L35;
    L23:
        long r1 = this.zzb;
        if (r1 >= r12) goto L33;
        if (zzb(r14) == Long.MIN_VALUE) goto L27;
        long r4 = zzb(r14);
        if (r4 < 0) goto L32;
        if (r4 == 0) goto L23;
        int r6 = (int) r4;
        r5.zzl(r6, false);
        this.zzb += r6;
        goto L23
    L32:
        return false;
    L27:
        return false;
    L33:
        if (r1 != r12) goto L35;
        return true;
    L35:
        return false;
    L5:
        if (r0 > 1024) goto L8;
        r2 = r0;
        goto L8
    }
}
