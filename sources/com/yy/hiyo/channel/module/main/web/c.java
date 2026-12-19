package com.yy.hiyo.channel.module.main.web;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.f;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.appbase.web.h;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.j;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    public static final c a = null;

    @NotNull
    private static final String b = null;

    static {
        a = new c();
        b = "ChannelLifecycle";
    }

    private c() {
    }

    public static /* synthetic */ void a(String r0, Map r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void b(String r0) {
        e(r0);
    }

    private final void c(final String r2, final Map<String, ? extends Object> r3) {
        u.q(new a(r2, r3));
    }

    private static final void d(String r1, Map r2) {
        Intrinsics.checkNotNullParameter(r1, "$event");
        Intrinsics.checkNotNullParameter(r2, "$data");
        final String r3 = a.k(r1, r2);
        u.W(new b(r3));
    }

    private static final void e(String r3) {
        Intrinsics.checkNotNullParameter(r3, "$it");
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        h0 r1 = (h0) r0.U(h0.class);
        if (r1 == null) goto L9;
        r1.Ih("", h.o, r3);
        return;
    L9:
        return;
    }

    private final String k(String r3, Map<String, ? extends Object> r4) {
        JSONObject r5 = f.e().g(r4).b();
        String r6 = f.e().f("event", r3).f(RemoteMessageConst.DATA, r5).a();
        Intrinsics.checkNotNullExpressionValue(r6, "newBuilder().put(\"event\"…a\", dataJson).buildJson()");
        return r6;
    }

    public final void f(@NotNull j r7) {
        Intrinsics.checkNotNullParameter(r7, "channel");
        m.l(b, "onExit %s, curModel: %d", new Object[]{r7.e(), Integer.valueOf(r7.R2().yf().mode)});
        c("onExit", j0.k(new Pair[]{o.a("cid", r7.e()), o.a("curModel", Integer.valueOf(r7.R2().yf().mode))}));
    }

    public final void g(@NotNull j r7) {
        Intrinsics.checkNotNullParameter(r7, "channel");
        m.l(b, "onJoin %s, curModel: %d", new Object[]{r7.e(), Integer.valueOf(r7.R2().yf().mode)});
        c("onJoin", j0.k(new Pair[]{o.a("cid", r7.e()), o.a("curModel", Integer.valueOf(r7.R2().yf().mode))}));
    }

    public final void h(@NotNull j r7) {
        Intrinsics.checkNotNullParameter(r7, "channel");
        m.l(b, "onMaximize %s, curModel: %d", new Object[]{r7.e(), Integer.valueOf(r7.R2().yf().mode)});
        c("onMaximize", j0.k(new Pair[]{o.a("cid", r7.e()), o.a("curModel", Integer.valueOf(r7.R2().yf().mode))}));
    }

    public final void i(@NotNull j r7) {
        Intrinsics.checkNotNullParameter(r7, "channel");
        m.l(b, "onMinimize %s, curModel: %d", new Object[]{r7.e(), Integer.valueOf(r7.R2().yf().mode)});
        c("onMinimize", j0.k(new Pair[]{o.a("cid", r7.e()), o.a("curModel", Integer.valueOf(r7.R2().yf().mode))}));
    }

    public final void j(@NotNull j r8, @Nullable ChannelPluginData r9, @NotNull ChannelPluginData r10) {
        Intrinsics.checkNotNullParameter(r8, "channel");
        Intrinsics.checkNotNullParameter(r10, "newPluginData");
        String r0 = b;
        Object[] r2 = new Object[3];
        int r4 = 0;
        r2[0] = r8.e();
        if (r9 == null) goto L5;
        int r3 = r9.mode;
    L6:
        r2[1] = Integer.valueOf(r3);
        r2[2] = Integer.valueOf(r10.mode);
        m.l(r0, "onModeChanged %s, lastModel: %d, curModel: %d", r2);
        Pair[] r1 = new Pair[3];
        r1[0] = o.a("cid", r8.e());
        if (r9 == null) goto L9;
        r4 = r9.mode;
    L9:
        r1[1] = o.a("lastModel", Integer.valueOf(r4));
        r1[2] = o.a("curModel", Integer.valueOf(r10.mode));
        c("onModeChanged", j0.k(r1));
        return;
    L5:
        r3 = 0;
        goto L6
    }
}
