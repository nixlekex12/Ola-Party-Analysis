package com.yy.voice.yyvoicemanager;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d {

    @NotNull
    public static final d a = null;
    private static long b;
    private static long c;
    private static long d;

    static {
        a = new d();
    }

    private d() {
    }

    private final void g(String r4) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("ifield", "1");
        r0.h("perftype", r4);
        i.M(r0);
    }

    public final void a(@NotNull String r3, @NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r3, "code");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.FROM);
        i.I("channel/cdnLoad" + r4, r5, r3);
    }

    public final void b(@NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "code");
        m.l(com.yy.appbase.extensions.b.a(this), "onExtCdnLoadSuccess code:" + r4 + ", ts:" + r5, new Object[0]);
        i.I("channel/cdnExtLoad", r5, r4);
    }

    public final void c(@NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        m.l(com.yy.appbase.extensions.b.a(this), "onFirstRemoteVideoPlay " + r4 + " cost:" + r5, new Object[0]);
        c = 0;
        b = 0;
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("ifield", String.valueOf(r5));
        r0.h("ifieldtwo", r4);
        r0.h("perftype", "watchLiveFF");
        i.M(r0);
    }

    public final void d(@Nullable String r4, @Nullable Integer r5) {
        d = System.currentTimeMillis();
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        if (r5 != null) goto L5;
        String r6 = "-100";
    L6:
        r0.h("ifield", r6);
        r0.h("sfield", r4);
        r0.h("perftype", "startLiveCode");
        i.M(r0);
        return;
    L5:
        r6 = String.valueOf(r5);
        goto L6
    }

    public final void e(@NotNull String r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "channel");
        long r0 = System.currentTimeMillis() - d;
        m.l(com.yy.appbase.extensions.b.a(this), "onStartLiveFirstFrameSent, chaannel:" + r6 + ", ffCosr:" + r0 + ", elapsed:" + r7, new Object[0]);
        StatisContent r2 = new StatisContent();
        r2.h("act", "hagoperf");
        r2.h("ifield", String.valueOf(r0));
        r2.h("ifieldtwo", String.valueOf(r7));
        r2.h("sfield", r6);
        r2.h("perftype", "startLiveFFSent");
        i.M(r2);
    }

    public final void f(@NotNull String r3, @NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r3, "code");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.FROM);
        i.I("channel/broadcastWatchLive" + r4, r5, r3);
    }

    public final void h(@Nullable String r4, int r5) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("ifield", "1");
        r0.h("ifieldtwo", r4);
        r0.f("ifieldthree", r5);
        r0.h("sfield", "joinroom");
        r0.h("perftype", "yy_voice_stat");
        i.M(r0);
    }

    public final void i() {
        g("agora_voice_stat_t");
    }
}
