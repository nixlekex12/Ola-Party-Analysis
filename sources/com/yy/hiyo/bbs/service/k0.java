package com.yy.hiyo.bbs.service;

import android.content.Context;
import android.content.SharedPreferences;
import com.yy.base.utils.g1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k0 {

    @NotNull
    public static final k0 a = null;

    static {
        a = new k0();
    }

    private k0() {
    }

    @NotNull
    public final SharedPreferences a() {
        g1 r0 = g1.a;
        Context r1 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r1, "sApplicationContext");
        return g1.g(r0, r1, "sp_tag_cache", 0, 4, null);
    }
}
