package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzapm {
    public final int zza;

    @Nullable
    public final String zzb;
    public final int zzc;
    public final List zzd;
    public final byte[] zze;

    public zzapm(int r1, @Nullable String r2, int r3, @Nullable List r4, byte[] r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        if (r4 != null) goto L5;
        List r6 = Collections.emptyList();
    L6:
        this.zzd = r6;
        this.zze = r5;
        return;
    L5:
        r6 = Collections.unmodifiableList(r4);
        goto L6
    }

    public final int zza() {
        int r0 = this.zzc;
        if (r0 != 2) goto L5;
        return 2048;
    L5:
        if (r0 == 3) goto L8;
        return 0;
    L8:
        return 512;
    }
}
