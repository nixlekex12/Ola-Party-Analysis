package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes3.dex */
final class zzaky extends zzali {

    @Nullable
    private zzaeg zza;

    @Nullable
    private zzakx zzb;

    zzaky() {
    }

    private static boolean zzd(byte[] r2) {
        if (r2[0] != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzali
    protected final long zza(zzfu r5) {
        if (zzd(r5.zzM()) == false) goto L11;
        int r0 = (r5.zzM()[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4;
        if (r0 == 6) goto L8;
        if (r0 != 7) goto L9;
        r0 = 7;
    L9:
        int r1 = zzaec.zza(r5, r0);
        r5.zzK(0);
        return r1;
    L8:
        r5.zzL(4);
        r5.zzw();
        goto L9
    L11:
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzali
    protected final void zzb(boolean r1) {
        super.zzb(r1);
        if (r1 == false) goto L6;
        this.zza = null;
        this.zzb = null;
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzali
    @EnsuresNonNullIf
    protected final boolean zzc(zzfu r7, long r8, zzalf r10) {
        byte[] r0 = r7.zzM();
        zzaeg r1 = this.zza;
        if (r1 != null) goto L7;
        zzaeg r9 = new zzaeg(r0, 17);
        this.zza = r9;
        r10.zza = r9.zzc(Arrays.copyOfRange(r0, 9, r7.zze()), null);
        return true;
    L7:
        if ((r0[0] & 127) != 3) goto L11;
        zzaef r11 = zzaed.zzb(r7);
        zzaeg r12 = r1.zzf(r11);
        this.zza = r12;
        this.zzb = new zzakx(r12, r11);
        return true;
    L11:
        if (zzd(r0) == false) goto L17;
        zzakx r13 = this.zzb;
        if (r13 == null) goto L15;
        r13.zza(r8);
        r10.zzb = this.zzb;
    L15:
        r10.zza.getClass();
        return false;
    L17:
        return true;
    }
}
