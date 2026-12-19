package com.google.android.gms.internal.location;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbn {
    public static Looper zza(@Nullable Looper r0) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzb();
    }

    public static Looper zzb() {
        if (Looper.myLooper() == null) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkState(r0, "Can't create handler inside thread that has not called Looper.prepare()");
        return Looper.myLooper();
    L5:
        r0 = false;
        goto L6
    }
}
