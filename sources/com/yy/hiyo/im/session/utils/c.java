package com.yy.hiyo.im.session.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.yy.base.g;
import com.yy.base.utils.g1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    private final SharedPreferences a() {
        g1 r0 = g1.a;
        Context r1 = g.b;
        Intrinsics.checkNotNullExpressionValue(r1, "sApplicationContext");
        return r0.e(r1, "IM_SP", 0);
    }

    public final void b() {
        a().edit().putBoolean("show_add_friend_guide", false).apply();
    }

    public final boolean c() {
        return a().getBoolean("show_add_friend_guide", true);
    }
}
