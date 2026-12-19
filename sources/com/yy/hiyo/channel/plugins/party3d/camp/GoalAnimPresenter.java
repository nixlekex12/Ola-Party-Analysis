package com.yy.hiyo.channel.plugins.party3d.camp;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class GoalAnimPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {
    private com.yy.hiyo.channel.plugins.party3d.databinding.f h;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ GoalAnimPresenter a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.party3d.camp.GoalAnimPresenter$a$a, reason: collision with other inner class name */
        public static final class C1608a implements com.opensource.svgaplayer.e {
            final /* synthetic */ GoalAnimPresenter a;

            C1608a(GoalAnimPresenter r1) {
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
                com.yy.hiyo.channel.plugins.party3d.databinding.f r0 = GoalAnimPresenter.kf(this.a);
                if (r0 != null) goto L5;
                Intrinsics.x("binding");
                r0 = null;
            L5:
                YYConstraintLayout r1 = r0.b();
                Intrinsics.checkNotNullExpressionValue(r1, "binding.root");
                k.E(r1);
            }

            @Override // com.opensource.svgaplayer.e
            public void onPause() {
            }
        }

        public static final class b extends AnimatorListenerAdapter {
            final /* synthetic */ GoalAnimPresenter a;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.party3d.camp.GoalAnimPresenter$a$b$a, reason: collision with other inner class name */
            public static final class C1609a implements Animator.AnimatorListener {
                final /* synthetic */ GoalAnimPresenter a;

                C1609a(GoalAnimPresenter r1) {
                    this.a = r1;
                }

                public static /* synthetic */ void a(GoalAnimPresenter r0) {
                    b(r0);
                }

                private static final void b(GoalAnimPresenter r1) {
                    Intrinsics.checkNotNullParameter(r1, "this$0");
                    GoalAnimPresenter.lf(r1);
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(@NotNull Animator r2) {
                    Intrinsics.checkNotNullParameter(r2, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(@NotNull Animator r4) {
                    Intrinsics.checkNotNullParameter(r4, "animator");
                    m.l("GoalAnimPresenter_TAG", "onAnimationEnd 1", new Object[0]);
                    final GoalAnimPresenter r5 = this.a;
                    u.X(new h(r5), 1500);
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(@NotNull Animator r2) {
                    Intrinsics.checkNotNullParameter(r2, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(@NotNull Animator r2) {
                    Intrinsics.checkNotNullParameter(r2, "animator");
                }
            }

            b(GoalAnimPresenter r1) {
                this.a = r1;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator r6) {
                Intrinsics.checkNotNullParameter(r6, "animation");
                com.yy.hiyo.channel.plugins.party3d.databinding.f r7 = GoalAnimPresenter.kf(this.a);
                com.yy.hiyo.channel.plugins.party3d.databinding.f r0 = null;
                if (r7 != null) goto L5;
                Intrinsics.x("binding");
                r7 = null;
            L5:
                YYConstraintLayout r8 = r7.d;
                Intrinsics.checkNotNullExpressionValue(r8, "binding.playerView");
                k.Y(r8);
                AnimatorSet r9 = com.yy.base.ani.f.a();
                com.yy.hiyo.channel.plugins.party3d.databinding.f r2 = GoalAnimPresenter.kf(this.a);
                if (r2 != null) goto L8;
                Intrinsics.x("binding");
                r2 = null;
            L8:
                com.yy.base.ani.a.c(r9, r2.d, "");
                Animator[] r3 = new Animator[1];
                com.yy.hiyo.channel.plugins.party3d.databinding.f r4 = GoalAnimPresenter.kf(this.a);
                if (r4 != null) goto L11;
                Intrinsics.x("binding");
            L12:
                r3[0] = com.yy.base.ani.g.b(r0.d, "alpha", new float[]{0.0f, 1.0f});
                r9.playTogether(r3);
                r9.setDuration(300);
                r9.addListener(new C1609a(this.a));
                r9.start();
                return;
            L11:
                r0 = r4;
                goto L12
            }
        }

        a(GoalAnimPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            m.w("GoalAnimPresenter_TAG", "load svga exception", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r5) {
            Intrinsics.checkNotNullParameter(r5, "svgaVideoEntity");
            m.l("GoalAnimPresenter_TAG", "onLoaded", new Object[0]);
            com.yy.hiyo.channel.plugins.party3d.databinding.f r0 = GoalAnimPresenter.kf(this.a);
            com.yy.hiyo.channel.plugins.party3d.databinding.f r1 = null;
            if (r0 != null) goto L5;
            Intrinsics.x("binding");
            r0 = null;
        L5:
            YYConstraintLayout r2 = r0.b();
            Intrinsics.checkNotNullExpressionValue(r2, "binding.root");
            k.Y(r2);
            com.opensource.svgaplayer.h r3 = new com.opensource.svgaplayer.h(r5);
            com.yy.hiyo.channel.plugins.party3d.databinding.f r6 = GoalAnimPresenter.kf(this.a);
            if (r6 != null) goto L8;
            Intrinsics.x("binding");
            r6 = null;
        L8:
            r6.b.setImageDrawable(r3);
            com.yy.hiyo.channel.plugins.party3d.databinding.f r7 = GoalAnimPresenter.kf(this.a);
            if (r7 != null) goto L11;
            Intrinsics.x("binding");
            r7 = null;
        L11:
            r7.b.setCallback(new C1608a(this.a));
            com.yy.hiyo.channel.plugins.party3d.databinding.f r8 = GoalAnimPresenter.kf(this.a);
            if (r8 != null) goto L14;
            Intrinsics.x("binding");
            r8 = null;
        L14:
            r8.b.setAnimatorListener(new b(this.a));
            com.yy.hiyo.channel.plugins.party3d.databinding.f r9 = GoalAnimPresenter.kf(this.a);
            if (r9 != null) goto L17;
            Intrinsics.x("binding");
            r9 = null;
        L17:
            r9.b.setLoops(1);
            com.yy.hiyo.channel.plugins.party3d.databinding.f r10 = GoalAnimPresenter.kf(this.a);
            if (r10 != null) goto L20;
            Intrinsics.x("binding");
        L21:
            r1.b.A();
            return;
        L20:
            r1 = r10;
            goto L21
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ GoalAnimPresenter a;

        b(GoalAnimPresenter r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r5) {
            Intrinsics.checkNotNullParameter(r5, "animation");
            com.yy.hiyo.channel.plugins.party3d.databinding.f r6 = GoalAnimPresenter.kf(this.a);
            com.yy.hiyo.channel.plugins.party3d.databinding.f r1 = null;
            if (r6 != null) goto L5;
            Intrinsics.x("binding");
            r6 = null;
        L5:
            r6.d.animate().setListener(null);
            m.l("GoalAnimPresenter_TAG", "onAnimationEnd2", new Object[0]);
            com.yy.hiyo.channel.plugins.party3d.databinding.f r7 = GoalAnimPresenter.kf(this.a);
            if (r7 != null) goto L8;
            Intrinsics.x("binding");
        L9:
            YYConstraintLayout r8 = r1.d;
            Intrinsics.checkNotNullExpressionValue(r8, "binding.playerView");
            k.E(r8);
            return;
        L8:
            r1 = r7;
            goto L9
        }
    }

    public GoalAnimPresenter() {
    }

    public static /* synthetic */ void jf(GoalAnimPresenter r0) {
        qf(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.party3d.databinding.f kf(GoalAnimPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void lf(GoalAnimPresenter r0) {
        r0.pf();
    }

    private final void mf() {
        com.yy.hiyo.channel.plugins.party3d.databinding.f r0 = this.h;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        YYConstraintLayout r1 = r0.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.scoreView");
        k.E(r1);
    }

    private final void pf() {
        com.yy.hiyo.channel.plugins.party3d.databinding.f r0 = this.h;
        com.yy.hiyo.channel.plugins.party3d.databinding.f r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        r0.d.animate().alpha(0.0f).setDuration(300).setListener(new b(this)).start();
        com.yy.hiyo.channel.plugins.party3d.databinding.f r2 = this.h;
        if (r2 != null) goto L8;
        Intrinsics.x("binding");
        r2 = null;
    L8:
        YYConstraintLayout r3 = r2.f;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.scoreView");
        k.Y(r3);
        com.yy.hiyo.channel.plugins.party3d.databinding.f r4 = this.h;
        if (r4 != null) goto L11;
        Intrinsics.x("binding");
        r4 = null;
    L11:
        r4.f.setAlpha(0.0f);
        com.yy.hiyo.channel.plugins.party3d.databinding.f r5 = this.h;
        if (r5 != null) goto L14;
        Intrinsics.x("binding");
    L15:
        r1.f.animate().alpha(1.0f).setDuration(300).setStartDelay(200).start();
        u.X(new g(this), 1100);
        return;
    L14:
        r1 = r5;
        goto L15
    }

    private static final void qf(GoalAnimPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.plugins.party3d.databinding.f r2 = r1.h;
        if (r2 != null) goto L5;
        Intrinsics.x("binding");
        r2 = null;
    L5:
        com.yy.appbase.ui.utils.a.a(r2.f);
    }

    private final void sf(int r6, int r7, int r8, int r9) {
        com.yy.hiyo.channel.plugins.party3d.databinding.f r0 = this.h;
        com.yy.hiyo.channel.plugins.party3d.databinding.f r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        r0.i.setText(r6 + " : " + r7);
        if (r6 > r8) goto L17;
        if (r7 > r8) goto L17;
        com.yy.hiyo.channel.plugins.party3d.databinding.f r10 = this.h;
        if (r10 != null) goto L12;
        Intrinsics.x("binding");
        r10 = null;
    L12:
        r10.h.setText("");
        com.yy.hiyo.channel.plugins.party3d.databinding.f r11 = this.h;
        if (r11 != null) goto L15;
        Intrinsics.x("binding");
    L16:
        YYTextView r12 = r1.h;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.tvResetTip");
        r12.setVisibility(8);
        return;
    L15:
        r1 = r11;
    L17:
        com.yy.hiyo.channel.plugins.party3d.databinding.f r13 = this.h;
        if (r13 != null) goto L20;
        Intrinsics.x("binding");
        r13 = null;
    L20:
        r13.h.setText(x0.l(R.string.camp_reset_score_if_reached, new Object[]{String.valueOf(r9)}));
        com.yy.hiyo.channel.plugins.party3d.databinding.f r14 = this.h;
        if (r14 != null) goto L23;
        Intrinsics.x("binding");
    L24:
        YYTextView r15 = r1.h;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.tvResetTip");
        r15.setVisibility(0);
        return;
    L23:
        r1 = r14;
        goto L24
    }

    private final void tf(long r6, boolean r8) {
        UserInfoKS r7 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r6);
        Intrinsics.checkNotNullExpressionValue(r7, "serviceOf<IUserInfoService>().getUserInfo(uid)");
        String r9 = r7.avatar3d;
        com.yy.hiyo.channel.plugins.party3d.databinding.f r0 = null;
        if (r9 != null) goto L5;
        Boolean r1 = null;
    L11:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L13;
        r9 = r7.avatar;
    L13:
        com.yy.hiyo.channel.plugins.party3d.databinding.f r2 = this.h;
        if (r2 != null) goto L16;
        Intrinsics.x("binding");
        r2 = null;
    L16:
        com.yy.base.imageloader.g.D(r2.c, r9, 50, 50, R.drawable.icon_avatar_default_male);
        com.yy.hiyo.channel.plugins.party3d.databinding.f r10 = this.h;
        if (r10 != null) goto L19;
        Intrinsics.x("binding");
        r10 = null;
    L19:
        r10.g.setText(r7.nick);
        com.yy.hiyo.channel.plugins.party3d.databinding.f r11 = this.h;
        if (r8 == false) goto L31;
        if (r11 != null) goto L23;
        Intrinsics.x("binding");
        r11 = null;
    L23:
        r11.c.setBorderColor(i.e("#1d8dff"));
        com.yy.hiyo.channel.plugins.party3d.databinding.f r12 = this.h;
        if (r12 != null) goto L26;
        Intrinsics.x("binding");
        r12 = null;
    L26:
        r12.j.setText(x0.k(R.string.camp_blue_team_name));
        com.yy.hiyo.channel.plugins.party3d.databinding.f r13 = this.h;
        if (r13 != null) goto L29;
        Intrinsics.x("binding");
    L30:
        YYTextView r14 = r0.j;
        int r15 = R.drawable.bg_football_blue_label;
    L41:
        r14.setBackgroundResource(r15);
        return;
    L29:
        r0 = r13;
        goto L30
    L31:
        if (r11 != null) goto L33;
        Intrinsics.x("binding");
        r11 = null;
    L33:
        r11.c.setBorderColor(i.e("#d93150"));
        com.yy.hiyo.channel.plugins.party3d.databinding.f r16 = this.h;
        if (r16 != null) goto L36;
        Intrinsics.x("binding");
        r16 = null;
    L36:
        r16.j.setText(x0.k(R.string.camp_red_team_name));
        com.yy.hiyo.channel.plugins.party3d.databinding.f r17 = this.h;
        if (r17 != null) goto L39;
        Intrinsics.x("binding");
    L40:
        r14 = r0.j;
        r15 = R.drawable.bg_football_red_label;
        goto L41
    L39:
        r0 = r17;
        goto L40
    L5:
        if (r9.length() != 0) goto L7;
        boolean r3 = true;
    L8:
        r1 = Boolean.valueOf(r3);
        goto L11
    L7:
        r3 = false;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        DyResLoader r4 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.channel.plugins.party3d.a.f;
        Intrinsics.checkNotNullExpressionValue(r0, "camp_football_goal_anim");
        r4.c(r0, null);
    }

    public final void nf(boolean r6, long r7, int r9, int r10) {
        com.yy.hiyo.channel.plugins.party3d.databinding.f r0 = this.h;
        com.yy.hiyo.channel.plugins.party3d.databinding.f r1 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("binding");
        r0 = null;
    L6:
        if (r0.b.m() == false) goto L10;
        m.l("GoalAnimPresenter_TAG", "isAnimating return", new Object[0]);
        return;
    L10:
        if (getChannel().M2().J1().a().getShowFootballUI() == true) goto L13;
        m.l("GoalAnimPresenter_TAG", "showFootballUI == false, return", new Object[0]);
        return;
    L13:
        mf();
        tf(r7, r6);
        sf(r9, r10, getChannel().M2().J1().a().getTipScore(), getChannel().M2().J1().a().getMaxScore());
        DyResLoader r8 = DyResLoader.a;
        com.yy.hiyo.channel.plugins.party3d.databinding.f r11 = this.h;
        if (r11 != null) goto L16;
        Intrinsics.x("binding");
    L17:
        YYSvgaImageView r12 = r1.b;
        com.yy.hiyo.dyres.inner.d r13 = com.yy.hiyo.channel.plugins.party3d.a.f;
        Intrinsics.checkNotNullExpressionValue(r13, "camp_football_goal_anim");
        r8.k(r12, r13, new a(this));
        return;
    L16:
        r1 = r11;
        goto L17
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public final void rf() {
        com.yy.hiyo.channel.plugins.party3d.databinding.f r0 = this.h;
        com.yy.hiyo.channel.plugins.party3d.databinding.f r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        YYConstraintLayout r2 = r0.b();
        Intrinsics.checkNotNullExpressionValue(r2, "binding.root");
        k.E(r2);
        com.yy.hiyo.channel.plugins.party3d.databinding.f r3 = this.h;
        if (r3 != null) goto L8;
        Intrinsics.x("binding");
    L9:
        r1.b.I();
        return;
    L8:
        r1 = r3;
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r7) {
        Intrinsics.checkNotNullParameter(r7, "container");
        Context r1 = r7.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "container.context");
        ViewParent r2 = r7.getParent();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup r3 = (ViewGroup) r2;
        LayoutInflater r4 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.party3d.databinding.f r0 = com.yy.hiyo.channel.plugins.party3d.databinding.f.c(r4, r3, false);     // Catch: Exception -> L5
    L7:
        this.h = r0;
        com.yy.hiyo.channel.plugins.party3d.databinding.f r5 = null;
        if (r0 != null) goto L10;
        Intrinsics.x("binding");
        r0 = null;
    L10:
        YYTextView r6 = r0.i;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.tvScore");
        k.H(r6);
        YYPlaceHolderView r8 = (YYPlaceHolderView) r7;
        com.yy.hiyo.channel.plugins.party3d.databinding.f r9 = this.h;
        if (r9 != null) goto L13;
        Intrinsics.x("binding");
    L14:
        YYConstraintLayout r10 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r10, "binding.root");
        r8.c(r10);
        return;
    L13:
        r5 = r9;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r11 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r0 = com.yy.hiyo.channel.plugins.party3d.databinding.f.c(r11, r3, false);
        goto L7
    }
}
