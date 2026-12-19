package com.yy.hiyo.channel.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.yy.base.utils.g1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    @NotNull
    public final SharedPreferences a() {
        g1 r0 = g1.a;
        Context r1 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r1, "sApplicationContext");
        return r0.e(r1, "BBS_SP", 0);
    }

    public final boolean b() {
        return a().getBoolean("key_is_first_send_msg", true);
    }

    public final void c() {
        SharedPreferences.Editor r0 = a().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putBoolean("key_is_first_send_msg", false);
        r0.apply();
    }
}
