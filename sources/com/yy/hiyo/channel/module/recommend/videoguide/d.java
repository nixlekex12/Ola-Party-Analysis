package com.yy.hiyo.channel.module.recommend.videoguide;

import android.content.Context;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.module.recommend.base.bean.y0;
import com.yy.hiyo.voice.base.mediav1.bean.From;
import com.yy.mediaservice.PlayerErrorReason;
import com.yy.mediaservice.o0;
import com.yy.mediaservice.u;
import com.yy.mediaservice.w0;
import com.yy.mediaservice.x;
import com.yy.weight.BiasPlayerContainer;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements com.yy.hiyo.channel.module.recommend.videoguide.b {

    @NotNull
    public static final a h = null;

    @Nullable
    private BiasPlayerContainer a;

    @Nullable
    private GuideContainerView b;
    private int c;

    @Nullable
    private Context d;

    @Nullable
    private y0 e;

    @Nullable
    private u f;

    @NotNull
    private final b g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends w0 {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void J3(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            boolean r5 = false;
            m.l("LiveGuideHandler", "on video playing", new Object[0]);
            GuideContainerView r6 = d.j(this.a);
            if (r6 == null) goto L6;
            r6.setVisibility(0);
        L6:
            y0 r7 = d.h(this.a);
            if (r7 != null) goto L9;
        L11:
            if (r5 == false) goto L13;
            String r8 = "2";
        L14:
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("60088685").p("function_id", "video_ctr_enter_show").p("ctr_enter_type", r8));
            return;
        L13:
            r8 = "4";
            goto L14
        L9:
            if (r7.d() != true) goto L11;
            r5 = true;
            goto L11
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void W2(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            BiasPlayerContainer r5 = d.i(this.a);
            if (r5 == null) goto L6;
            r5.gc(r3, r4);
            return;
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void fe(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2) {
            Intrinsics.checkNotNullParameter(r2, "stream");
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void l9(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, @NotNull PlayerErrorReason r3) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            Intrinsics.checkNotNullParameter(r3, "reason");
            m.l("LiveGuideHandler", "onPlayerError " + r3, new Object[0]);
            this.a.o();
        }
    }

    static {
        h = new a(null);
    }

    public d() {
        this.c = 8;
        this.g = new b(this);
    }

    public static final /* synthetic */ y0 h(d r0) {
        return r0.e;
    }

    public static final /* synthetic */ BiasPlayerContainer i(d r0) {
        return r0.a;
    }

    public static final /* synthetic */ GuideContainerView j(d r0) {
        return r0.b;
    }

    private final void l() {
        GuideContainerView r0 = this.b;
        if (r0 == null) goto L5;
        r0.c();
    L5:
        GuideContainerView r1 = this.b;
        if (r1 == null) goto L8;
        r1.removeAllViews();
    L8:
        this.b = null;
        this.a = null;
        this.e = null;
        this.d = null;
    }

    private final void m() {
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
        GuideContainerView r4 = this.b;
        if (r4 == null) goto L16;
        r4.addView(r0);
        return;
    L16:
        return;
    }

    private final void n() {
        if (k() == false) goto L18;
        BiasPlayerContainer r0 = this.a;
        if (r0 == null) goto L19;
        y0 r1 = this.e;
        if (r1 != null) goto L9;
        return;
    L9:
        if (this.f != null) goto L11;
        this.f = ((x) ServiceManagerProxy.getService(x.class)).cv();
    L11:
        u r2 = this.f;
        if (r2 == null) goto L14;
        r2.c(this.g);
    L14:
        u r3 = this.f;
        if (r3 == null) goto L21;
        r3.b(new o0.a(r1.getId()).e(r1.getMiddlewareInfo()).d((int) com.yy.hiyo.voice.base.c.m).c(From.EXT_LIST_PREVIEW).a(), r0);
        return;
    L21:
        return;
    L19:
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.videoguide.c
    public void a(int r1) {
        if (r1 == 0) goto L5;
        o();
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.videoguide.b
    public void b() {
        u r0 = this.f;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L20;
        u r2 = this.f;
        if (r2 == null) goto L12;
        r2.c(null);
    L12:
        u r3 = this.f;
        if (r3 == null) goto L15;
        r3.stop();
    L15:
        GuideContainerView r4 = this.b;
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

    @Override // com.yy.hiyo.channel.module.recommend.videoguide.b
    public void c(@NotNull y0 r3, @NotNull GuideContainerView r4) {
        Intrinsics.checkNotNullParameter(r3, "second");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        if (k() == true) goto L6;
        return;
    L6:
        if (r3.getMiddlewareInfo().length() != 0) goto L8;
        boolean r0 = true;
    L9:
        if (r0 == false) goto L13;
        m.d("LiveGuideHandler", "startGuide return middlewareInfo isEmpty", new Object[0]);
        return;
    L13:
        if (this.e != null) goto L15;
    L16:
        this.e = r3;
        this.d = r4.getContext();
        this.b = r4;
        r4.setVisibilityChangeListener(this);
        GuideContainerView r5 = this.b;
        if (r5 == null) goto L20;
        r5.setVisibility(4);
    L20:
        m();
        n();
        return;
    L15:
        if (this.d != null) goto L20;
    L8:
        r0 = false;
        goto L9
    }

    @Override // com.yy.hiyo.channel.module.recommend.videoguide.b
    public void d(int r1) {
        if (r1 != 0) goto L4;
        this.c = r1;
        n();
        return;
    L4:
        b();
        this.c = r1;
    }

    @Override // com.yy.hiyo.channel.module.recommend.videoguide.b
    public void e(@NotNull com.yy.appbase.recommend.bean.c r4) {
        Intrinsics.checkNotNullParameter(r4, "radiochannel");
        b();
        if (Intrinsics.c(this.e, r4) == false) goto L15;
        y0 r5 = this.e;
        boolean r0 = true;
        if (r5 != null) goto L7;
    L9:
        r0 = false;
    L10:
        if (r0 == false) goto L12;
        String r6 = "2";
    L13:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60088685").p("function_id", "video_ctr_enter_click").p("ctr_enter_type", r6));
        return;
    L12:
        r6 = "4";
        goto L13
    L7:
        if (r5.d() != true) goto L9;
    }

    @Override // com.yy.hiyo.channel.module.recommend.videoguide.b
    public void f() {
        n();
    }

    @Override // com.yy.hiyo.channel.module.recommend.videoguide.b
    public void g() {
        b();
        GuideContainerView r0 = this.b;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
        return;
    }

    public final boolean k() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return false;
    L5:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L10;
        j r2 = r1.T0();
    L12:
        if (this.c != 0) goto L23;
        if (r2 != null) goto L23;
        u r3 = this.f;
        if (r3 != null) goto L17;
    L19:
        boolean r4 = false;
    L20:
        if (r4 == true) goto L23;
        return true;
    L17:
        if (r3.a() != true) goto L19;
        r4 = true;
    L23:
        return false;
    L10:
        r2 = null;
        goto L12
    }

    public void o() {
        b();
        l();
    }
}
