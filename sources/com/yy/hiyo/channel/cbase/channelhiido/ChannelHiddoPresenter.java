package com.yy.hiyo.channel.cbase.channelhiido;

import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.mvp.base.h;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelHiddoPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements j1 {

    @NotNull
    public static final a h = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public ChannelHiddoPresenter() {
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if, reason: not valid java name */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.mo751if(r4);
        com.yy.hiyo.channel.cbase.channelhiido.a r5 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        e0 r0 = getChannel();
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.e();
    L6:
        String r3 = "";
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        r5.m5(r2);
        e0 r6 = getChannel();
        if (r6 == null) goto L14;
        d1 r7 = r6.t3();
        if (r7 == null) goto L14;
        Object r8 = Integer.valueOf(r7.d4());
    L15:
        r5.r5(String.valueOf(r8));
        e0 r9 = getChannel();
        if (r9 == null) goto L22;
        com.yy.hiyo.channel.base.service.plugin.a r10 = r9.R2();
        if (r10 == null) goto L22;
        ChannelPluginData r11 = r10.yf();
        if (r11 == null) goto L22;
        r1 = r11.getId();
    L22:
        if (r1 == null) goto L25;
        r3 = r1;
    L25:
        r5.o5(r3);
        e0 r12 = getChannel();
        if (r12 == null) goto L32;
        com.yy.hiyo.channel.base.service.plugin.a r13 = r12.R2();
        if (r13 == null) goto L32;
        ChannelPluginData r14 = r13.yf();
        if (r14 == null) goto L32;
        int r15 = r14.mode;
    L33:
        r5.q5(r15);
        d1 r16 = getChannel().t3();
        if (r16 == null) goto L36;
        boolean r17 = r16.N();
    L37:
        r5.p5(r17);
        m.l("ChannelHiddoPresenter", "channelId = %s, userRole = %s,gid=%s", new Object[]{r5.g0(), r5.k0(), r5.i0()});
        e0 r18 = getChannel();
        if (r18 == null) goto L43;
        h1 r19 = r18.T2();
        if (r19 == null) goto L44;
        r19.o2(this);
        return;
    L44:
        return;
    L43:
        return;
    L36:
        r17 = false;
    L32:
        r15 = -1;
    L14:
        r8 = "";
        goto L15
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        m.l("ChannelHiddoPresenter", "onDestroy", new Object[0]);
        super.onDestroy();
        com.yy.hiyo.channel.cbase.channelhiido.a r1 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        r1.m5("");
        r1.r5("");
        r1.o5("");
        r1.q5(-1);
        r1.p5(false);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r1, int r2) {
        super.onMyRoleChanged(r1, r2);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.r5(String.valueOf(r2));
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(@Nullable List<m1> r2) {
        com.yy.hiyo.channel.cbase.channelhiido.a r3 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        d1 r0 = getChannel().t3();
        if (r0 == null) goto L5;
        boolean r1 = r0.N();
    L6:
        r3.p5(r1);
        return;
    L5:
        r1 = false;
        goto L6
    }
}
