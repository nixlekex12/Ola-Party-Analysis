package com.yy.base.utils;

import android.os.Build;
import androidx.annotation.RequiresApi;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b1 {

    @NotNull
    public static final b1 a = null;

    static {
        a = new b1();
    }

    private b1() {
    }

    @JvmStatic
    public static final boolean a() {
        if (Build.VERSION.SDK_INT < 29) goto L5;
        return true;
    L5:
        return false;
    }

    @JvmStatic
    public static final boolean b() {
        if (Build.VERSION.SDK_INT < 30) goto L5;
        return true;
    L5:
        return false;
    }

    @JvmStatic
    public static final boolean c() {
        if (a() == true) goto L5;
    L7:
        return false;
    L5:
        if (a.d() == true) goto L7;
        return true;
    }

    @RequiresApi
    private final boolean d() {
        return com.bumptech.glide.load.model.stream.e.a();
    }
}
