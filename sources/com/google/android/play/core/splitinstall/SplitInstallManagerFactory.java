package com.google.android.play.core.splitinstall;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class SplitInstallManagerFactory {
    private SplitInstallManagerFactory() {
    }

    @NonNull
    public static SplitInstallManager create(@NonNull Context r0) {
        return zzu.zza(r0).zza();
    }
}
