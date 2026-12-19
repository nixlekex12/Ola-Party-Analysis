package com.yy.hiyo.channel.module.main.enter;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.h1;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
final class FloatWinPresenter$reportGamePerfTask$2 extends Lambda implements Function0<Runnable> {
    public static final FloatWinPresenter$reportGamePerfTask$2 INSTANCE = null;

    static {
        INSTANCE = new FloatWinPresenter$reportGamePerfTask$2();
    }

    FloatWinPresenter$reportGamePerfTask$2() {
        super(0);
    }

    public static /* synthetic */ void a() {
        invoke$lambda$1();
    }

    private static final void invoke$lambda$1() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        String r1 = null;
        if (r0 == null) goto L5;
        com.yy.hiyo.channel.base.service.j r2 = r0.T0();
    L6:
        if (r2 == null) goto L12;
        com.yy.hiyo.channel.base.service.plugin.a r3 = r2.R2();
        if (r3 == null) goto L12;
        ChannelPluginData r4 = r3.yf();
        if (r4 == null) goto L12;
        r1 = r4.getId();
    L12:
        if (r1 != null) goto L14;
        r1 = "";
    L14:
        int r5 = 0;
        if (r2 == null) goto L35;
        h1 r6 = r2.T2();
        if (r6 == null) goto L35;
        List<m1> r7 = r6.E();
        if (r7 == null) goto L35;
        if (r7.isEmpty() == true) goto L35;
        Iterator<T> r8 = r7.iterator();
        int r9 = 0;
    L25:
        if (r8.hasNext() == false) goto L34;
        if (((m1) r8.next()).b == 0) goto L29;
        boolean r10 = true;
    L30:
        if (r10 == false) goto L25;
        r9 = r9 + 1;
        if (r9 >= 0) goto L25;
        kotlin.collections.r.u();
        goto L25
    L29:
        r10 = false;
        goto L30
    L34:
        r5 = r9;
    L35:
        String r11 = new com.google.gson.e().u(com.yy.hiyo.apm.basicPerf.e.a.a(r1, r5));
        com.yy.hiyo.channel.module.main.game.l r12 = com.yy.hiyo.channel.module.main.game.l.a;
        Intrinsics.checkNotNullExpressionValue(r11, "json");
        r12.a(r11, 1);
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        return new m();
    }
}
