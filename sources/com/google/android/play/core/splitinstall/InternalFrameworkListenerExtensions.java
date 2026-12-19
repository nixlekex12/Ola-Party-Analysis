package com.google.android.play.core.splitinstall;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class InternalFrameworkListenerExtensions {
    private InternalFrameworkListenerExtensions() {
    }

    public static void registerFrameworkListener(Context r0, SplitInstallStateUpdatedListener r1) {
        zzu.zza(r0).zza().zza(r1);
    }

    public static void unregisterFrameworkListener(Context r0, SplitInstallStateUpdatedListener r1) {
        zzu.zza(r0).zza().zzb(r1);
    }
}
