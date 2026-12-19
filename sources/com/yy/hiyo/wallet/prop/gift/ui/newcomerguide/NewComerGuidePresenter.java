package com.yy.hiyo.wallet.prop.gift.ui.newcomerguide;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import biz.SourceEntry;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.hiyo.wallet.databinding.s0;
import com.yy.hiyo.wallet.prop.gift.data.bean.GiftPanelIconInfo;
import com.yy.hiyo.wallet.prop.gift.data.bean.GiftPanelIconMsgInfo;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class NewComerGuidePresenter implements com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.b {

    @NotNull
    public static final a v = null;

    @NotNull
    private final ViewGroup a;

    @NotNull
    private final com.yy.hiyo.wallet.prop.handler.i b;

    @NotNull
    private final GiftHandlerParam c;

    @Nullable
    private final com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.a d;

    @NotNull
    private final kotlin.j e;

    @NotNull
    private final kotlin.j f;

    @Nullable
    private AnimatorSet g;

    @Nullable
    private ObjectAnimator h;

    @Nullable
    private ObjectAnimator i;

    @Nullable
    private ObjectAnimator j;

    @Nullable
    private ObjectAnimator k;
    private boolean l;

    @NotNull
    private final kotlin.j m;
    private boolean n;

    @NotNull
    private final s0 o;

    @NotNull
    private final kotlin.j p;

    @NotNull
    private final kotlin.j q;

    @NotNull
    private final kotlin.j r;
    private boolean s;

    @Nullable
    private GiftPanelIconMsgInfo t;

    @Nullable
    private com.yy.hiyo.wallet.prop.gift.data.bean.b u;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ NewComerGuidePresenter a;

        public b(NewComerGuidePresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            File r0 = com.yy.base.utils.filestorage.b.l().d(true, "gift");
            if (NewComerGuidePresenter.q(this.a) != null) goto L12;
            if (this.a.a() == false) goto L12;
            byte[] r1 = w1.p0(new File(r0, NewComerGuidePresenter.p(this.a)));
            if (r1 == null) goto L12;
            Intrinsics.checkNotNullExpressionValue(r1, "bs");
            String r2 = p1.a(r1);
            NewComerGuidePresenter.y(this.a, (GiftPanelIconMsgInfo) com.yy.base.utils.json.a.k(r2, new c().getType()));
            GiftPanelIconMsgInfo r3 = NewComerGuidePresenter.q(this.a);
            Intrinsics.e(r3);
            GiftPanelIconInfo r4 = r3.getIconInfo();
            if (r4 == null) goto L12;
            u.X(new d(this.a, r4), 1000);
        L12:
            if (NewComerGuidePresenter.m(this.a) == null) goto L14;
            return;
        L14:
            if (this.a.O() == false) goto L22;
            byte[] r5 = w1.p0(new File(r0, NewComerGuidePresenter.n(this.a)));
            if (r5 == null) goto L23;
            Intrinsics.checkNotNullExpressionValue(r5, "bs");
            String r6 = p1.a(r5);
            NewComerGuidePresenter.v(this.a, (com.yy.hiyo.wallet.prop.gift.data.bean.b) com.yy.base.utils.json.a.k(r6, new e().getType()));
            com.yy.hiyo.wallet.prop.gift.data.bean.b r7 = NewComerGuidePresenter.m(this.a);
            Intrinsics.e(r7);
            GiftPanelIconInfo r8 = r7.getIconInfo();
            if (r8 == null) goto L24;
            u.X(new f(this.a, r8), 1000);
            return;
        L24:
            return;
        L23:
            return;
        }
    }

    public static final class c extends com.google.gson.reflect.a<GiftPanelIconMsgInfo> {
        c() {
        }
    }

    static final class d implements Runnable {
        final /* synthetic */ NewComerGuidePresenter a;
        final /* synthetic */ GiftPanelIconInfo b;

        d(NewComerGuidePresenter r1, GiftPanelIconInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NewComerGuidePresenter.B(this.a, this.b);
        }
    }

    public static final class e extends com.google.gson.reflect.a<com.yy.hiyo.wallet.prop.gift.data.bean.b> {
        e() {
        }
    }

    static final class f implements Runnable {
        final /* synthetic */ NewComerGuidePresenter a;
        final /* synthetic */ GiftPanelIconInfo b;

        f(NewComerGuidePresenter r1, GiftPanelIconInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NewComerGuidePresenter.B(this.a, this.b);
        }
    }

    public static final class g extends AnimatorListenerAdapter {
        final /* synthetic */ NewComerGuidePresenter a;

        g(NewComerGuidePresenter r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            this.a.D().setClickable(false);
            NewComerGuidePresenter.A(this.a);
            ObjectAnimator r3 = NewComerGuidePresenter.t(this.a);
            if (r3 == null) goto L6;
            r3.cancel();
            return;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            NewComerGuidePresenter.x(this.a, false);
            ObjectAnimator r3 = NewComerGuidePresenter.r(this.a);
            if (r3 == null) goto L5;
            r3.cancel();
        L5:
            ObjectAnimator r4 = NewComerGuidePresenter.t(this.a);
            if (r4 == null) goto L9;
            r4.cancel();
            return;
        }
    }

    public static final class h extends AnimatorListenerAdapter {
        final /* synthetic */ NewComerGuidePresenter a;
        final /* synthetic */ View b;

        public static final class a implements Runnable {
            final /* synthetic */ NewComerGuidePresenter a;

            a(NewComerGuidePresenter r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (NewComerGuidePresenter.o(this.a) == false) goto L9;
                ObjectAnimator r0 = NewComerGuidePresenter.r(this.a);
                if (r0 == null) goto L7;
                r0.start();
            L7:
                u.X(this, 1500);
                return;
            }
        }

        h(NewComerGuidePresenter r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r7) {
            Intrinsics.checkNotNullParameter(r7, "animation");
            NewComerGuidePresenter.x(this.a, true);
            ObjectAnimator r8 = NewComerGuidePresenter.t(this.a);
            if (r8 == null) goto L6;
            r8.start();
        L6:
            if (NewComerGuidePresenter.j(this.a).d != null) goto L8;
            return;
        L8:
            NewComerGuidePresenter.j(this.a).d.setVisibility(0);
            NewComerGuidePresenter r9 = this.a;
            ObjectAnimator r0 = com.yy.base.ani.g.a(NewComerGuidePresenter.j(r9).d, View.TRANSLATION_X, new float[]{0.0f, this.b.getWidth()});
            r0.setDuration(1000);
            NewComerGuidePresenter.z(r9, r0);
            u.W(new a(this.a));
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            this.a.D().setClickable(true);
        }
    }

    public static final class i extends AnimatorListenerAdapter {
        final /* synthetic */ View a;
        final /* synthetic */ NewComerGuidePresenter b;
        final /* synthetic */ GiftPanelIconMsgInfo c;
        final /* synthetic */ long d;
        final /* synthetic */ long f;

        i(View r1, NewComerGuidePresenter r2, GiftPanelIconMsgInfo r3, long r4, long r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r6;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r7) {
            Intrinsics.checkNotNullParameter(r7, "animation");
            ViewParent r8 = this.a.getParent();
            if (r8 == null) goto L5;
            ViewGroup r9 = (ViewGroup) r8;
            r9.removeView(this.a);
        L5:
            com.yy.hiyo.wallet.base.revenue.gift.event.d r0 = NewComerGuidePresenter.l(this.b).getBehavior();
            GiftPanelIconInfo r10 = this.c.getIconInfo();
            if (r10 == null) goto L8;
            String r11 = r10.getIcon();
        L9:
            r0.m1(r11, this.d, this.f);
            return;
        L8:
            r11 = null;
            goto L9
        }
    }

    public static final class j implements com.yy.base.imageloader.g.f {
        final /* synthetic */ NewComerGuidePresenter a;
        final /* synthetic */ RecycleImageView b;

        j(NewComerGuidePresenter r1, RecycleImageView r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            AnimatorSet r4 = NewComerGuidePresenter.s(this.a);
            if (r4 == null) goto L5;
            Boolean r5 = Boolean.valueOf(r4.isRunning());
        L7:
            if (com.yy.appbase.extension.a.a(r5) == false) goto L11;
            AnimatorSet r6 = NewComerGuidePresenter.s(this.a);
            if (r6 == null) goto L11;
            r6.end();
        L11:
            AnimatorSet r7 = NewComerGuidePresenter.s(this.a);
            if (r7 == null) goto L14;
            r7.start();
        L14:
            this.b.setVisibility(0);
            NewComerGuidePresenter.u(this.a, "send_gift_guide_show");
            return;
        L5:
            r5 = null;
            goto L7
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            com.yy.base.logger.m.l("NewComerGuidePresenter", "showObtainAnim, load image failed:" + r3, new Object[0]);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    @SourceDebugExtension
    public static final class k implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.prop.gift.data.bean.c a;
        final /* synthetic */ String b;

        public k(com.yy.hiyo.wallet.prop.gift.data.bean.c r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String r0 = new com.google.gson.e().u(this.a);
            File r2 = new File(com.yy.base.utils.filestorage.b.l().d(true, "gift"), this.b);
            Intrinsics.checkNotNullExpressionValue(r0, "json");
            byte[] r1 = r0.getBytes(kotlin.text.b.b);
            Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).getBytes(charset)");
            w1.R0(r2, r1, false);
        }
    }

    public static final class l implements com.opensource.svgaplayer.e {
        final /* synthetic */ NewComerGuidePresenter a;

        l(NewComerGuidePresenter r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            NewComerGuidePresenter.w(this.a, false);
            int r0 = d1.k("key_guide_gift_id" + com.yy.appbase.account.b.n());
            com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.a r1 = NewComerGuidePresenter.k(this.a);
            if (r1 == null) goto L6;
            r1.i(r0);
            return;
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public static final class m implements com.yy.framework.core.ui.svga.a {
        m() {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            com.yy.base.logger.m.l("NewComerGuidePresenter", "showGiftEffect, load svga failed:" + r3, new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r3) {
            com.yy.base.logger.m.l("NewComerGuidePresenter", "showGiftEffect, load svga success", new Object[0]);
        }
    }

    static {
        v = new a(null);
    }

    public NewComerGuidePresenter(@NotNull ViewGroup r3, @NotNull com.yy.hiyo.wallet.prop.handler.i r4, @NotNull GiftHandlerParam r5, @Nullable com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.a r6) {
        Intrinsics.checkNotNullParameter(r3, "layer");
        Intrinsics.checkNotNullParameter(r4, "handlerManager");
        Intrinsics.checkNotNullParameter(r5, "handlerParam");
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = kotlin.k.b(NewComerGuidePresenter$mIconWidth$2.INSTANCE);
        this.f = kotlin.k.b(NewComerGuidePresenter$mIconHeight$2.INSTANCE);
        this.m = kotlin.k.b(NewComerGuidePresenter$model$2.INSTANCE);
        Context r7 = r3.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "layer.context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        s0 r9 = s0.c(r8, r3, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(layer.con…idePanelBinding::inflate)");
        this.o = r9;
        this.p = kotlin.k.b(new NewComerGuidePresenter$mPanel$2(this));
        this.q = kotlin.k.b(NewComerGuidePresenter$mSendGiftFileName$2.INSTANCE);
        this.r = kotlin.k.b(NewComerGuidePresenter$mConsumeGuideFileName$2.INSTANCE);
        K();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = s0.c(r10, r3, false);
        goto L7
    }

    public static final /* synthetic */ void A(NewComerGuidePresenter r0) {
        r0.R();
    }

    public static final /* synthetic */ void B(NewComerGuidePresenter r0, GiftPanelIconInfo r1) {
        r0.T(r1);
    }

    private final boolean C() {
        boolean r0 = d1.g("key_had_send_gift_guide_notify" + com.yy.appbase.account.b.n(), false);
        boolean r2 = d1.g("key_complete_send_gift_guide" + com.yy.appbase.account.b.n(), false);
        if (r0 == false) goto L5;
        if (r2 == true) goto L5;
        return false;
    L5:
        return true;
    }

    private final String E() {
        return (String) this.r.getValue();
    }

    private final int F() {
        return ((Number) this.f.getValue()).intValue();
    }

    private final int G() {
        return ((Number) this.e.getValue()).intValue();
    }

    private final YYConstraintLayout H() {
        return (YYConstraintLayout) this.p.getValue();
    }

    private final String I() {
        return (String) this.q.getValue();
    }

    private final com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.e J() {
        return (com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.e) this.m.getValue();
    }

    private final void K() {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(this), 0, r0.a());
    }

    private final void L(View r9) {
        if (this.s == false) goto L5;
        return;
    L5:
        ObjectAnimator r1 = com.yy.base.ani.g.a(this.o.b, View.TRANSLATION_Y, new float[]{0.0f, w0.d(5.0f), 0.0f});
        r1.setDuration(1300);
        this.j = r1;
        r1.setRepeatCount(10);
        this.h = com.yy.base.ani.g.a(r9, View.TRANSLATION_Y, new float[]{w0.d(310.0f), 0.0f});
        this.i = com.yy.base.ani.g.a(r9, View.TRANSLATION_Y, new float[]{0.0f, w0.d(310.0f)});
        ObjectAnimator r0 = this.h;
        if (r0 == null) goto L9;
        r0.setDuration(300);
    L9:
        ObjectAnimator r2 = this.i;
        if (r2 == null) goto L13;
        r2.setDuration(300);
    L13:
        this.s = true;
        ObjectAnimator r3 = this.i;
        if (r3 == null) goto L16;
        r3.addListener(new g(this));
    L16:
        ObjectAnimator r4 = this.h;
        if (r4 == null) goto L20;
        r4.addListener(new h(this, r9));
        return;
    }

    private final void M(View r15, GiftPanelIconMsgInfo r16) {
        com.yy.hiyo.wallet.base.revenue.gift.param.c r0 = this.c.getBehavior().getGiftButtonParam();
        ObjectAnimator r2 = com.yy.base.ani.g.a(r15, View.SCALE_X, new float[]{0.0f, 1.2f});
        ObjectAnimator r4 = com.yy.base.ani.g.a(r15, View.SCALE_Y, new float[]{0.0f, 1.2f});
        AnimatorSet r5 = com.yy.base.ani.f.a();
        r5.setDuration(600);
        r5.play(r2).with(r4);
        r5.setInterpolator(new AccelerateInterpolator());
        com.yy.base.ani.a.c(r5, r15, "");
        ObjectAnimator r6 = com.yy.base.ani.g.a(r15, View.SCALE_X, new float[]{1.2f, 1.0f, 1.0f, 1.0f});
        ObjectAnimator r7 = com.yy.base.ani.g.a(r15, View.SCALE_Y, new float[]{1.2f, 1.0f, 1.0f, 1.0f});
        r6.setDuration(400);
        r7.setDuration(400);
        AnimatorSet r8 = com.yy.base.ani.f.a();
        r8.play(r6).with(r7).after(r5);
        r8.setInterpolator(new AccelerateDecelerateInterpolator());
        com.yy.base.ani.a.c(r8, r15, "");
        if (r0 == null) goto L15;
        float r9 = r0.b() / G();
        float r10 = r0.a() / F();
        int r11 = 0;
        ObjectAnimator r12 = com.yy.base.ani.g.a(r15, View.SCALE_X, new float[]{1.0f, r9});
        ObjectAnimator r13 = com.yy.base.ani.g.a(r15, View.SCALE_Y, new float[]{1.0f, r10});
        int r14 = ((G() - r0.b()) / 2) + ((a1.f().j() - G()) / 2);
        int r17 = ((F() - r0.a()) / 2) + ((a1.f().i() - F()) / 2);
        int r18 = r0.c() - r14;
        int r1 = r0.d() - r17;
        ObjectAnimator r19 = com.yy.base.ani.g.a(r15, View.TRANSLATION_X, new float[]{0.0f, r18});
        ObjectAnimator r3 = com.yy.base.ani.g.a(r15, View.TRANSLATION_Y, new float[]{0.0f, r1});
        AnimatorSet r20 = com.yy.base.ani.f.a();
        r20.setDuration(1000);
        r20.play(r12).with(r13);
        com.yy.base.ani.a.c(r20, r15, "");
        r19.setDuration(1000);
        r3.setDuration(1000);
        AnimatorSet r21 = com.yy.base.ani.f.a();
        r21.play(r19).with(r3).with(r20).after(r8);
        this.g = r21;
        com.yy.base.ani.a.c(r21, r15, "");
        GiftPanelIconInfo r22 = r16.getIconInfo();
        if (r22 == null) goto L7;
        int r23 = r22.getShowTime();
    L8:
        long r24 = ((long) r23) * 1000;
        GiftPanelIconInfo r25 = r16.getIconInfo();
        if (r25 == null) goto L11;
        r11 = r25.getInterval();
    L11:
        long r26 = ((long) r11) * 1000;
        AnimatorSet r27 = this.g;
        if (r27 == null) goto L16;
        r27.addListener(new i(r15, this, r16, r24, r26));
        return;
    L16:
        return;
    L7:
        r23 = 0;
        goto L8
    }

    private final void N(GiftPanelIconMsgInfo r4) {
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(G(), F());
        r0.gravity = 17;
        RecycleImageView r1 = new RecycleImageView(this.a.getContext());
        r1.setVisibility(4);
        this.a.addView(r1, r0);
        M(r1, r4);
        GiftPanelIconInfo r5 = r4.getIconInfo();
        if (r5 == null) goto L5;
        String r6 = r5.getIcon();
    L6:
        com.yy.base.imageloader.g.T(r1, r6, -1, -1, new j(this, r1));
        return;
    L5:
        r6 = null;
        goto L6
    }

    private final void P(String r4) {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r0 == null) goto L12;
        EnterParam r1 = r0.v();
        boolean r2 = false;
        if (r1 != null) goto L7;
    L9:
        if (r2 == false) goto L13;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", r4));
        return;
    L13:
        return;
    L7:
        if (r1.entry != SourceEntry.SE_GAME_EXIT_POPUP_NEW_USER.getValue()) goto L9;
        r2 = true;
        goto L9
    }

    private final void Q(com.yy.hiyo.wallet.prop.gift.data.bean.c r5, String r6) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new k(r5, r6), 0, r0.a());
    }

    private final void R() {
        this.l = true;
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, -1);
        YYSvgaImageView r2 = new YYSvgaImageView(this.a.getContext());
        this.a.addView(r2, r1);
        r2.setLoops(1);
        r2.setCallback(new l(this));
        DyResLoader r3 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.wallet.a.f;
        Intrinsics.checkNotNullExpressionValue(r4, "gift_effect");
        r3.l(r2, r4, new m(), true);
        u.r(new com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.d(this), 5000);
    }

    private static final void S(NewComerGuidePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.l = false;
    }

    private final void T(GiftPanelIconInfo r11) {
        long r6 = ((long) r11.getShowTime()) * 1000;
        long r8 = ((long) r11.getInterval()) * 1000;
        this.c.getBehavior().m1(r11.getIcon(), r6, r8);
    }

    private static final void U(NewComerGuidePresenter r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ObjectAnimator r4 = r2.i;
        if (r4 == null) goto L5;
        r4.start();
    L5:
        d1.u("key_complete_send_gift_guide" + com.yy.appbase.account.b.n(), true);
        com.yy.hiyo.wallet.prop.gift.statis.a.x0(2);
        r2.P("gift_panel_show_click");
        r2.J().a();
    }

    public static /* synthetic */ void g(NewComerGuidePresenter r0, View r1) {
        U(r0, r1);
    }

    public static /* synthetic */ void h(NewComerGuidePresenter r0) {
        S(r0);
    }

    public static final /* synthetic */ s0 j(NewComerGuidePresenter r0) {
        return r0.o;
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.a k(NewComerGuidePresenter r0) {
        return r0.d;
    }

    public static final /* synthetic */ GiftHandlerParam l(NewComerGuidePresenter r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.prop.gift.data.bean.b m(NewComerGuidePresenter r0) {
        return r0.u;
    }

    public static final /* synthetic */ String n(NewComerGuidePresenter r0) {
        return r0.E();
    }

    public static final /* synthetic */ boolean o(NewComerGuidePresenter r0) {
        return r0.n;
    }

    public static final /* synthetic */ String p(NewComerGuidePresenter r0) {
        return r0.I();
    }

    public static final /* synthetic */ GiftPanelIconMsgInfo q(NewComerGuidePresenter r0) {
        return r0.t;
    }

    public static final /* synthetic */ ObjectAnimator r(NewComerGuidePresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ AnimatorSet s(NewComerGuidePresenter r0) {
        return r0.g;
    }

    public static final /* synthetic */ ObjectAnimator t(NewComerGuidePresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ void u(NewComerGuidePresenter r0, String r1) {
        r0.P(r1);
    }

    public static final /* synthetic */ void v(NewComerGuidePresenter r0, com.yy.hiyo.wallet.prop.gift.data.bean.b r1) {
        r0.u = r1;
    }

    public static final /* synthetic */ void w(NewComerGuidePresenter r0, boolean r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void x(NewComerGuidePresenter r0, boolean r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void y(NewComerGuidePresenter r0, GiftPanelIconMsgInfo r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void z(NewComerGuidePresenter r0, ObjectAnimator r1) {
        r0.k = r1;
    }

    @NotNull
    public final ViewGroup D() {
        return this.a;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.b
    public void I0(@NotNull com.yy.hiyo.wallet.prop.gift.data.bean.b r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        com.yy.base.logger.m.l("NewComerGuidePresenter", "showConsumeGuide:" + r5, new Object[0]);
        this.u = r5;
        d1.u("key_had_consume_guide_notify" + com.yy.appbase.account.b.n(), true);
        d1.u("key_complete_consume_guide" + com.yy.appbase.account.b.n(), false);
        GiftPanelIconInfo r0 = r5.getIconInfo();
        if (r0 == null) goto L5;
        T(r0);
    L5:
        Q(r5, E());
    }

    public boolean O() {
        boolean r0 = d1.g("key_had_consume_guide_notify" + com.yy.appbase.account.b.n(), false);
        boolean r2 = d1.g("key_complete_consume_guide" + com.yy.appbase.account.b.n(), false);
        if (r0 == false) goto L7;
        if (r2 == true) goto L8;
        return true;
    L8:
        return false;
    L7:
        return false;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.b
    public boolean a() {
        boolean r0 = d1.g("key_had_send_gift_guide_notify" + com.yy.appbase.account.b.n(), false);
        boolean r2 = d1.g("key_complete_send_gift_guide" + com.yy.appbase.account.b.n(), false);
        if (r0 == false) goto L7;
        if (r2 == true) goto L8;
        return true;
    L8:
        return false;
    L7:
        return false;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.b
    public void b() {
        if (O() == false) goto L11;
        com.yy.hiyo.wallet.prop.gift.data.bean.b r0 = this.u;
        if (r0 == null) goto L12;
        com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.a r1 = this.d;
        if (r1 == null) goto L9;
        r1.d(r0);
    L9:
        d1.u("key_complete_consume_guide" + com.yy.appbase.account.b.n(), true);
        com.yy.hiyo.wallet.prop.gift.statis.a.l();
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.b
    public void c() {
        if (H().getParent() != null) goto L5;
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, w0.d(310.0f));
        r0.gravity = 80;
        this.a.addView(H(), r0);
        H().setTranslationY(w0.d(310.0f));
        this.o.g.setOnClickListener(new com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.c(this));
    L5:
        YYConstraintLayout r1 = H();
        Intrinsics.checkNotNullExpressionValue(r1, "mPanel");
        L(r1);
        ObjectAnimator r2 = this.h;
        if (r2 == null) goto L8;
        r2.start();
    L8:
        com.yy.hiyo.wallet.prop.gift.statis.a.x0(1);
        P("first_gift_panel_show");
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.b
    public void d(@NotNull GiftPanelIconMsgInfo r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.yy.base.logger.m.l("NewComerGuidePresenter", "showObtainAnim:" + r4, new Object[0]);
        N(r4);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.b
    public boolean e() {
        return this.l;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.b
    public void f(@NotNull GiftPanelIconMsgInfo r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.yy.base.logger.m.l("NewComerGuidePresenter", "startSendGiftGuide:" + r4 + ", canProcess:" + C(), new Object[0]);
        if (C() == false) goto L6;
        this.t = r4;
        d1.u("key_had_send_gift_guide_notify" + com.yy.appbase.account.b.n(), true);
        d1.w("key_guide_gift_id" + com.yy.appbase.account.b.n(), r4.getGiftId());
        N(r4);
        Q(r4, I());
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.b
    public void i(int r4) {
        com.yy.base.logger.m.l("NewComerGuidePresenter", "showGiftGuidePanel, giftId=" + r4, new Object[0]);
        com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.i(r4);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.b
    public void onDestroy() {
        this.n = false;
        ObjectAnimator r0 = this.k;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        ObjectAnimator r1 = this.j;
        if (r1 == null) goto L9;
        r1.cancel();
        return;
    }
}
