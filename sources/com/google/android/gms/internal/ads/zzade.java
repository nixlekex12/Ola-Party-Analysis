package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class zzade {
    protected final zzacy zza;
    protected final zzadd zzb;

    @Nullable
    protected zzada zzc;
    private final int zzd;

    protected zzade(zzadb r17, zzadd r18, long r19, long r21, long r23, long r25, long r27, long r29, int r31) {
        this.zzb = r18;
        this.zzd = r31;
        this.zza = new zzacy(r17, r19, 0, r23, r25, r27, r29);
    }

    protected static final int zzf(zzadv r2, long r3, zzaeq r5) {
        if (r3 != r2.zzf()) goto L6;
        return 0;
    L6:
        r5.zza = r3;
        return 1;
    }

    protected static final boolean zzg(zzadv r4, long r5) throws IOException {
        long r6 = r5 - r4.zzf();
        if (r6 >= 0) goto L5;
    L8:
        return false;
    L5:
        if (r6 > 262144) goto L8;
        zzadi r7 = (zzadi) r4;
        r7.zzo((int) r6, false);
        return true;
    }

    public final int zza(zzadv r12, zzaeq r13) throws IOException {
    L2:
        zzada r0 = this.zzc;
        zzeq.zzb(r0);
        long r1 = zzada.zzb(r0);
        long r3 = zzada.zza(r0) - r1;
        int r5 = this.zzd;
        long r6 = zzada.zzc(r0);
        if (r3 <= r5) goto L4;
        if (zzg(r12, r6) == false) goto L9;
        r12.zzj();
        zzadc r2 = this.zzb.zza(r12, zzada.zze(r0));
        int r4 = zzadc.zza(r2);
        if (r4 == (-3)) goto L20;
        if (r4 != (-2)) goto L15;
        zzada.zzh(r0, zzadc.zzc(r2), zzadc.zzb(r2));
        goto L2
    L15:
        if (r4 != (-1)) goto L16;
        zzada.zzg(r0, zzadc.zzc(r2), zzadc.zzb(r2));
        goto L2
    L16:
        zzg(r12, zzadc.zzb(r2));
        zzc(true, zzadc.zzb(r2));
        return zzf(r12, zzadc.zzb(r2), r13);
    L20:
        zzc(false, r6);
        return zzf(r12, r6, r13);
    L9:
        return zzf(r12, r6, r13);
    L4:
        zzc(false, r1);
        return zzf(r12, r1, r13);
    }

    public final zzaet zzb() {
        return this.zza;
    }

    protected final void zzc(boolean r1, long r2) {
        this.zzc = null;
        this.zzb.zzb();
    }

    public final void zzd(long r19) {
        zzada r1 = this.zzc;
        if (r1 != null) goto L5;
    L7:
        zzacy r2 = this.zza;
        this.zzc = new zzada(r19, r2.zzf(r19), 0, zzacy.zzd(r2), zzacy.zze(r2), zzacy.zzc(r2), zzacy.zzb(r2));
        return;
    L5:
        if (zzada.zzd(r1) != r19) goto L7;
    }

    public final boolean zze() {
        if (this.zzc == null) goto L6;
        return true;
    L6:
        return false;
    }
}
