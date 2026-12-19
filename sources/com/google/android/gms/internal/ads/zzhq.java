package com.google.android.gms.internal.ads;

import android.system.ErrnoException;
import android.system.OsConstants;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzhq {
    static /* bridge */ /* synthetic */ boolean zza(Throwable r0) {
        return zzb(r0);
    }

    @DoNotInline
    private static boolean zzb(@Nullable Throwable r1) {
        if ((r1 instanceof ErrnoException) == true) goto L5;
        return false;
    L5:
        if (((ErrnoException) r1).errno != OsConstants.EACCES) goto L10;
        return true;
    L10:
        return false;
    }
}
