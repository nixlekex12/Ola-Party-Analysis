package com.yy.hiyo.channel.plugins.teamup.screenlive;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.screenlive.base.ScreenLivePlayHandler;
import com.yy.hiyo.screenlive.base.ScreenLivePluginData;
import com.yy.hiyo.screenlive.base.ScreenLivePresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends com.yy.hiyo.screenlive.base.b implements t {
    private boolean k;
    private boolean l;

    public d(@Nullable com.yy.hiyo.screenlive.base.e r1) {
        super(r1);
        this.k = g.t;
    }

    private final boolean k() {
        j r0 = c();
        if (r0 == null) goto L7;
        h1 r1 = r0.T2();
        if (r1 == null) goto L7;
        return r1.W8();
    L7:
        return false;
    }

    private final void l() {
        ScreenLivePluginData r0 = g();
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        if (k() == false) goto L17;
        m.l("TeamUpAudienceLiveHandler", "pausedInBack true", new Object[0]);
        ScreenLivePlayHandler r2 = h();
        if (r2 == null) goto L14;
        r2.m();
    L14:
        this.l = true;
        return;
    L17:
        return;
    L5:
        if (r0.getLiveStatus() != 1) goto L7;
        r1 = true;
        goto L8
    }

    private final void m() {
        ScreenLivePluginData r0 = g();
        if (r0 == null) goto L5;
        Integer r1 = Integer.valueOf(r0.getLiveStatus());
    L7:
        if (r1 != null) goto L10;
    L16:
        this.l = false;
        return;
    L10:
        if (r1.intValue() != 1) goto L16;
        if (this.l == false) goto L16;
        m.l("TeamUpAudienceLiveHandler", "pausedInBack false", new Object[0]);
        ScreenLivePlayHandler r2 = h();
        if (r2 == null) goto L16;
        r2.p();
        goto L16
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.screenlive.base.b, com.yy.hiyo.screenlive.base.c, com.yy.hiyo.screenlive.base.f
    public void b(@NotNull j r2, @Nullable ScreenLivePresenter r3, @NotNull View r4) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r4, "holder");
        super.b(r2, r3, r4);
        z.i().p(com.yy.framework.core.e.e, this);
    }

    @Override // com.yy.hiyo.screenlive.base.b
    public void i() {
        ScreenLivePluginData r0 = g();
        if (r0 == null) goto L7;
        com.yy.hiyo.screenlive.base.e r1 = f();
        if (r1 == null) goto L7;
        r1.c(r0.getLiveStatus());
    L7:
        Integer r2 = null;
        boolean r3 = false;
        if (this.k == false) goto L10;
    L28:
        ScreenLivePluginData r4 = g();
        if (r4 == null) goto L32;
        r2 = Integer.valueOf(r4.getLiveStatus());
    L32:
        if (r2 != null) goto L35;
    L37:
        if (r2 != null) goto L40;
    L42:
        boolean r5 = false;
    L43:
        if (r5 == false) goto L45;
    L44:
        boolean r6 = true;
    L51:
        if (r6 == false) goto L63;
        ScreenLivePluginData r7 = g();
        if (r7 != null) goto L55;
    L57:
        ScreenLivePlayHandler r8 = h();
        if (r3 == false) goto L61;
        if (r8 == null) goto L70;
        r8.m();
        return;
    L70:
        return;
    L61:
        if (r8 == null) goto L72;
    L27:
        r8.r();
        return;
    L72:
        return;
    L55:
        if (r7.getLiveStatus() != 2) goto L57;
        r3 = true;
        goto L57
    L63:
        ScreenLivePlayHandler r9 = h();
        if (r9 == null) goto L73;
        r9.p();
        return;
    L73:
        return;
    L45:
        if (r2 != null) goto L48;
    L50:
        r6 = false;
        goto L51
    L48:
        if (r2.intValue() != 0) goto L50;
    L40:
        if (r2.intValue() != 3) goto L42;
    L36:
        r5 = true;
        goto L43
    L35:
        if (r2.intValue() != 2) goto L37;
    L10:
        if (this.l == false) goto L28;
        ScreenLivePluginData r10 = g();
        if (r10 == null) goto L14;
        r2 = Integer.valueOf(r10.getLiveStatus());
    L14:
        if (r2 != null) goto L17;
    L19:
        if (r2 != null) goto L22;
    L24:
        if (r3 == false) goto L67;
        r8 = h();
        if (r8 != null) goto L27;
        return;
    L67:
        return;
    L22:
        if (r2.intValue() != 0) goto L24;
    L18:
        r3 = true;
        goto L24
    L17:
        if (r2.intValue() != 3) goto L19;
        goto L18
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        Object r0 = r3.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (com.yy.framework.core.e.e != r3.a) goto L12;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Boolean");
        this.k = ((Boolean) r0).booleanValue();
        m.l("TeamUpAudienceLiveHandler", "onForegroundChange isForeground = " + this.k, new Object[0]);
        if (this.k == false) goto L9;
        m();
        return;
    L9:
        l();
        return;
    }

    @Override // com.yy.hiyo.screenlive.base.b, com.yy.hiyo.screenlive.base.f
    public void onDestroy() {
        super.onDestroy();
        z.i().t(com.yy.framework.core.e.e, this);
    }
}
