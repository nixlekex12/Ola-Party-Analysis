package com.google.android.play.core.splitinstall.internal;

import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class zzao {
    public static zzan zza() {
        switch(Build.VERSION.SDK_INT) {
            case 21: goto L20;
            case 22: goto L18;
            case 23: goto L16;
            case 24: goto L14;
            case 25: goto L12;
            case 26: goto L10;
            case 27: goto L6;
            default: goto L22;
        };
    L6:
        if (Build.VERSION.PREVIEW_SDK_INT != 0) goto L22;
        return new zzbe();
    L10:
        return new zzbd();
    L12:
        return new zzba();
    L14:
        return new zzaz();
    L16:
        return new zzay();
    L18:
        return new zzau();
    L20:
        return new zzat();
    L22:
        return new zzbg();
    }
}
