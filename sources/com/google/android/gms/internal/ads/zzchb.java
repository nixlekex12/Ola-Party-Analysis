package com.google.android.gms.internal.ads;

import android.webkit.ConsoleMessage;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class zzchb {
    static final /* synthetic */ int[] zza = null;

    static {
        int[] r0 = new int[ConsoleMessage.MessageLevel.values().length];
        zza = r0;
        r0[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
    L14:
        zza[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
    L18:
        zza[ConsoleMessage.MessageLevel.LOG.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
    L22:
        zza[ConsoleMessage.MessageLevel.TIP.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
    L16:
        zza[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
        return;
    }
}
