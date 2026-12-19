package com.yy.hiyo.channel.plugins.pickme.ui.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.hiyo.hgimage.HgImageLoader;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.alphaplayer.CommonEffectsPlayer;
import com.yy.hiyo.channel.plugins.pickme.databinding.h;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PickMeMatchEffectView extends YYConstraintLayout {

    @NotNull
    private final h d;

    @Nullable
    private com.yy.hiyo.channel.plugins.pickme.ui.callback.e f;

    @Nullable
    private AnimatorSet g;
    private boolean h;

    public static final class a implements com.yy.hiyo.channel.base.alphaplayer.c {
        final /* synthetic */ PickMeMatchEffectView a;
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.ui.view.b b;

        a(PickMeMatchEffectView r1, com.yy.hiyo.channel.plugins.pickme.ui.view.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.alphaplayer.c
        public void e(int r3, int r4) {
            m.d("PickMeMatchEffectView", "playEffectBackground onPlayerError", new Object[0]);
            PickMeMatchEffectView.s3(this.a, false);
        }

        @Override // com.yy.hiyo.channel.base.alphaplayer.c
        public void f(int r1, int r2, int r3) {
            if (this.a.isAttachToWindow() == true) goto L5;
            m.d("PickMeMatchEffectView", "playEffectBackground isAttachToWindow false", new Object[0]);
            return;
        L5:
            PickMeMatchEffectView.w3(this.a, this.b);
        }

        @Override // com.yy.hiyo.channel.base.alphaplayer.c
        public void onPlayComplete() {
            PickMeMatchEffectView.s3(this.a, true);
        }
    }

    public static final class b extends com.yy.appbase.callback.f {
        final /* synthetic */ PickMeMatchEffectView a;

        b(PickMeMatchEffectView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            YYConstraintLayout r3 = PickMeMatchEffectView.t3(this.a).j;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.matchEffectCharmInfoView");
            k.Y(r3);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.channel.base.alphaplayer.c {
        final /* synthetic */ PickMeMatchEffectView a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ PickMeMatchEffectView a;

            public a(PickMeMatchEffectView r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.isAttachToWindow() == false) goto L5;
                PickMeMatchEffectView.v3(this.a);
                PickMeMatchEffectView.y3(this.a);
                return;
            L5:
                m.d("PickMeMatchEffectView", "playHeartEffect isAttachToWindow false", new Object[0]);
            }
        }

        c(PickMeMatchEffectView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(PickMeMatchEffectView r0) {
            b(r0);
        }

        private static final void b(PickMeMatchEffectView r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            if (PickMeMatchEffectView.u3(r1) == true) goto L5;
            return;
        L5:
            if (r1.isAttachToWindow() == false) goto L9;
            PickMeMatchEffectView.s3(r1, true);
            return;
        }

        @Override // com.yy.hiyo.channel.base.alphaplayer.c
        public void e(int r2, int r3) {
            m.d("PickMeMatchEffectView", "playHeartEffect onPlayerError", new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.alphaplayer.c
        public void f(int r2, int r3, int r4) {
            if (this.a.isAttachToWindow() == false) goto L5;
            u.X(new a(this.a), 1000);
            return;
        L5:
            m.d("PickMeMatchEffectView", "playHeartEffect isAttachToWindow false", new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.alphaplayer.c
        public void onPlayComplete() {
            final PickMeMatchEffectView r0 = this.a;
            u.V(500, new d(r0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public PickMeMatchEffectView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this(r3, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public PickMeMatchEffectView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        h r7 = h.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Vie…fectAnimBinding::inflate)");
        this.d = r7;
        String r8 = ResPersistUtils.h(ResPersistUtils.Dir.SUB_MODE_SCENE_VIDEO);
        CommonEffectsPlayer r0 = r7.b;
        Intrinsics.checkNotNullExpressionValue(r8, "dir");
        r0.setExtCacheDir(r8);
        r7.i.setExtCacheDir(r8);
        M3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = h.b(r9, this);
        goto L7
    }

    public /* synthetic */ PickMeMatchEffectView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final String B3(String r4) {
        if (r.e(r4) == false) goto L7;
        return "";
    L7:
        if (r4.length() <= 7) goto L10;
        StringBuilder r0 = new StringBuilder();
        String r5 = r4.substring(0, 7);
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String…ing(startIndex, endIndex)");
        r0.append(r5);
        r0.append("...");
        return r0.toString();
    L10:
        return r4;
    }

    private final void C3(boolean r4) {
        this.h = false;
        z3();
        com.yy.hiyo.channel.plugins.pickme.ui.callback.e r1 = this.f;
        if (r1 == null) goto L5;
        r1.a(r4);
    L5:
        m.d("PickMeMatchEffectView", "doCallback " + r4, new Object[0]);
    }

    private static final void D3(PickMeMatchEffectView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.C3(false);
    }

    private final void H3(com.yy.hiyo.channel.plugins.pickme.ui.view.b r3) {
        this.d.b.setOnVideoStateListener(new a(this, r3));
        this.d.b.wc(r3.a().f(), false);
    }

    private final void J3() {
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.d.j, "alpha", new float[]{0.0f, 1.0f});
        r0.setDuration(1000);
        r0.addListener(new b(this));
        r0.start();
    }

    private final void K3(com.yy.hiyo.channel.plugins.pickme.ui.view.b r3) {
        this.d.i.setOnVideoStateListener(new c(this));
        this.d.i.wc(r3.b().f(), false);
    }

    private final void L3() {
        AnimatorSet r0 = this.g;
        if (r0 == null) goto L5;
        r0.end();
    L5:
        YYImageView r1 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.matchEffectCenterHeadBgIv");
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, r1, "");
        ObjectAnimator r3 = com.yy.base.ani.g.b(r1, "scaleX", new float[]{1.0f, 1.2f, 1.0f});
        r3.setRepeatCount(-1);
        ObjectAnimator r4 = com.yy.base.ani.g.b(r1, "scaleY", new float[]{1.0f, 1.2f, 1.0f});
        r4.setRepeatCount(-1);
        r2.playTogether(new Animator[]{r3, r4});
        r2.setDuration(200);
        r2.setInterpolator(new androidx.interpolator.view.animation.a());
        r2.start();
        com.yy.base.ani.a.c(r2, r1, "ScaleInLeftAnimator");
        this.g = r2;
    }

    private final void M3() {
        float r0 = a1.f().m();
        float r1 = 0.8888889f * r0;
        float r2 = (0.11111111f * r0) / 2;
        CommonEffectsPlayer r3 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.matchEffectCenterVideoView");
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        if (r4 == null) goto L34;
        ConstraintLayout.LayoutParams r5 = (ConstraintLayout.LayoutParams) r4;
        int r6 = (int) r1;
        ((ViewGroup.MarginLayoutParams) r5).width = r6;
        ((ViewGroup.MarginLayoutParams) r5).height = r6;
        r3.setLayoutParams(r5);
        float r7 = 0.16666667f * r0;
        float r8 = (0.31666666f * r0) - r2;
        float r9 = (0.041666668f * r0) - 1;
        if (this.d.k.getLayoutParams() == null) goto L12;
        CircleImageView r10 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.matchEffectLeftAvatar");
        ViewGroup.LayoutParams r11 = r10.getLayoutParams();
        if (r11 == null) goto L10;
        ConstraintLayout.LayoutParams r12 = (ConstraintLayout.LayoutParams) r11;
        int r13 = (int) r7;
        ((ViewGroup.MarginLayoutParams) r12).width = r13;
        ((ViewGroup.MarginLayoutParams) r12).height = r13;
        r12.setMarginEnd((int) r9);
        ((ViewGroup.MarginLayoutParams) r12).topMargin = (int) r8;
        r10.setLayoutParams(r12);
        goto L12
    L10:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L12:
        if (this.d.o.getLayoutParams() == null) goto L18;
        CircleImageView r14 = this.d.o;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.matchEffectRightAvatar");
        ViewGroup.LayoutParams r15 = r14.getLayoutParams();
        if (r15 == null) goto L17;
        ConstraintLayout.LayoutParams r16 = (ConstraintLayout.LayoutParams) r15;
        int r17 = (int) r7;
        ((ViewGroup.MarginLayoutParams) r16).width = r17;
        ((ViewGroup.MarginLayoutParams) r16).height = r17;
        r16.setMarginStart((int) r9);
        ((ViewGroup.MarginLayoutParams) r16).topMargin = (int) r8;
        r14.setLayoutParams(r16);
        goto L18
    L17:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L18:
        float r18 = 0.14722222f * r0;
        float r19 = r0 * 0.12638889f;
        ViewGroup.LayoutParams r20 = this.d.g.getLayoutParams();
        if (r20 == null) goto L25;
        YYImageView r21 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r21, "binding.matchEffectCenterHeadIv");
        ViewGroup.LayoutParams r22 = r21.getLayoutParams();
        if (r22 == null) goto L24;
        r20.width = (int) r18;
        r20.height = (int) r19;
        r21.setLayoutParams(r22);
        goto L25
    L24:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    L25:
        ViewGroup.LayoutParams r23 = this.d.f.getLayoutParams();
        if (r23 == null) goto L32;
        YYImageView r24 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r24, "binding.matchEffectCenterHeadBgIv");
        ViewGroup.LayoutParams r25 = r24.getLayoutParams();
        if (r25 == null) goto L31;
        r23.width = (int) r18;
        r23.height = (int) r19;
        r24.setLayoutParams(r25);
        return;
    L31:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    L32:
        return;
    L34:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    public static /* synthetic */ void r3(PickMeMatchEffectView r0) {
        D3(r0);
    }

    public static final /* synthetic */ void s3(PickMeMatchEffectView r0, boolean r1) {
        r0.C3(r1);
    }

    private final void setCharmInfo(com.yy.hiyo.channel.plugins.pickme.bean.b r12) {
        UserInfoKS r0 = r12.e();
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.avatar;
    L6:
        String r3 = "";
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        UserInfoKS r4 = r12.e();
        if (r4 == null) goto L13;
        String r5 = r4.nick;
        if (r5 == null) goto L13;
    L14:
        String r6 = B3(r5);
        int r7 = r12.c();
        UserInfoKS r8 = r12.i();
        if (r8 == null) goto L17;
        r1 = r8.avatar;
    L17:
        if (r1 != null) goto L19;
        r1 = "";
    L19:
        UserInfoKS r9 = r12.i();
        if (r9 == null) goto L25;
        String r10 = r9.nick;
        if (r10 == null) goto L25;
        r3 = r10;
    L25:
        String r11 = B3(r3);
        int r13 = r12.g();
        String r14 = p1.t(r12.a(), 1);
        CircleImageView r15 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.matchEffectLeftAvatar");
        float r16 = 60;
        HgImageLoader.t(r15).l(r2).y(w0.d(r16), w0.d(r16)).m();
        this.d.n.setText(r6);
        YYTextView r17 = this.d.l;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.matchEffectLeftIndexTv");
        if (r7 <= 0) goto L28;
        k.Y(r17);
        this.d.l.setText(String.valueOf(r7));
    L29:
        CircleImageView r18 = this.d.o;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.matchEffectRightAvatar");
        HgImageLoader.t(r18).l(r1).y(w0.d(r16), w0.d(r16)).m();
        this.d.r.setText(r11);
        YYTextView r19 = this.d.p;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.matchEffectRightIndexTv");
        if (r13 <= 0) goto L32;
        k.Y(r19);
        this.d.p.setText(String.valueOf(r13));
    L33:
        this.d.d.setText(r14);
        this.d.m.setBackgroundResource(r12.b().e());
        this.d.q.setBackgroundResource(r12.b().e());
        this.d.g.setImageResource(r12.b().c());
        this.d.f.setImageResource(r12.b().d());
        return;
    L32:
        k.E(r19);
        goto L33
    L28:
        k.E(r17);
    L13:
        r5 = "";
        goto L14
    L5:
        r2 = null;
        goto L6
    }

    public static final /* synthetic */ h t3(PickMeMatchEffectView r0) {
        return r0.d;
    }

    public static final /* synthetic */ boolean u3(PickMeMatchEffectView r0) {
        return r0.h;
    }

    public static final /* synthetic */ void v3(PickMeMatchEffectView r0) {
        r0.J3();
    }

    public static final /* synthetic */ void w3(PickMeMatchEffectView r0, com.yy.hiyo.channel.plugins.pickme.ui.view.b r1) {
        r0.K3(r1);
    }

    public static final /* synthetic */ void y3(PickMeMatchEffectView r0) {
        r0.L3();
    }

    private final void z3() {
        this.d.b.destroy();
        this.d.i.destroy();
        AnimatorSet r0 = this.g;
        if (r0 == null) goto L5;
        r0.end();
    L5:
        this.g = null;
        this.d.j.clearAnimation();
        this.d.f.clearAnimation();
    }

    public final void N3(@Nullable com.yy.hiyo.channel.plugins.pickme.bean.b r4) {
        this.h = true;
        if (r4 != null) goto L5;
    L9:
        m.d("PickMeMatchEffectView", "startMatchEffect config error!", new Object[0]);
        C3(false);
        return;
    L5:
        if (r4.b() == null) goto L9;
        YYConstraintLayout r0 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.matchEffectCharmInfoView");
        k.E(r0);
        com.yy.hiyo.channel.plugins.pickme.ui.view.b r1 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r1, "matchUserInfo.effectConfig");
        H3(r1);
        setCharmInfo(r4);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.h == false) goto L6;
        u.W(new com.yy.hiyo.channel.plugins.pickme.ui.view.c(this));
        return;
    }

    public final void setPlayMatchEffectEnd(@NotNull com.yy.hiyo.channel.plugins.pickme.ui.callback.e r2) {
        Intrinsics.checkNotNullParameter(r2, "playMatchEffectEnd");
        this.f = r2;
    }
}
