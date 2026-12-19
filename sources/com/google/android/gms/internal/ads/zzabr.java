package com.google.android.gms.internal.ads;

import android.view.Surface;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.applovin.impl.j90;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzabr {
    @DoNotInline
    public static void zza(Surface r1, float r2) {
        if (r2 != 0.0f) goto L5;
        int r0 = 0;
    L11:
        j90.a(r1, r2, r0);     // Catch: IllegalStateException -> L8
        return;
    L8:
        e = move-exception;
        zzfk.zzd("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        return;
    L5:
        r0 = 1;
        goto L11
    }
}
