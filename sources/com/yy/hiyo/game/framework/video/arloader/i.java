package com.yy.hiyo.game.framework.video.arloader;

import android.content.Context;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.wight.ArEffectView;
import com.yy.hiyo.videorecord.bean.EffectConfig;
import com.yy.hiyo.videorecord.c1;
import com.yy.hiyo.videorecord.k;
import com.yy.hiyo.videorecord.k0;
import com.yy.hiyo.videorecord.t;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class i {

    @NotNull
    private final m a;

    @NotNull
    private final a b;

    @NotNull
    private final String c;

    @Nullable
    private t d;

    @Nullable
    private com.yy.hiyo.game.framework.video.arloader.a e;
    private final j f;

    @Nullable
    private ArEffectView g;

    public interface a {
        @Nullable
        DefaultWindow a();

        void b(@NotNull String r1, boolean r2);

        @NotNull
        com.yy.hiyo.game.service.bean.j s();
    }

    public static final class b implements t.b {
        b() {
        }

        @Override // com.yy.hiyo.videorecord.t.b
        public void a(int r3) {
            com.yy.base.logger.m.l("baseGame", "initGame onFail code :" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.videorecord.t.b
        public void onSuccess(int r3) {
            com.yy.base.logger.m.l("baseGame", "initGame onSuccess id :" + r3, new Object[0]);
        }
    }

    public static final class c implements com.yy.hiyo.sticker.b {
        final /* synthetic */ t.b a;
        final /* synthetic */ i b;

        public static final class a implements t.b {
            final /* synthetic */ t.b a;

            a(t.b r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.videorecord.t.b
            public void a(int r2) {
                this.a.a(r2);
            }

            @Override // com.yy.hiyo.videorecord.t.b
            public void onSuccess(int r2) {
                this.a.onSuccess(r2);
            }
        }

        c(t.b r1, i r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.sticker.b
        public void a() {
            this.a.a(1);
        }

        @Override // com.yy.hiyo.sticker.b
        public void success(@Nullable String r4) {
            if (p1.G(r4) == false) goto L8;
            if (r4 == null) goto L10;
            i r0 = this.b;
            t.b r1 = this.a;
            EffectConfig r2 = new EffectConfig();
            r2.m(r4);
            t r5 = i.h(r0);
            if (r5 == null) goto L11;
            r5.Sl(r2, new a(r1));
            return;
        L11:
            return;
        L10:
            return;
        L8:
            this.a.a(1);
        }
    }

    public static final class d implements k {
        final /* synthetic */ k a;
        final /* synthetic */ int b;
        final /* synthetic */ i c;
        final /* synthetic */ String d;

        d(k r1, int r2, i r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.videorecord.k
        public void a(boolean r2) {
            k r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2);
            return;
        }

        @Override // com.yy.hiyo.videorecord.k
        public void b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "filepath");
            k r3 = this.a;
            if (r3 == null) goto L6;
            r3.b(this.d);
            return;
        }

        @Override // com.yy.hiyo.videorecord.k
        public void c(float r4) {
            k r0 = this.a;
            if (r0 == null) goto L5;
            r0.c(r4);
        L5:
            int r1 = this.b;
            if (r1 > 0) goto L8;
            return;
        L8:
            if (r4 <= r1) goto L12;
            com.yy.base.logger.m.d(this.c.o(), "Record over time max=" + this.b + " cur=" + r4, new Object[0]);
            this.c.j();
            return;
        }

        @Override // com.yy.hiyo.videorecord.k
        public void d(int r2) {
            k r0 = this.a;
            if (r0 == null) goto L6;
            r0.d(r2);
            return;
        }
    }

    public static final class e implements t.c {
        final /* synthetic */ c1 a;
        final /* synthetic */ i b;
        final /* synthetic */ String c;
        final /* synthetic */ t.c d;

        e(c1 r1, i r2, String r3, t.c r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.videorecord.t.c
        public void a(int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "path");
            if (Intrinsics.c(this.a.b(), r4) == false) goto L6;
            this.b.m().b(this.c, false);
            this.d.a(r3, this.c);
            return;
        }
    }

    public i(@NotNull m r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "mCallback");
        this.a = r2;
        this.b = r3;
        this.c = "VideoRecorderLoader";
        this.f = u.k();
    }

    private static final void B(i r2, String r3, t.b r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$path");
        Intrinsics.checkNotNullParameter(r4, "$callback");
        ((com.yy.hiyo.sticker.a) ServiceManagerProxy.c().U(com.yy.hiyo.sticker.a.class)).sb(r2.l(r3), new c(r4, r2));
    }

    private static final void D(i r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        t r3 = r1.d;
        if (r3 == null) goto L6;
        r3.o0(r2);
        return;
    }

    private static final void F(i r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        t r2 = r1.d;
        if (r2 == null) goto L6;
        r2.JC();
        return;
    }

    private static final void I(i r5, k r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        String r0 = r5.p();
        t r1 = r5.d;
        if (r1 == null) goto L6;
        r1.xN(r5.l(r0), false, new d(r6, r7, r5, r0));
        return;
    }

    private static final void L(i r6, t.c r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$callback");
        c1 r0 = new c1();
        r0.f(544);
        r0.d(960);
        long r1 = System.currentTimeMillis();
        StringBuilder r3 = new StringBuilder();
        r3.append("game");
        String r4 = File.separator;
        r3.append(r4);
        r3.append("image");
        r3.append(r4);
        r3.append(r1);
        r3.append(".jpg");
        String r2 = r3.toString();
        r0.e(r6.l(r2));
        t r5 = r6.d;
        if (r5 == null) goto L6;
        r5.uI(r0, new e(r0, r6, r2, r7));
        return;
    }

    public static /* synthetic */ void a(i r0) {
        F(r0);
    }

    public static /* synthetic */ void b(i r0, t.c r1) {
        L(r0, r1);
    }

    public static /* synthetic */ void c(i r0, int r1) {
        D(r0, r1);
    }

    public static /* synthetic */ void d(i r0) {
        z(r0);
    }

    public static /* synthetic */ void e(i r0, String r1, t.b r2) {
        B(r0, r1, r2);
    }

    public static /* synthetic */ void f(i r0, k r1, int r2) {
        I(r0, r1, r2);
    }

    public static /* synthetic */ void g(i r0) {
        k(r0);
    }

    public static final /* synthetic */ t h(i r0) {
        return r0.d;
    }

    private static final void k(i r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        t r2 = r1.d;
        if (r2 == null) goto L6;
        r2.E2();
        return;
    }

    private final String l(String r3) {
        String r0 = this.b.s().getGameInfo().gid;
        Intrinsics.checkNotNullExpressionValue(r0, "mCallback.getGameContext().gameInfo.gid");
        String r4 = com.yy.hiyo.game.framework.engine.b.g(r0, r3);
        if (new File(r4).exists() == true) goto L5;
        w1.y(r4);
    L5:
        return r4;
    }

    private final String p() {
        return "tempvideo" + File.separator + System.currentTimeMillis() + ".mp4";
    }

    private final void r() {
        EffectConfig r0 = new EffectConfig();
        r0.p(1);
        t r1 = this.d;
        if (r1 == null) goto L6;
        r1.Sl(r0, new b());
        return;
    }

    private static final void z(i r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        t r2 = r1.d;
        if (r2 == null) goto L6;
        r2.JC();
        return;
    }

    public final void A(@NotNull final String r3, @NotNull final t.b r4) {
        Intrinsics.checkNotNullParameter(r3, "path");
        Intrinsics.checkNotNullParameter(r4, "callback");
        this.f.execute(new f(this, r3, r4), 0);
    }

    public final void C(final int r5) {
        this.f.execute(new com.yy.hiyo.game.framework.video.arloader.e(this, r5), 0);
    }

    public final void E() {
        this.f.execute(new h(this), 0);
    }

    public final void G(int r6, int r7) {
        if (this.g != null) goto L9;
        t r0 = this.d;
        if (r0 == null) goto L9;
        DefaultWindow r1 = this.b.a();
        if (r1 == null) goto L9;
        Context r3 = r1.getBarLayer().getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "this.barLayer.context");
        this.g = new ArEffectView(r3, r0, r1);
    L9:
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -1);
        if (e0.f() == false) goto L12;
        r2.setMargins(r6, r7, 0, 0);
    L13:
        ArEffectView r8 = this.g;
        if (r8 != null) goto L16;
    L26:
        DefaultWindow r9 = this.b.a();
        if (r9 == null) goto L31;
        RelativeLayout r10 = r9.getBarLayer();
        if (r10 == null) goto L31;
        r10.addView(this.g, r2);
    L31:
        ArEffectView r11 = this.g;
        if (r11 == null) goto L37;
        r11.initView();
        return;
    L37:
        return;
    L16:
        if (r8.getParent() == null) goto L26;
        if ((r8.getParent() instanceof ViewGroup) == false) goto L26;
        ViewParent r12 = r8.getParent();     // Catch: Exception -> L21
        Intrinsics.f(r12, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L21
        ((ViewGroup) r12).removeView(r8);     // Catch: Exception -> L21
    L21:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L26;
        throw e;
    L12:
        r2.setMargins(0, r7, r6, 0);
        goto L13
    }

    public final void H(@Nullable final k r3, final int r4) {
        this.f.execute(new g(this, r3, r4), 0);
    }

    public final void J() {
        t r0 = this.d;
        if (r0 == null) goto L6;
        r0.switchCamera();
        return;
    }

    public final void K(@NotNull final t.c r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        this.f.execute(new com.yy.hiyo.game.framework.video.arloader.c(this, r5), 0);
    }

    public final void i() {
        t r0 = this.d;
        if (r0 == null) goto L5;
        r0.Ol();
    L5:
        t r1 = this.d;
        if (r1 == null) goto L8;
        r1.Ng();
    L8:
        t r2 = this.d;
        if (r2 == null) goto L11;
        r2.B8();
    L11:
        ArEffectView r3 = this.g;
        if (r3 == null) goto L14;
        r3.f0();
    L14:
        this.d = null;
        this.e = null;
        this.g = null;
    }

    public final void j() {
        this.f.execute(new com.yy.hiyo.game.framework.video.arloader.d(this), 0);
    }

    @NotNull
    public final a m() {
        return this.b;
    }

    @Nullable
    public final SurfaceView n() {
        t r0 = this.d;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.Fw();
    }

    @NotNull
    public final String o() {
        return this.c;
    }

    public final void q() {
        ArEffectView r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getParent() != null) goto L7;
        return;
    L7:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L19;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L21;
        throw e;
    L21:
        return;
    }

    public final void s(@NotNull ViewGroup r3, @NotNull com.yy.hiyo.game.service.c r4, @NotNull GameInfo r5) {
        Intrinsics.checkNotNullParameter(r3, "container");
        Intrinsics.checkNotNullParameter(r4, "iCocosProxyService");
        Intrinsics.checkNotNullParameter(r5, "gameInfo");
        this.d = ((com.yy.hiyo.videorecord.u) ServiceManagerProxy.c().U(com.yy.hiyo.videorecord.u.class)).Ar();
        k0 r0 = new k0();
        r0.g(false);
        t r1 = this.d;
        if (r1 == null) goto L5;
        r1.y4(r3, r0);
    L5:
        com.yy.hiyo.game.framework.video.arloader.a r6 = new com.yy.hiyo.game.framework.video.arloader.a(this.a, r4, this);
        this.e = r6;
        r6.vO(r5);
        t r7 = this.d;
        if (r7 == null) goto L8;
        r7.L1();
    L8:
        t r8 = this.d;
        if (r8 == null) goto L11;
        r8.Oh();
    L11:
        r();
        t r9 = this.d;
        if (r9 == null) goto L17;
        DefaultWindow r10 = this.b.a();
        if (r10 == null) goto L18;
        Context r2 = r10.getBarLayer().getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "it.barLayer.context");
        this.g = new ArEffectView(r2, r9, r10);
        return;
    L18:
        return;
    }

    public final void t() {
        t r0 = this.d;
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    }

    public final void u() {
        t r0 = this.d;
        if (r0 == null) goto L6;
        r0.onResume();
        return;
    }

    public final void v(boolean r1) {
        if (r1 == false) goto L6;
        ArEffectView r2 = this.g;
        if (r2 == null) goto L10;
        r2.g0();
        return;
    L10:
        return;
    L6:
        ArEffectView r3 = this.g;
        if (r3 == null) goto L12;
        r3.W();
        return;
    }

    public final void w(boolean r1) {
        if (r1 == false) goto L6;
        ArEffectView r2 = this.g;
        if (r2 == null) goto L10;
        r2.h0();
        return;
    L10:
        return;
    L6:
        ArEffectView r3 = this.g;
        if (r3 == null) goto L12;
        r3.X();
        return;
    }

    public final void x(boolean r1) {
        if (r1 == false) goto L6;
        ArEffectView r2 = this.g;
        if (r2 == null) goto L10;
        r2.i0();
        return;
    L10:
        return;
    L6:
        ArEffectView r3 = this.g;
        if (r3 == null) goto L12;
        r3.Y();
        return;
    }

    public final void y() {
        this.f.execute(new com.yy.hiyo.game.framework.video.arloader.b(this), 0);
    }
}
