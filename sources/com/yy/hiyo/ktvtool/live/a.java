package com.yy.hiyo.ktvtool.live;

import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.network.g;
import com.yy.hiyo.channel.cbase.module.common.BaseLivePresenter;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.mediaservice.d0;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.ktv.api.biz.QueryVideoAuthorityReq;
import net.ihago.ktv.api.biz.QueryVideoAuthorityRsp;
import net.ihago.ktv.api.biz.SwitchAVModeReq;
import net.ihago.ktv.api.biz.SwitchAVModeRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends BaseLivePresenter implements com.yy.hiyo.channel.cbase.module.ktv.live.c {

    @NotNull
    private final com.yy.hiyo.ktvtool.panel.c p;
    private final boolean q;

    @NotNull
    private final String r;
    private final boolean s;
    private final boolean t;
    private com.yy.hiyo.channel.cbase.module.ktv.live.d u;

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.live.a$a, reason: collision with other inner class name */
    public static final class C1999a extends k<QueryVideoAuthorityRsp> {
        final /* synthetic */ a g;
        final /* synthetic */ boolean h;

        C1999a(a r1, boolean r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(Object r1) {
            x((QueryVideoAuthorityRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.featurelog.d.b("FTVoiceLive", "checkVideoWhiteList onError:" + r3 + " code:" + r4, new Object[0]);
            com.yy.hiyo.channel.cbase.module.ktv.live.d r5 = a.D(this.g);
            if (r5 != null) goto L5;
            Intrinsics.x("mKtvLiveView");
            r5 = null;
        L5:
            r5.Q2(false, false);
            com.yy.hiyo.channel.cbase.utils.preference.a.c = false;
            a.E(this.g, false);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(AndroidMessage r1) {
            x((QueryVideoAuthorityRsp) r1);
        }

        public void x(@Nullable QueryVideoAuthorityRsp r6) {
            super.v(r6);
            StringBuilder r0 = new StringBuilder();
            r0.append("checkVideoWhiteList onResponse:");
            com.yy.hiyo.channel.cbase.module.ktv.live.d r1 = null;
            if (r6 == null) goto L5;
            Boolean r2 = r6.has_authority;
        L6:
            r0.append(r2);
            com.yy.base.featurelog.d.b("FTVoiceLive", r0.toString(), new Object[0]);
            if (r6 == null) goto L9;
            boolean r7 = Intrinsics.c(r6.has_authority, Boolean.TRUE);
        L11:
            if (r7 == false) goto L17;
            com.yy.hiyo.channel.cbase.module.ktv.live.d r8 = a.D(this.g);
            if (r8 != null) goto L15;
            Intrinsics.x("mKtvLiveView");
        L16:
            r1.Q2(true, false);
            a.G(this.g, this.h);
            com.yy.hiyo.channel.cbase.utils.preference.a.c = true;
            return;
        L15:
            r1 = r8;
            goto L16
        L17:
            com.yy.hiyo.channel.cbase.module.ktv.live.d r9 = a.D(this.g);
            if (r9 != null) goto L20;
            Intrinsics.x("mKtvLiveView");
        L21:
            r1.Q2(false, false);
            com.yy.hiyo.channel.cbase.utils.preference.a.c = false;
            a.E(this.g, false);
            return;
        L20:
            r1 = r9;
            goto L21
        L9:
            r7 = false;
            goto L11
        L5:
            r2 = null;
            goto L6
        }
    }

    public static final class b extends k<SwitchAVModeRsp> {
        b() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(Object r1) {
            x((SwitchAVModeRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.featurelog.d.b("FTVoiceLive", "reportVideoSchemeSwitch onError:" + r3 + " code:" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(AndroidMessage r1) {
            x((SwitchAVModeRsp) r1);
        }

        public void x(@Nullable SwitchAVModeRsp r3) {
            super.v(r3);
            com.yy.base.featurelog.d.b("FTVoiceLive", "reportVideoSchemeSwitch message:" + r3, new Object[0]);
        }
    }

    public a(@NotNull com.yy.hiyo.ktvtool.panel.c r2, boolean r3, @NotNull String r4, boolean r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r2, "mPanelPresenter");
        Intrinsics.checkNotNullParameter(r4, "mRoomId");
        super(r4);
        this.p = r2;
        this.q = r3;
        this.r = r4;
        this.s = r5;
        this.t = r6;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.module.ktv.live.d D(a r0) {
        return r0.u;
    }

    public static final /* synthetic */ void E(a r0, boolean r1) {
        r0.A(r1);
    }

    public static final /* synthetic */ void G(a r0, boolean r1) {
        r0.J(r1);
    }

    private final void I() {
        boolean r1 = false;
        if (g.Q(com.yy.base.g.b) == false) goto L6;
        r1 = com.yy.hiyo.channel.cbase.utils.preference.a.c();
    L12:
        A(r1);
        QueryVideoAuthorityReq r0 = new QueryVideoAuthorityReq.Builder().build();
        r.o().M(r0, new C1999a(this, r1));
        return;
    L6:
        if (g.N(com.yy.base.g.b) == false) goto L12;
        if (com.yy.hiyo.channel.cbase.utils.preference.a.c() == false) goto L12;
        if (com.yy.hiyo.channel.cbase.utils.preference.a.b == false) goto L12;
        r1 = true;
        goto L12
    }

    private final void J(boolean r3) {
        com.yy.hiyo.channel.cbase.module.ktv.live.d r0 = this.u;
        if (r0 != null) goto L5;
        Intrinsics.x("mKtvLiveView");
        r0 = null;
    L5:
        r0.Y(r3, false);
        if (r3 == false) goto L8;
        com.yy.hiyo.channel.cbase.module.common.e.a.b(SwitchAVModeReq.AVMode.AVMode_Video);
        i();
    L8:
        com.yy.hiyo.ktvtool.report.a.d0(this.q, this.t, this.s);
    }

    private final void v(boolean r4) {
        if (r4 == false) goto L4;
        SwitchAVModeReq.AVMode r5 = SwitchAVModeReq.AVMode.AVMode_Video;
    L5:
        SwitchAVModeReq r6 = new SwitchAVModeReq.Builder().mode(r5).build();
        r.o().N(this.r, r6, new b());
        return;
    L4:
        r5 = SwitchAVModeReq.AVMode.AVMode_Audio;
        goto L5
    }

    @Override // com.yy.hiyo.channel.cbase.module.common.BaseLivePresenter, com.yy.hiyo.channel.cbase.module.ktv.live.i
    public void E1(boolean r4, boolean r5) {
        y(0);
        super.E1(r4, true);
        com.yy.base.featurelog.d.b("FTVoiceLive", "startLive", new Object[0]);
        if (r4 == false) goto L5;
        com.yy.hiyo.ktvtool.report.a.e0(this.q, this.t, this.s);
    L5:
        v(true);
        ((d0) ServiceManagerProxy.getService(d0.class)).Kn(true);
        this.p.b0();
    }

    @Override // com.yy.hiyo.channel.cbase.module.common.BaseLivePresenter
    protected void h() {
        z(true);
    }

    @Override // com.yy.hiyo.channel.cbase.module.common.BaseLivePresenter, com.yy.hiyo.channel.cbase.module.ktv.live.i
    public void h2(boolean r4) {
        com.yy.base.featurelog.d.b("FTVoiceLive", "onSingEnd,mOnVideoMode:" + m() + " mHasPause:" + k() + " isBackground:" + r4, new Object[0]);
        super.h2(false);
    }

    @Override // com.yy.hiyo.channel.cbase.module.common.BaseLivePresenter, com.yy.hiyo.channel.cbase.module.ktv.live.i
    public void nd(boolean r4) {
        com.yy.base.featurelog.d.b("FTVoiceLive", "stopLive  isSwitchToEnd:" + r4 + " mHasStart:" + l(), new Object[0]);
        super.nd(r4);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.c
    public void oc(@NotNull com.yy.hiyo.channel.cbase.module.ktv.live.d r2) {
        Intrinsics.checkNotNullParameter(r2, "iView");
        this.u = r2;
        r2.setPresenter(this);
        w(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.common.BaseLivePresenter
    public void r(boolean r4) {
        com.yy.base.featurelog.d.b("FTVoiceLive", "onSingStart,mOnVideoMode:" + m() + " mHasPause:" + k(), new Object[0]);
        super.r(false);
    }

    @Override // com.yy.hiyo.channel.cbase.module.common.BaseLivePresenter, com.yy.appbase.basecontract.a
    public void start() {
        super.start();
        if (l() == true) goto L5;
        I();
        return;
    L5:
        r(false);
    }
}
