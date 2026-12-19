package com.google.android.play.core.splitinstall;

import androidx.annotation.Nullable;
import com.facebook.internal.u;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzr {
    private static final AtomicReference zza = null;

    static {
        zza = new AtomicReference(null);
    }

    @Nullable
    static zzq zza() {
        return (zzq) zza.get();
    }

    public static void zzb(zzq r2) {
        AtomicReference r0 = zza;
    L4:
        if (u.a(r0, null, r2) == true) goto L8;
        if (r0.get() == null) goto L4;
        return;
    }
}
