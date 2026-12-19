package com.yy.hiyo.bbs.base;

import android.content.Context;
import android.content.SharedPreferences;
import com.yy.base.utils.g1;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @NotNull
    public static final e a = null;

    static {
        a = new e();
    }

    private e() {
    }

    @JvmStatic
    @NotNull
    public static final SharedPreferences a() {
        g1 r0 = g1.a;
        Context r1 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r1, "sApplicationContext");
        return r0.e(r1, "BBS_SP", 0);
    }
}
