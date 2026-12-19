package com.yy.hiyo.channel.cbase.module.common;

import android.app.Activity;
import androidx.lifecycle.LiveData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.util.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.channel.base.bean.u0;
import com.yy.hiyo.channel.cbase.module.ktv.live.i;
import com.yy.hiyo.channel.cbase.module.ktv.live.j;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.voice.base.bean.g;
import com.yy.mediaservice.d0;
import com.yy.mediaservice.rtc.bean.PreviewMode;
import com.yy.mediaservice.rtc.bean.PreviewQuality;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.ktv.api.biz.SwitchAVModeReq;
import net.ihago.ktv.api.biz.SwitchAVModeRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class BaseLivePresenter implements i, t {

    @NotNull
    public static final a o = null;

    @NotNull
    private final String a;
    private j b;
    private boolean c;
    private boolean d;
    private boolean f;
    private boolean g;
    private boolean h;

    @NotNull
    private m i;
    private int j;
    private boolean k;

    @NotNull
    private Runnable l;
    private int m;

    @NotNull
    private final b n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.cbase.module.ktv.base.c {
        b() {
        }
    }

    public static final class c extends k<SwitchAVModeRsp> {
        c() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(Object r1) {
            x((SwitchAVModeRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.l("BaseLivePresenter", "reportVideoSchemeSwitch onError:" + r3 + " code:" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(AndroidMessage r1) {
            x((SwitchAVModeRsp) r1);
        }

        public void x(@Nullable SwitchAVModeRsp r3) {
            super.v(r3);
            com.yy.base.logger.m.l("BaseLivePresenter", "reportVideoSchemeSwitch message:" + r3, new Object[0]);
        }
    }

    static {
        o = new a(null);
    }

    public BaseLivePresenter(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "mRoomId");
        this.a = r2;
        this.i = new m();
        this.j = 1;
        this.k = true;
        this.l = new com.yy.hiyo.channel.cbase.module.common.b(this);
        this.m = u0.e();
        this.n = new b();
    }

    private static final void C(BaseLivePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        j r2 = r1.b;
        if (r2 != null) goto L5;
        Intrinsics.x("mLiveView");
        r2 = null;
    L5:
        r2.U1(true);
    }

    public static /* synthetic */ void e(BaseLivePresenter r0) {
        p(r0);
    }

    public static /* synthetic */ void f(BaseLivePresenter r0) {
        C(r0);
    }

    public static final /* synthetic */ j g(BaseLivePresenter r0) {
        return r0.b;
    }

    private static final void p(BaseLivePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.h2(true);
        r1.g = true;
        r1.h();
    }

    private final void u(int r4) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "livequality");
        r0.f("ifield", r4);
        com.yy.hiyo.channel.cbase.module.common.a r5 = com.yy.hiyo.channel.cbase.module.common.a.a;
        r0.f("ifieldtwo", r5.h());
        if (r5.k() == false) goto L5;
        int r6 = r5.h();
    L6:
        r0.f("ifieldthree", r6);
        com.yy.yylite.commonbase.hiido.i.M(r0);
        return;
    L5:
        r6 = u0.e();
        goto L6
    }

    private final void v(boolean r4) {
        if (this.j == 1) goto L5;
        return;
    L5:
        if (r4 == false) goto L7;
        SwitchAVModeReq.AVMode r5 = SwitchAVModeReq.AVMode.AVMode_Video;
    L8:
        SwitchAVModeReq r6 = new SwitchAVModeReq.Builder().mode(r5).build();
        r.o().N(this.a, r6, new c());
        return;
    L7:
        r5 = SwitchAVModeReq.AVMode.AVMode_Audio;
        goto L8
    }

    protected final void A(boolean r1) {
        this.f = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.j
    public /* synthetic */ void D3() {
        com.yy.hiyo.channel.cbase.module.ktv.base.i.a(this);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.j
    public /* synthetic */ void D6() {
        com.yy.hiyo.channel.cbase.module.ktv.base.i.b(this);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.i
    public void E1(boolean r25, boolean r26) {
        com.yy.base.logger.m.l("BaseLivePresenter", "mHasStart :" + this.c + ", this:" + this, new Object[0]);
        if (this.c == false) goto L5;
        return;
    L5:
        this.k = r26;
        this.f = true;
        j r5 = this.b;
        j r7 = null;
        if (r5 != null) goto L8;
        Intrinsics.x("mLiveView");
        r5 = null;
    L8:
        r5.G(true, false);
        StringBuilder r6 = new StringBuilder();
        r6.append("startLive execute0 , view:");
        j r9 = this.b;
        if (r9 != null) goto L11;
        Intrinsics.x("mLiveView");
        r9 = null;
    L11:
        r6.append(r9);
        com.yy.base.logger.m.l("BaseLivePresenter", r6.toString(), new Object[0]);
        int r8 = d.a.a(this.m);
        com.yy.mediaservice.rtc.bean.b r1 = new com.yy.mediaservice.rtc.bean.b.a(this.a).i(r26).e(PreviewMode.NORMAL).f(true).g(PreviewQuality.KTV).b(false).c(1).a();
        c0 r10 = ServiceManagerProxy.d();
        Intrinsics.e(r10);
        d0 r11 = (d0) r10.U(d0.class);
        j r12 = this.b;
        if (r12 != null) goto L14;
        Intrinsics.x("mLiveView");
        r12 = null;
    L14:
        r11.TE(r12.getPreviewView(), r1);
        g r2 = new g(null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 1023, null);
        r2.j("file:///android_asset/lookuptable/beauty_hago.png");
        r2.k(0.7f);
        r2.g("file:///android_asset/beauty/beautyfilter.ofeffect");
        c0 r13 = ServiceManagerProxy.d();
        Intrinsics.e(r13);
        ((d0) r13.U(d0.class)).LH(r2);
        u(r8);
        com.yy.base.logger.m.l("BaseLivePresenter", "startLive execute1", new Object[0]);
        u.W(new com.yy.hiyo.channel.cbase.module.common.c(this));
        this.c = true;
        this.d = false;
        this.g = false;
        v(true);
        m r3 = this.i;
        j r4 = this.b;
        if (r4 != null) goto L17;
        Intrinsics.x("mLiveView");
    L18:
        r3.a(r7.getActivityContext());
        return;
    L17:
        r7 = r4;
        goto L18
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.i
    public void Z1() {
        j r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("mLiveView");
        r0 = null;
    L5:
        r0.B0();
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.b
    public boolean a() {
        return this.f;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.b
    public void destroy() {
        com.yy.base.logger.m.l("BaseLivePresenter", "destroy", new Object[0]);
        u.Z(this.l);
        nd(false);
        j r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("mLiveView");
        r0 = null;
    L5:
        r0.J();
        z.i().t(com.yy.framework.core.e.e, this);
    }

    protected void h() {
        throw null;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.i
    public void h2(boolean r5) {
        com.yy.base.logger.m.l("BaseLivePresenter", "onSingEnd,mOnVideoMode:" + this.f + " mHasPause:" + this.d + " isBackground:" + r5, new Object[0]);
        if (this.d == false) goto L5;
        return;
    L5:
        if (this.f == false) goto L12;
        nd(false);
        if (r5 == false) goto L9;
        this.d = true;
    L9:
        v(false);
        return;
    }

    public final void i() {
        j r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("mLiveView");
        r0 = null;
    L5:
        Activity r1 = r0.getActivityContext();
        if (com.yy.base.utils.network.g.Q(com.yy.base.g.b) == false) goto L8;
    L11:
        E1(false, this.k);
        return;
    L8:
        if (com.yy.hiyo.channel.cbase.utils.preference.a.b == true) goto L11;
        e.a.c(r1, new BaseLivePresenter$checkNetWork$1(this), new BaseLivePresenter$checkNetWork$2(this));
    }

    @Override // com.yy.hiyo.mvp.base.callback.a
    @NotNull
    public LiveData<Boolean> isDestroyData() {
        androidx.lifecycle.t r0 = new androidx.lifecycle.t();
        r0.q(Boolean.TRUE);
        return r0;
    }

    protected final boolean k() {
        return this.d;
    }

    protected final boolean l() {
        return this.c;
    }

    protected final boolean m() {
        return this.f;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.i
    public void nd(boolean r4) {
        com.yy.base.logger.m.l("BaseLivePresenter", "stopLive mHasStart:" + this.c + " , this:" + this, new Object[0]);
        if (this.c == false) goto L13;
        c0 r5 = ServiceManagerProxy.d();
        Intrinsics.e(r5);
        ((d0) r5.U(d0.class)).ON();
        j r6 = this.b;
        j r1 = null;
        if (r6 != null) goto L7;
        Intrinsics.x("mLiveView");
        r6 = null;
    L7:
        r6.U1(false);
        this.c = false;
        this.f = false;
        v(false);
        m r7 = this.i;
        j r0 = this.b;
        if (r0 != null) goto L10;
        Intrinsics.x("mLiveView");
    L11:
        r7.b(r1.getActivityContext());
        return;
    L10:
        r1 = r0;
        goto L11
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        if (r3.a != com.yy.framework.core.e.e) goto L24;
        Object r4 = r3.b;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Boolean");
        boolean r5 = ((Boolean) r4).booleanValue();
        if (this.f == false) goto L7;
    L8:
        if (r5 == true) goto L10;
        if (r5 == false) goto L17;
        return;
    L17:
        if (this.g == false) goto L19;
        return;
    L19:
        if (this.d == false) goto L21;
        return;
    L21:
        if (this.c == false) goto L31;
        u.X(this.l, 60000);
        return;
    L31:
        return;
    L10:
        if (this.h == false) goto L12;
        this.f = true;
        this.h = false;
    L12:
        u.Z(this.l);
        if (this.g == false) goto L26;
        r(true);
        this.g = false;
        return;
    L26:
        return;
    L7:
        if (this.h == true) goto L8;
        return;
    }

    protected final boolean o() {
        return this.k;
    }

    public void r(boolean r4) {
        com.yy.base.logger.m.l("BaseLivePresenter", "onSingStart,mOnVideoMode:" + this.f + " mHasPause:" + this.d, new Object[0]);
        if (this.d == true) goto L5;
        return;
    L5:
        if (this.f == false) goto L9;
        E1(false, this.k);
        this.d = false;
        v(true);
        return;
    }

    @Override // com.yy.appbase.basecontract.a
    public void start() {
        z r0 = z.i();
        int r1 = com.yy.framework.core.e.e;
        r0.t(r1, this);
        z.i().p(r1, this);
    }

    public void w(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "iView");
        this.b = r2;
    }

    protected final void y(int r1) {
        this.m = r1;
    }

    protected final void z(boolean r1) {
        this.h = r1;
    }
}
