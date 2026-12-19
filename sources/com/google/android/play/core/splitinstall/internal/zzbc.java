package com.google.android.play.core.splitinstall.internal;

import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
final class zzbc implements zzar {
    zzbc() {
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzar
    public final boolean zza(Object r4, File r5, File r6) {
        if (((Boolean) zzbk.zzf(Class.forName("dalvik.system.DexFile"), "isDexOptNeeded", Boolean.class, String.class, r5.getPath())).booleanValue() == true) goto L11;
        return true;
    L11:
        return false;
    L7:
        Log.e("SplitCompat", "Unexpected missing dalvik.system.DexFile.");
        return false;
    }
}
