package com.yy.hiyo.channel.plugins.radio.star;

import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.module.endpage.viewmodel.StarModel;
import ikxd.through.KxdThrough;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements com.yy.hiyo.channel.base.service.plugin.a.b {

    @NotNull
    private final e0 a;
    private long b;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> c;

    @NotNull
    private final com.yy.appbase.safelivedata.a<com.yy.appbase.eventobserver.a<Boolean>> d;

    @NotNull
    private final l f;

    public c(@NotNull com.yy.hiyo.mvp.base.i r6, @NotNull e0 r7) {
        Intrinsics.checkNotNullParameter(r6, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(r7, "channel");
        this.a = r7;
        this.c = new com.yy.appbase.safelivedata.a();
        this.d = new com.yy.appbase.safelivedata.a();
        l r0 = new l();
        this.f = r0;
        StarModel r1 = StarModel.a;
        StarModel.f(r1, false, 1, null);
        r7.R2().Y2(this);
        r0.a(new a(this));
        r1.d().j(r6, new b(this));
    }

    public static /* synthetic */ void a(c r0, Boolean r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void b(c r0, KxdThrough r1) {
        c(r0, r1);
    }

    private static final void c(c r4, KxdThrough r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        m.l("FTChannel.Star.StarEntryVM", "onNotify " + r5.web_message_notify.name, new Object[0]);
        if (Intrinsics.c(r5.web_message_notify.name, "kUriStarryInfoChange") == false) goto L11;
        m.l("FTChannel.Star.StarEntryVM", "kUriStarryInfoChange " + r5.web_message_notify.data.utf8(), new Object[0]);     // Catch: Exception -> L6
        r4.h();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        m.e("FTChannel.Star.StarEntryVM", e);
        r4.h();
        return;
    }

    private static final void d(c r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        boolean r0 = r2.a.R2().yf().isVideoMode();
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r2.e(r0, r3.booleanValue());
    }

    private final void e(boolean r2, boolean r3) {
        com.yy.appbase.safelivedata.a<Boolean> r0 = this.c;
        if (r2 == false) goto L6;
        if (r3 == false) goto L6;
        boolean r4 = true;
    L7:
        r0.q(Boolean.valueOf(r4));
        return;
    L6:
        r4 = false;
        goto L7
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
        com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<com.yy.appbase.eventobserver.a<Boolean>> f() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
        com.yy.hiyo.channel.base.service.plugin.b.b(this, r1, r2);
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<Boolean> g() {
        return this.c;
    }

    public void h() {
        m.l("FTChannel.Star.StarEntryVM", "onLevelChangedNotify", new Object[0]);
        if (com.yy.base.env.l.F() == false) goto L5;
        int r0 = 100;
    L7:
        if ((System.currentTimeMillis() - this.b) <= r0) goto L10;
        this.b = System.currentTimeMillis();
        this.d.n(com.yy.appbase.eventobserver.a.c.a(Boolean.TRUE));
        return;
    L10:
        return;
    L5:
        r0 = 60000;
        goto L7
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public void n9(@Nullable String r1, boolean r2) {
        e(r2, com.yy.appbase.extension.a.a(StarModel.a.d().f()));
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
        com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
    }
}
