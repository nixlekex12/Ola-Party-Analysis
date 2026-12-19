package com.yy.hiyo.emotion.base.utils;

import android.content.res.Resources;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    public final int a() {
        float r0 = Resources.getSystem().getDisplayMetrics().density;
        if (r0 < 4.0f) goto L6;
        return 3;
    L6:
        if (r0 < 2.0f) goto L8;
        return 2;
    L8:
        return 1;
    }
}
