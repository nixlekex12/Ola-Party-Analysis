package com.yy.hiyo.channel.base;

import com.yy.hiyo.channel.base.bean.k1;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelLabelBoxKt {

    @NotNull
    private static final kotlin.j a = null;

    @NotNull
    private static final kotlin.j b = null;
    private static boolean c;
    private static boolean d;
    private static boolean e;
    private static long f;

    static {
        a = kotlin.k.b(ChannelLabelBoxKt$labelList$2.INSTANCE);
        b = kotlin.k.b(ChannelLabelBoxKt$tagList$2.INSTANCE);
        f = 4;
    }

    public static final /* synthetic */ boolean a() {
        return c;
    }

    public static final /* synthetic */ boolean b() {
        return d;
    }

    public static final /* synthetic */ androidx.lifecycle.t c() {
        return k();
    }

    public static final /* synthetic */ long d() {
        return f;
    }

    public static final /* synthetic */ androidx.lifecycle.t e() {
        return l();
    }

    public static final /* synthetic */ boolean f() {
        return e;
    }

    public static final /* synthetic */ void g(boolean r0) {
        c = r0;
    }

    public static final /* synthetic */ void h(boolean r0) {
        d = r0;
    }

    public static final /* synthetic */ void i(boolean r0) {
        e = r0;
    }

    public static final /* synthetic */ void j(long r0) {
        f = r0;
    }

    private static final androidx.lifecycle.t<List<com.yy.hiyo.channel.base.bean.c>> k() {
        return (androidx.lifecycle.t) a.getValue();
    }

    private static final androidx.lifecycle.t<Map<Long, k1>> l() {
        return (androidx.lifecycle.t) b.getValue();
    }
}
