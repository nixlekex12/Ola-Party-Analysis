package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaed {
    @Nullable
    public static zzcd zza(zzadv r2, boolean r3) throws IOException {
        if (r3 == false) goto L5;
        zzaho r4 = null;
    L6:
        zzcd r5 = new zzael().zza(r2, r4);
        if (r5 != null) goto L9;
    L12:
        return null;
    L9:
        if (r5.zza() == 0) goto L12;
        return r5;
    L5:
        r4 = zzahq.zza;
        goto L6
    }

    public static zzaef zzb(zzfu r13) {
        r13.zzL(1);
        int r0 = r13.zzo();
        long r1 = r13.zzd();
        long r3 = r0;
        int r2 = r0 / 18;
        long[] r5 = new long[r2];
        long[] r6 = new long[r2];
        int r7 = 0;
    L3:
        if (r7 >= r2) goto L8;
        long r8 = r13.zzt();
        if (r8 == (-1)) goto L6;
        r5[r7] = r8;
        r6[r7] = r13.zzt();
        r13.zzL(2);
        r7 = r7 + 1;
        goto L3
    L6:
        r5 = Arrays.copyOf(r5, r7);
        r6 = Arrays.copyOf(r6, r7);
    L8:
        r13.zzL((int) ((r1 + r3) - ((long) r13.zzd())));
        return new zzaef(r5, r6);
    }
}
