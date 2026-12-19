package com.google.android.gms.internal.common;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzad extends zzaa {
    public zzad() {
        super(4);
    }

    zzad(int r1) {
        super(4);
    }

    @CanIgnoreReturnValue
    public final zzad zzb(Object r1) {
        super.zza(r1);
        return this;
    }

    @CanIgnoreReturnValue
    public final zzad zzc(Iterator r2) {
    L3:
        if (r2.hasNext() == false) goto L5;
        super.zza(r2.next());
        goto L3
    L5:
        return this;
    }
}
