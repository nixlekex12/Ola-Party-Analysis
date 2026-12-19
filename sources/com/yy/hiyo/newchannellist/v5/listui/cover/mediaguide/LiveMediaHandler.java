package com.yy.hiyo.newchannellist.v5.listui.cover.mediaguide;

import android.content.Context;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.framework.core.e;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.f;
import com.yy.framework.core.ui.q;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.voice.base.mediav1.bean.From;
import com.yy.mediaservice.o0;
import com.yy.mediaservice.u;
import com.yy.mediaservice.x;
import com.yy.weight.BiasPlayerContainer;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class LiveMediaHandler implements com.yy.hiyo.newchannellist.v5.listui.cover.mediaguide.a, t {

    @Nullable
    private BiasPlayerContainer a;

    @Nullable
    private VideoContainerView b;
    private int c;

    @Nullable
    private Context d;

    @Nullable
    private com.yy.hiyo.newchannellist.data.b f;

    @Nullable
    private y g;
    private boolean h;

    @Nullable
    private u i;

    @NotNull
    private final Runnable j;

    @NotNull
    private final LiveMediaHandler$playerListener$1 k;

    @NotNull
    private final Runnable l;

    public static final class a implements DefaultWindow.a {
        final /* synthetic */ LiveMediaHandler a;

        a(LiveMediaHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            q.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            q.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            q.g(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void e(@Nullable DefaultWindow r2) {
            q.i(this, r2);
            if (r2 == null) goto L5;
            String r3 = r2.getName();
        L7:
            if (Intrinsics.c(r3, "HomePageNew") == true) goto L10;
            this.a.E();
            return;
        L10:
            return;
        L5:
            r3 = null;
            goto L7
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void f(DefaultWindow r1) {
            q.f(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            q.h(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void l(DefaultWindow r1) {
            q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void n(DefaultWindow r1) {
            q.d(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void p(DefaultWindow r1) {
            q.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            q.j(this, r1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.yy.hiyo.newchannellist.v5.listui.cover.mediaguide.LiveMediaHandler$playerListener$1] */
    public LiveMediaHandler() {
        this.c = 8;
        this.h = d1.g("key_home_media_guide_window_check", false);
        this.j = new b(this);
        this.k = new LiveMediaHandler$playerListener$1(this);
        z.i().p(com.yy.appbase.notify.a.H, this);
        z.i().p(com.yy.appbase.notify.a.I, this);
        z.i().p(e.e, this);
        if (this.h == false) goto L5;
        n();
    L5:
        this.l = new c(this);
    }

    private static final void A(LiveMediaHandler r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.x();
    }

    private final void C() {
        if (o() == false) goto L18;
        BiasPlayerContainer r0 = this.a;
        if (r0 == null) goto L19;
        com.yy.hiyo.newchannellist.data.b r1 = this.f;
        if (r1 != null) goto L9;
        return;
    L9:
        if (this.i != null) goto L11;
        this.i = ((x) ServiceManagerProxy.getService(x.class)).cv();
    L11:
        u r2 = this.i;
        if (r2 == null) goto L14;
        r2.c(this.k);
    L14:
        k.w(this, new LiveMediaHandler$realStart$1$1$1(this));
        u r3 = this.i;
        if (r3 == null) goto L21;
        r3.b(new o0.a(r1.b()).e(r1.d()).d((int) com.yy.hiyo.voice.base.c.m).c(From.EXT_LIST_PREVIEW).b(com.yy.hiyo.voice.base.mediav1.protocal.a.a()).a(), r0);
        return;
    L21:
        return;
    L19:
        return;
    }

    public static /* synthetic */ void b(LiveMediaHandler r0) {
        A(r0);
    }

    public static /* synthetic */ void c(LiveMediaHandler r0) {
        q(r0);
    }

    public static final /* synthetic */ Context d(LiveMediaHandler r0) {
        return r0.d;
    }

    public static final /* synthetic */ BiasPlayerContainer e(LiveMediaHandler r0) {
        return r0.a;
    }

    public static final /* synthetic */ VideoContainerView f(LiveMediaHandler r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.newchannellist.data.b g(LiveMediaHandler r0) {
        return r0.f;
    }

    public static final /* synthetic */ Runnable h(LiveMediaHandler r0) {
        return r0.j;
    }

    public static final /* synthetic */ void i(LiveMediaHandler r0) {
        r0.u();
    }

    public static final /* synthetic */ void j(LiveMediaHandler r0) {
        r0.C();
    }

    public static final /* synthetic */ void k(LiveMediaHandler r0, Context r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void l(LiveMediaHandler r0, VideoContainerView r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void m(LiveMediaHandler r0, com.yy.hiyo.newchannellist.data.b r1) {
        r0.f = r1;
    }

    private final void n() {
        DefaultWindow.addGlobalMonitor(new a(this));
    }

    private final void p() {
        VideoContainerView r0 = this.b;
        if (r0 == null) goto L5;
        r0.c();
    L5:
        VideoContainerView r1 = this.b;
        if (r1 == null) goto L8;
        r1.removeAllViews();
    L8:
        this.b = null;
        this.a = null;
        this.f = null;
        this.d = null;
    }

    private static final void q(LiveMediaHandler r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        y r0 = r4.g;
        Object r1 = null;
        if (r0 == null) goto L5;
        Integer r2 = Integer.valueOf(r0.a);
    L6:
        int r3 = com.yy.appbase.notify.a.I;
        if (r2 != null) goto L10;
    L12:
        int r5 = com.yy.appbase.notify.a.H;
        if (r2 != null) goto L16;
    L18:
        int r6 = e.e;
        if (r2 != null) goto L22;
        return;
    L22:
        if (r2.intValue() != r6) goto L30;
        y r7 = r4.g;
        if (r7 == null) goto L26;
        r1 = r7.b;
    L26:
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.Boolean");
        r4.v(((Boolean) r1).booleanValue());
        return;
    L30:
        return;
    L16:
        if (r2.intValue() != r5) goto L18;
        r4.r();
        return;
    L10:
        if (r2.intValue() != r3) goto L12;
        r4.s();
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final DefaultWindow t() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        h r1 = (h) r0.U(h.class);
        if (r1 == null) goto L11;
        com.yy.framework.service.h r2 = r1.mN();
        if (r2 == null) goto L11;
        f r3 = r2.k2();
        if (r3 == null) goto L11;
        AbstractWindow r4 = r3.f();
    L13:
        if ((r4 instanceof DefaultWindow) == true) goto L15;
        return null;
    L15:
        return (DefaultWindow) r4;
    L11:
        r4 = null;
        goto L13
    }

    private final void u() {
        if (this.a != null) goto L15;
        Context r1 = this.d;
        Intrinsics.e(r1);
        BiasPlayerContainer r0 = new BiasPlayerContainer(r1);
        r0.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        com.yy.appbase.unifyconfig.config.a r2 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r2 instanceof q2) == false) goto L11;
        q2 r3 = (q2) r2;
        if (r3.a().T1 <= 0.0f) goto L11;
        if (r3.a().T1 >= 1.0f) goto L11;
        r0.setVerticalBias(r3.a().T1);
    L11:
        this.a = r0;
        VideoContainerView r4 = this.b;
        if (r4 == null) goto L16;
        r4.addView(r0);
        return;
    L16:
        return;
    }

    private final void x() {
        m.l("LiveMediaHandler", "onPaidLivePreviewTimeEnd", new Object[0]);
        E();
        if (g.e() == false) goto L6;
        ToastUtils.r("Dev:PaidLive试看结束");
        return;
    }

    public void B() {
        u r0 = this.i;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L20;
        u r2 = this.i;
        if (r2 == null) goto L12;
        r2.c(null);
    L12:
        u r3 = this.i;
        if (r3 == null) goto L15;
        r3.stop();
    L15:
        VideoContainerView r4 = this.b;
        if (r4 == null) goto L21;
        r4.setVisibility(8);
        return;
    L21:
        return;
    L20:
        return;
    L5:
        if (r0.a() != true) goto L7;
        goto L7
    }

    public void D(@NotNull final com.yy.hiyo.newchannellist.data.b r2, @NotNull final VideoContainerView r3) {
        Intrinsics.checkNotNullParameter(r2, "second");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
        k.w(this, new LiveMediaHandler$startGuide$1(r2, this, r3));
    }

    public void E() {
        B();
        p();
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.cover.mediaguide.a
    public void a(int r1) {
        if (r1 == 0) goto L5;
        E();
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        this.g = r3;
        if (r3 != null) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.Z(this.l);
        com.yy.base.taskexecutor.u.X(this.l, 1000);
    }

    public final boolean o() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return false;
    L5:
        c0 r0 = ServiceManagerProxy.d();
        String r1 = null;
        if (r0 == null) goto L10;
        l r2 = (l) r0.U(l.class);
        if (r2 == null) goto L10;
        j r3 = r2.T0();
    L12:
        if (this.c != 0) goto L28;
        if (r3 != null) goto L28;
        u r4 = this.i;
        if (r4 != null) goto L17;
    L19:
        boolean r5 = false;
    L20:
        if (r5 == true) goto L28;
        DefaultWindow r6 = t();
        if (r6 == null) goto L25;
        r1 = r6.getWindowName();
    L25:
        if (Intrinsics.c(r1, "HomePageNew") == false) goto L28;
        return true;
    L17:
        if (r4.a() != true) goto L19;
        r5 = true;
    L28:
        return false;
    L10:
        r3 = null;
        goto L12
    }

    public void r() {
        B();
        VideoContainerView r0 = this.b;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
        return;
    }

    public void s() {
        C();
    }

    public void v(boolean r1) {
        if (r1 == true) goto L4;
    L6:
        B();
        return;
    L4:
        if (this.c != 0) goto L6;
        C();
    }

    public void w() {
        E();
    }

    public void y() {
        u r0 = this.i;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L14;
        VideoContainerView r2 = this.b;
        if (r2 == null) goto L15;
        r2.setVisibility(8);
        return;
    L15:
        return;
    L14:
        return;
    L5:
        if (r0.a() != true) goto L7;
        goto L7
    }

    public void z(int r4) {
        m.l("LiveMediaHandler", "onTabVisibilityChange " + r4, new Object[0]);
        if (r4 != 0) goto L5;
        this.c = r4;
        C();
        return;
    L5:
        E();
        this.c = r4;
    }
}
