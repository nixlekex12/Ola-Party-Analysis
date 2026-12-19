package com.yy.hiyo.channel.module.recommend.videoguide;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.module.recommend.base.bean.y0;
import com.yy.hiyo.video.base.player.PlayState;
import com.yy.hiyo.video.base.player.VideoPlayerParam;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class g implements com.yy.hiyo.channel.module.recommend.videoguide.b {

    @NotNull
    public static final a e = null;

    @Nullable
    private com.yy.hiyo.video.base.player.b a;

    @Nullable
    private y0 b;

    @Nullable
    private GuideContainerView c;
    private int d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ g a;
        final /* synthetic */ GuideContainerView b;
        final /* synthetic */ com.yy.hiyo.video.base.player.f c;

        public b(g r1, GuideContainerView r2, com.yy.hiyo.video.base.player.f r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GuideContainerView r0 = g.h(this.a);
            if (r0 == null) goto L5;
            r0.setVisibilityChangeListener(this.a);
        L5:
            m.l("VideoGuidePresenter", "startGuide", new Object[0]);
            com.yy.hiyo.video.base.player.b r1 = g.i(this.a);
            Intrinsics.e(r1);
            com.yy.hiyo.video.base.player.b.a.a(r1, this.b, this.c, null, 4, null);
        }
    }

    static {
        e = new a(null);
    }

    public g() {
        this.d = 8;
    }

    public static final /* synthetic */ GuideContainerView h(g r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.video.base.player.b i(g r0) {
        return r0.a;
    }

    private final boolean j() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L7;
        j r2 = r1.T0();
    L8:
        if (r2 == null) goto L10;
        return true;
    L10:
        return false;
    L7:
        r2 = null;
        goto L8
    }

    private final void k() {
        com.yy.hiyo.video.base.player.b r0 = this.a;
        if (r0 == null) goto L5;
        PlayState r1 = r0.getState();
    L7:
        if (r1 == PlayState.PAUSE) goto L9;
        return;
    L9:
        if (this.d == 0) goto L11;
        return;
    L11:
        if (j() == true) goto L19;
        com.yy.hiyo.video.base.player.b r2 = this.a;
        if (r2 == null) goto L15;
        r2.c();
    L15:
        m();
        return;
    L19:
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void l() {
        y0 r0 = this.b;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L10;
        String r2 = "1";
    L11:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60088685").p("function_id", "video_ctr_enter_click").p("ctr_enter_type", r2));
        return;
    L10:
        r2 = "3";
        goto L11
    L5:
        if (r0.d() != true) goto L7;
        goto L7
    }

    private final void m() {
        y0 r0 = this.b;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L10;
        String r2 = "1";
    L11:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60088685").p("function_id", "video_ctr_enter_show").p("ctr_enter_type", r2));
        m.l("LiveGuideHandler", "testReport   video show", new Object[0]);
        return;
    L10:
        r2 = "3";
        goto L11
    L5:
        if (r0.d() != true) goto L7;
        goto L7
    }

    @Override // com.yy.hiyo.channel.module.recommend.videoguide.c
    public void a(int r4) {
        m.l("VideoGuidePresenter", "onVHolderVisibilityChange, visibility" + r4, new Object[0]);
        if (r4 == 0) goto L6;
        n();
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.videoguide.b
    public void b() {
        com.yy.hiyo.video.base.player.b r0 = this.a;
        if (r0 == null) goto L5;
        PlayState r1 = r0.getState();
    L7:
        if (r1 != PlayState.PLAYING) goto L12;
        com.yy.hiyo.video.base.player.b r2 = this.a;
        if (r2 == null) goto L13;
        r2.b();
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.module.recommend.videoguide.b
    public void c(@NotNull y0 r8, @NotNull GuideContainerView r9) {
        Intrinsics.checkNotNullParameter(r8, "second");
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.CONTENT);
        if (this.a != null) goto L5;
    L8:
        VideoPlayerParam r0 = new VideoPlayerParam(r8.c(), VideoPlayerParam.c.a.b());
        r0.g(VideoPlayerParam.b.a.c());
        this.a = ((com.yy.hiyo.video.base.a) ServiceManagerProxy.getService(com.yy.hiyo.video.base.a.class)).Nr(r0);
        this.b = r8;
        this.c = r9;
        com.yy.hiyo.video.base.player.f r3 = new com.yy.hiyo.video.base.player.f();
        r3.l(true);
        r3.n(false);
        if (u.O() == false) goto L14;
        GuideContainerView r1 = h(this);
        if (r1 == null) goto L13;
        r1.setVisibilityChangeListener(this);
    L13:
        m.l("VideoGuidePresenter", "startGuide", new Object[0]);
        com.yy.hiyo.video.base.player.b r2 = i(this);
        Intrinsics.e(r2);
        com.yy.hiyo.video.base.player.b.a.a(r2, r9, r3, null, 4, null);
    L16:
        if (this.d == 0) goto L18;
    L21:
        b();
        return;
    L18:
        if (j() == true) goto L21;
        m();
        return;
    L14:
        u.W(new b(this, r9, r3));
        goto L16
    L5:
        if (this.c == null) goto L8;
        k();
    }

    @Override // com.yy.hiyo.channel.module.recommend.videoguide.b
    public void d(int r1) {
        this.d = r1;
        if (r1 != 0) goto L5;
        k();
        return;
    L5:
        b();
    }

    @Override // com.yy.hiyo.channel.module.recommend.videoguide.b
    public void e(@NotNull com.yy.appbase.recommend.bean.c r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        b();
        if (Intrinsics.c(r2, this.b) == false) goto L6;
        l();
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.videoguide.b
    public void f() {
        k();
    }

    @Override // com.yy.hiyo.channel.module.recommend.videoguide.b
    public void g() {
        b();
    }

    public void n() {
        com.yy.hiyo.video.base.player.b r0 = this.a;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        GuideContainerView r1 = this.c;
        if (r1 == null) goto L8;
        r1.removeAllViews();
    L8:
        GuideContainerView r2 = this.c;
        if (r2 == null) goto L11;
        r2.c();
    L11:
        this.c = null;
        this.a = null;
    }
}
