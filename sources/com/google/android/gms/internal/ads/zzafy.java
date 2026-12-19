package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzafy extends zzade {
    public zzafy(final zzaeg r17, int r18, long r19, long r21) {
        Objects.requireNonNull(r17);
        zzadb r1 = new zzafv(r17);
        zzafx r2 = new zzafx(r17, r18, null);
        long r3 = r17.zza();
        long r7 = r17.zzj;
        int r5 = r17.zzd;
        if (r5 <= 0) goto L5;
        long r13 = ((r5 + ((long) r17.zzc)) / 2) + 1;
    L10:
        super(r1, r2, r3, 0, r7, r19, r21, r13, Math.max(6, r17.zzc));
        return;
    L5:
        int r6 = r17.zza;
        long r9 = 4096;
        if (r6 != r17.zzb) goto L9;
        if (r6 <= 0) goto L9;
        r9 = r6;
    L9:
        r13 = (((r9 * r17.zzg) * ((long) r17.zzh)) / 8) + 64;
        goto L10
    }
}
