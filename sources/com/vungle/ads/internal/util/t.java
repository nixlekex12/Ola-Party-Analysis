package com.vungle.ads.internal.util;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.webkit.WebView;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class t {

    @NotNull
    public static final t INSTANCE = null;

    static {
        INSTANCE = new t();
    }

    private t() {
    }

    public final int dpToPixels(@NotNull Context r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return (int) ((r3 * r2.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @NotNull
    public final Pair<Integer, Integer> getDeviceWidthAndHeightWithOrientation(@NotNull Context r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Resources r5 = r3.getApplicationContext().getResources();
        DisplayMetrics r0 = r5.getDisplayMetrics();
        int r6 = r5.getConfiguration().orientation;
        if (r4 != 0) goto L5;
        r4 = r6;
    L5:
        if (r4 != r6) goto L8;
        return new Pair(Integer.valueOf(Math.round(r0.widthPixels / r0.density)), Integer.valueOf(Math.round(r0.heightPixels / r0.density)));
    L8:
        return new Pair(Integer.valueOf(Math.round(r0.heightPixels / r0.density)), Integer.valueOf(Math.round(r0.widthPixels / r0.density)));
    }

    @NotNull
    public final WebView getWebView(@NotNull Context r4) throws InstantiationException {
        Intrinsics.checkNotNullParameter(r4, "context");
        return new WebView(r4);
    L8:
        e = move-exception;
        throw new InstantiationException("Cannot instantiate WebView due to Resources.NotFoundException: " + e + ".message");
    L5:
        e = move-exception;
        throw new InstantiationException(e.getMessage());
    }
}
