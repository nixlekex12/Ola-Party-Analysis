package com.snapchat.kit.sdk.core.networking;

import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final String a = null;

    static {
        a = String.format("SCSDK/(%s;%s;Android;%s)", new Object[]{Build.MANUFACTURER, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT)});
    }
}
