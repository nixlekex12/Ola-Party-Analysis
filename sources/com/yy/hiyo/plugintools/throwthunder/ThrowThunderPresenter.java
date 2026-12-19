package com.yy.hiyo.plugintools.throwthunder;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.abtest.i;
import com.yy.appbase.callback.f;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.e0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.topact.PlayToolsTopPresenter;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.plugintools.AbsPlayToolsPresenter;
import com.yy.hiyo.plugintools.PlayToolsManager;
import com.yy.hiyo.plugintools.budredhead.ui.CountDownAnimView;
import com.yy.hiyo.plugintools.budredhead.ui.s;
import com.yy.hiyo.plugintools.budredhead.ui.w;
import com.yy.hiyo.plugintools.common.data.SeatIndexHolderData;
import com.yy.hiyo.plugintools.throwthunder.data.ThrowThunderData;
import com.yy.hiyo.plugintools.throwthunder.data.ThunderGameStatus;
import com.yy.hiyo.plugintools.throwthunder.ui.ThrowThunderResultDialog;
import com.yy.hiyo.plugintools.throwthunder.ui.ThrowThunderSeatAnimView;
import com.yy.hiyo.proto.RoomPluginType;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.extensions.k;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.throwthunder.ThunderMsg;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ThrowThunderPresenter extends AbsPlayToolsPresenter {

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @Nullable
    private h j;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private com.yy.hiyo.plugintools.budredhead.callback.d k;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private YYSvgaImageView l;

    @NotNull
    private final j m;
    private boolean n;
    private boolean o;

    @NotNull
    private final b p;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ThunderGameStatus.values().length];
            r0[ThunderGameStatus.READY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[ThunderGameStatus.PLAYING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[ThunderGameStatus.SHOW_RESULT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[ThunderGameStatus.OVER.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ ThrowThunderPresenter a;

        b(ThrowThunderPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void JI(boolean r1, @Nullable ChannelDetailInfo r2, @Nullable x r3) {
            if (r1 == true) goto L4;
            return;
        L4:
            if (ThrowThunderPresenter.uf(this.a) == true) goto L8;
            com.yy.hiyo.plugintools.throwthunder.service.b r4 = ThrowThunderPresenter.tf(this.a);
            Intrinsics.checkNotNullExpressionValue(r4, "mService");
            com.yy.hiyo.plugintools.throwthunder.service.a.C2245a.b(r4, null, 1, null);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
            com.yy.hiyo.channel.base.service.plugin.b.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void n9(String r1, boolean r2) {
            com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
            com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
        }
    }

    public static final class c implements com.yy.appbase.ui.dialog.x {
        final /* synthetic */ ThrowThunderPresenter a;

        c(ThrowThunderPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            m.l("ThrowThunderPresenter", "showConfirmDialog confirm", new Object[0]);
            ((ThrowThunderPanelPresenter) this.a.getPresenter(ThrowThunderPanelPresenter.class)).sf("0");
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            m.l("ThrowThunderPresenter", "showConfirmDialog cancel", new Object[0]);
        }
    }

    public static final class d implements s.b {
        final /* synthetic */ ThrowThunderPresenter a;

        d(ThrowThunderPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.plugintools.budredhead.ui.s.b
        public void a() {
            h r0 = ThrowThunderPresenter.sf(this.a);
            if (r0 == null) goto L6;
            r0.a();
        L6:
            if (this.a.getChannel().t3().O(com.yy.appbase.account.b.n()) == false) goto L8;
            ((ThrowThunderPanelPresenter) this.a.getPresenter(ThrowThunderPanelPresenter.class)).sf("1");
            return;
        L8:
            m.l("ThrowThunderPresenter", "showGuideDialog no master!", new Object[0]);
        }

        @Override // com.yy.hiyo.plugintools.budredhead.ui.s.b
        public void c() {
            h r0 = ThrowThunderPresenter.sf(this.a);
            if (r0 == null) goto L6;
            r0.a();
            return;
        }
    }

    public static final class e extends f {
        final /* synthetic */ View a;
        final /* synthetic */ Function1<View, Unit> b;
        final /* synthetic */ View c;
        final /* synthetic */ ThrowThunderPresenter d;

        /* JADX WARN: Multi-variable type inference failed */
        e(View r1, Function1<? super View, Unit> r2, View r3, ThrowThunderPresenter r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2, r3);
            Function1<View, Unit> r4 = this.b;
            if (r4 == null) goto L5;
            r4.invoke(this.c);
        L5:
            ThrowThunderPresenter.vf(this.d);
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationStart(r2);
            k.E(this.a);
        }
    }

    public ThrowThunderPresenter() {
        this.h = kotlin.k.b(new ThrowThunderPresenter$mService$2(this));
        this.i = kotlin.k.b(new ThrowThunderPresenter$mBinder$2(this));
        this.m = kotlin.k.b(new ThrowThunderPresenter$countDownAnimView$2(this));
        this.p = new b(this);
    }

    private final CountDownAnimView Af() {
        return (CountDownAnimView) this.m.getValue();
    }

    private final h Bf() {
        if (this.j != null) goto L5;
        this.j = new h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    L5:
        h r0 = this.j;
        Intrinsics.e(r0);
        return r0;
    }

    private final com.yy.base.event.kvo.helper.a Cf() {
        return (com.yy.base.event.kvo.helper.a) this.i.getValue();
    }

    private final com.yy.hiyo.plugintools.throwthunder.service.b Df() {
        return (com.yy.hiyo.plugintools.throwthunder.service.b) this.h.getValue();
    }

    private final com.yy.hiyo.plugintools.budredhead.callback.d Ef(View.OnClickListener r8) {
        if (If() == false) goto L5;
        FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        w r0 = new w(r2, r8);
        r0.r3(0, com.yy.hiyo.plugintools.a.r);
        r0.setBgRes(R.drawable.icon_throw_thunder_bar_bg_new);
        return r0;
    L5:
        FragmentActivity r3 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "mvpContext.context");
        return new com.yy.hiyo.plugintools.throwthunder.ui.d(r3, r8, null, 4, null);
    }

    private final int Ff(long r5) {
        if (r5 > 0) goto L5;
        m.l("ThrowThunderPresenter", "startSeatAnim error return punishmentUid: " + r5, new Object[0]);
        return -1;
    L5:
        int r6 = getChannel().T2().Eb(r5);
        if (Df().a().getGameMics().contains(Long.valueOf(r6)) == true) goto L8;
        return -1;
    L8:
        if (B() != 22) goto L17;
        if (r6 >= 9) goto L22;
        if (getChannel().T2().qf() != 6) goto L21;
        return r6 + 1;
    L21:
        return r6 + 2;
    L22:
        return r6 - 8;
    L17:
        return r6;
    }

    private final void Gf() {
        this.k = Ef(new com.yy.hiyo.plugintools.throwthunder.b(this));
    }

    private static final void Hf(ThrowThunderPresenter r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((ThrowThunderPanelPresenter) ((com.yy.hiyo.channel.cbase.context.c) r1.getMvpContext()).getPresenter(ThrowThunderPanelPresenter.class)).tf();
        com.yy.hiyo.plugintools.throwthunder.d.a.g(r1.getChannel().t3().S1());
    }

    private final boolean If() {
        ABConfig<i> r0 = com.yy.appbase.abtest.newab.d.s0;
        if (r0.matchB() == false) goto L5;
    L8:
        return true;
    L5:
        if (r0.matchC() == true) goto L8;
        return false;
    }

    private final void Jf() {
        YYSvgaImageView r0 = this.l;
        if (r0 != null) goto L5;
    L15:
        this.l = null;
        return;
    L5:
        if (r0.getParent() == null) goto L15;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L15;
        throw e;
    }

    private final void Kf() {
        e0 r0 = new e0();
        String r1 = x0.k(R.string.tips_budredhead_clean);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_budredhead_clean)");
        r0.q(r1);
        String r2 = x0.k(R.string.dialog_ok);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.dialog_ok)");
        r0.s(r2);
        String r3 = x0.k(R.string.dialog_btn_no);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.dialog_btn_no)");
        r0.o(r3);
        r0.n(new c(this));
        Bf().x(r0);
    }

    private final void Lf() {
        View r0 = ((BottomPresenter) getPresenter(BottomPresenter.class)).ng();
        if (r0 != null) goto L5;
        return;
    L5:
        ThunderMsg r1 = Df().a().getThunderUser();
        if (r1 == null) goto L8;
        Long r2 = r1.diff;
    L10:
        if (r2 != null) goto L12;
        long r4 = 0;
    L14:
        if (r4 > 0) goto L17;
        m.d("ThrowThunderPresenter", "showGiftButtonGuideBubble return! diff=" + r4, new Object[0]);
        return;
    L17:
        String r3 = x0.l(R.string.throw_thunder_send_gift_bubble, new Object[]{Long.valueOf(r4)});
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.throw…r_send_gift_bubble, diff)");
        Pair<View, BubbleTextView> r5 = zf(r3);
        com.yy.weight.bubble.g r6 = new com.yy.weight.bubble.g(r5.getFirst(), r5.getSecond());
        r6.m(true);
        r6.k(4000);
        r6.r(r0, BubbleStyle.ArrowDirection.Down, CommonExtensionsKt.d(1).intValue());
        com.yy.hiyo.plugintools.throwthunder.d.a.l();
        return;
    L12:
        r4 = r2.longValue();
        goto L14
    L8:
        r2 = null;
        goto L10
    }

    private final void Mf() {
        d r1 = new d(this);
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.plugintools.a.o;
        Intrinsics.checkNotNullExpressionValue(r2, "icon_throw_thunder_top");
        String r3 = x0.k(R.string.throw_thunder_dialog_intro_title);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.throw…under_dialog_intro_title)");
        String r4 = x0.k(R.string.throw_thunder_dialog_recommend_content);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.throw…dialog_recommend_content)");
        s r0 = new s(r1, r2, r3, r4);
        Bf().x(r0);
    }

    private final void Nf(View r4) {
        String r0 = x0.k(R.string.throw_thunder_intro_bubble);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.throw_thunder_intro_bubble)");
        Pair<View, BubbleTextView> r1 = zf(r0);
        com.yy.weight.bubble.g r2 = new com.yy.weight.bubble.g(r1.getFirst(), r1.getSecond());
        r2.m(true);
        r2.k(4000);
        r2.setOnDismissListener(new com.yy.hiyo.plugintools.throwthunder.a(this));
        r2.r(r4, BubbleStyle.ArrowDirection.Down, 0);
        com.yy.hiyo.plugintools.throwthunder.d.a.m();
    }

    private static final void Of(ThrowThunderPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Lf();
    }

    private final void Pf(UserInfo r4, boolean r5) {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (hf() == true) goto L9;
        m.l("ThrowThunderPresenter", "room min return", new Object[0]);
        return;
    L9:
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        ThrowThunderResultDialog r6 = new ThrowThunderResultDialog.a(r1).n(r4, Df().a().isStandUp(), r5).l();
        Bf().x(r6);
        Long r7 = r4.uid;
        long r0 = com.yy.appbase.account.b.n();
        if (r7 != null) goto L13;
    L15:
        com.yy.hiyo.plugintools.throwthunder.d.a.o(Df().a().isStandUp());
    L16:
        u.X(new com.yy.hiyo.plugintools.throwthunder.c(this), 4000);
        return;
    L13:
        if (r7.longValue() != r0) goto L15;
        com.yy.hiyo.plugintools.throwthunder.d.a.n(Df().a().isStandUp());
        goto L16
    }

    private static final void Qf(ThrowThunderPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Bf().a();
    }

    private final void Rf(ThrowThunderSeatAnimView r7, final ThrowThunderSeatAnimView r8, boolean r9, final Function1<? super ThrowThunderSeatAnimView, Unit> r10) {
        if (r7 != null) goto L4;
    L9:
        r10.invoke(r8);
        return;
    L4:
        if (Intrinsics.c(r7, r8) == true) goto L9;
        if (r9 == false) goto L9;
        int[] r1 = new int[2];
        r7.getThunderLogo().getLocationInWindow(r1);
        int[] r2 = new int[2];
        r8.getThunderLogo().getLocationInWindow(r2);
        Sf(r1, r2, r7, r8, new ThrowThunderPresenter$startPunishmentIconAnim$1(r10, r8));
    }

    private final void Sf(int[] r7, int[] r8, View r9, View r10, Function1<? super View, Unit> r11) {
        View r0 = bf().o();
        if ((r0 instanceof ViewGroup) == false) goto L5;
        ViewGroup r1 = (ViewGroup) r0;
    L6:
        if (r1 != null) goto L8;
    L41:
        if (r11 == null) goto L46;
        r11.invoke(r10);
        return;
    L46:
        return;
    L8:
        if (r1.isAttachedToWindow() == false) goto L41;
        YYSvgaImageView r2 = this.l;
        if (r2 != null) goto L41;
        if (r2 != null) goto L14;
    L24:
        this.l = new YYSvgaImageView(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        int r3 = CommonExtensionsKt.d(Double.valueOf(37.5d)).intValue();
        r1.addView(this.l, r3, r3);
        DyResLoader r4 = DyResLoader.a;
        YYSvgaImageView r5 = this.l;
        com.yy.hiyo.dyres.inner.d r6 = com.yy.hiyo.plugintools.a.r;
        Intrinsics.checkNotNullExpressionValue(r6, "throw_thunder_anim_normal");
        r4.m(r5, r6, true);
        YYSvgaImageView r12 = this.l;
        Intrinsics.e(r12);
        if ((r12.getLayoutParams() instanceof ConstraintLayout.LayoutParams) == true) goto L31;
        m.d("ThrowThunderPresenter", "startPunishmentAnim error!", new Object[0]);
        if (r11 == null) goto L29;
        r11.invoke(r10);
    L29:
        Jf();
        return;
    L31:
        YYSvgaImageView r13 = this.l;
        Intrinsics.e(r13);
        ViewGroup.LayoutParams r14 = r13.getLayoutParams();
        if (r14 == null) goto L40;
        ConstraintLayout.LayoutParams r15 = (ConstraintLayout.LayoutParams) r14;
        if (com.yy.base.utils.e0.i() == false) goto L36;
        r15.setMarginEnd(r7[0]);
        r15.s = 0;
    L37:
        ((ViewGroup.MarginLayoutParams) r15).topMargin = r7[1];
        r15.h = 0;
        r13.setLayoutParams(r15);
        int r16 = r8[0] - r7[0];
        int r17 = r8[1] - r7[1];
        ObjectAnimator r18 = com.yy.base.ani.g.b(this.l, "translationX", new float[]{r16});
        r18.setDuration(500);
        ObjectAnimator r19 = com.yy.base.ani.g.b(this.l, "translationY", new float[]{r17});
        r19.setDuration(500);
        ObjectAnimator r20 = com.yy.base.ani.g.b(this.l, "rotation", new float[]{0.0f, 360.0f});
        r20.setDuration(500);
        AnimatorSet r21 = com.yy.base.ani.f.a();
        r21.play(r20).with(r18).with(r19);
        r21.addListener(new e(r9, r11, r10, this));
        r21.start();
        return;
    L36:
        r15.setMarginStart(r7[0]);
        r15.q = 0;
        goto L37
    L40:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L14:
        if (r2.getParent() == null) goto L24;
        if ((r2.getParent() instanceof ViewGroup) == false) goto L24;
        ViewParent r22 = r2.getParent();     // Catch: Exception -> L19
        Intrinsics.f(r22, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L19
        ((ViewGroup) r22).removeView(r2);     // Catch: Exception -> L19
    L19:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L24;
        throw e;
    L5:
        r1 = null;
        goto L6
    }

    private final void Tf() {
        ViewParent r2 = null;
        if (Df().a().isGaming() == false) goto L10;
        com.yy.hiyo.plugintools.budredhead.callback.d r1 = this.k;
        if (r1 == null) goto L7;
        ViewParent r3 = r1.getParent();
    L8:
        if (r3 != null) goto L10;
        Gf();
        PlayToolsTopPresenter r4 = (PlayToolsTopPresenter) getPresenter(PlayToolsTopPresenter.class);
        com.yy.hiyo.plugintools.budredhead.callback.d r5 = this.k;
        Intrinsics.e(r5);
        r4.jf(r5);
        goto L10
    L7:
        r3 = null;
    L10:
        int r6 = a.a[Df().a().getStatus().ordinal()];
        if (r6 != 1) goto L13;
        com.yy.hiyo.plugintools.budredhead.callback.d r0 = this.k;
        if (r0 == null) goto L39;
        String r7 = x0.k(R.string.tips_throw_thunder_paying);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.tips_throw_thunder_paying)");
        r0.setData(r7);
    L39:
        CountDownAnimView r8 = Af();
        String r9 = x0.k(R.string.throw_thunder_tips_already_start);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.throw…under_tips_already_start)");
        RelativeLayout r10 = ef().getExtLayer();
        Intrinsics.checkNotNullExpressionValue(r10, "window.extLayer");
        r8.w3(r9, R.drawable.icon_throw_thunder_logo, r10, Df().a().getReadyInterval());
        return;
    L13:
        if (r6 != 2) goto L15;
        com.yy.hiyo.plugintools.budredhead.callback.d r11 = this.k;
        if (r11 == null) goto L35;
        String r12 = x0.k(R.string.tips_throw_thunder_paying);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.tips_throw_thunder_paying)");
        r11.setData(r12);
    L35:
        com.yy.hiyo.plugintools.throwthunder.d.a.q(getChannel().t3().S1());
        return;
    L15:
        if (r6 == 3) goto L26;
        if (r6 == 4) goto L19;
        m.l("ThrowThunderPresenter", "updateProgress skip status:" + Df().a().getStatus(), new Object[0]);
        return;
    L19:
        com.yy.hiyo.plugintools.budredhead.callback.d r13 = this.k;
        if (r13 == null) goto L22;
        r2 = r13.getParent();
    L22:
        if (r2 == null) goto L24;
        PlayToolsTopPresenter r14 = (PlayToolsTopPresenter) getPresenter(PlayToolsTopPresenter.class);
        com.yy.hiyo.plugintools.budredhead.callback.d r15 = this.k;
        Intrinsics.e(r15);
        r14.lf(r15);
    L24:
        Af().t3();
        return;
    L26:
        if (getChannel().t3().j1(com.yy.appbase.account.b.n()) == false) goto L28;
        int r16 = R.string.tips_play_again;
    L29:
        com.yy.hiyo.plugintools.budredhead.callback.d r17 = this.k;
        if (r17 == null) goto L35;
        String r18 = x0.k(r16);
        Intrinsics.checkNotNullExpressionValue(r18, "getString(string)");
        r17.setData(r18);
        goto L35
    L28:
        r16 = R.string.tips_paying;
        goto L29
    }

    private final void Uf(ThunderMsg r10, boolean r11, Function1<? super ThrowThunderSeatAnimView, Unit> r12) {
        if (r10 != null) goto L5;
        return;
    L5:
        if (r10.__isDefaultInstance() == false) goto L7;
        return;
    L7:
        if (isDestroyed() == true) goto L81;
        Iterator<com.yy.hiyo.channel.cbase.plugintools.a> r1 = ((PlayToolsManager) getPresenter(PlayToolsManager.class)).sf().getList().iterator();
    L10:
        if (r1.hasNext() == false) goto L18;
        com.yy.hiyo.channel.cbase.plugintools.a r2 = r1.next();
        YYPlaceHolderView r4 = r2.X();
        if (r4 == null) goto L14;
        View r5 = r4.getContentView();
    L16:
        if ((r5 instanceof ThrowThunderSeatAnimView) == true) goto L10;
        FragmentActivity r6 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "mvpContext.context");
        r2.b0(new ThrowThunderSeatAnimView(r6, null, 2, null));
        goto L10
    L14:
        r5 = null;
        goto L16
    L18:
        Long r13 = r10.uid;
        Intrinsics.checkNotNullExpressionValue(r13, "it.uid");
        int r14 = Ff(r13.longValue()) - 1;
        if (r14 >= 0) goto L22;
        m.d("ThrowThunderPresenter", "updateThunderUserTimerView error: index=" + r14, new Object[0]);
        return;
    L22:
        com.yy.base.event.kvo.list.a<com.yy.hiyo.channel.cbase.plugintools.a> r7 = ((PlayToolsManager) getPresenter(PlayToolsManager.class)).sf().getList();
        if (r7.size() > r14) goto L26;
        m.d("ThrowThunderPresenter", "updateThunderUserTimerView error: size: " + r7.size() + ", index=" + r14, new Object[0]);
        return;
    L26:
        YYPlaceHolderView r8 = r7.get(r14).X();
        if (r8 == null) goto L29;
        View r9 = r8.getContentView();
    L31:
        if ((r9 instanceof ThrowThunderSeatAnimView) == false) goto L33;
        ThrowThunderSeatAnimView r15 = (ThrowThunderSeatAnimView) r9;
    L34:
        if (r15 != null) goto L37;
        m.d("ThrowThunderPresenter", "updateThunderUserTimerView targetView == null return!", new Object[0]);
        return;
    L37:
        Iterator<com.yy.hiyo.channel.cbase.plugintools.a> r0 = ((PlayToolsManager) getPresenter(PlayToolsManager.class)).sf().getList().iterator();
    L38:
        ThrowThunderSeatAnimView r16 = null;
    L40:
        if (r0.hasNext() == false) goto L64;
        com.yy.hiyo.channel.cbase.plugintools.a r17 = r0.next();
        YYPlaceHolderView r18 = r17.X();
        if (r18 == null) goto L44;
        View r19 = r18.getContentView();
    L46:
        if ((r19 instanceof ThrowThunderSeatAnimView) == false) goto L40;
        YYPlaceHolderView r20 = r17.X();
        if (r20 != null) goto L50;
        Boolean r21 = null;
    L56:
        if (com.yy.appbase.extension.a.a(r21) == false) goto L40;
        YYPlaceHolderView r22 = r17.X();
        if (r22 == null) goto L60;
        View r23 = r22.getContentView();
    L62:
        if ((r23 instanceof ThrowThunderSeatAnimView) == false) goto L38;
        r16 = (ThrowThunderSeatAnimView) r23;
        goto L40
    L60:
        r23 = null;
        goto L62
    L50:
        if (r20.getVisibility() != 0) goto L52;
        boolean r24 = true;
    L53:
        r21 = Boolean.valueOf(r24);
        goto L56
    L52:
        r24 = false;
        goto L53
    L44:
        r19 = null;
        goto L46
    L64:
        Rf(r16, r15, r11, r12);
        m.b("ThrowThunderPresenter", "startPunishmentIconAnim index " + r14, new Object[0]);
        return;
    L33:
        r15 = null;
        goto L34
    L29:
        r9 = null;
        goto L31
    }

    public static /* synthetic */ void mf(ThrowThunderPresenter r0, View r1) {
        Hf(r0, r1);
    }

    public static /* synthetic */ void nf(ThrowThunderPresenter r0) {
        Qf(r0);
    }

    public static /* synthetic */ void pf(ThrowThunderPresenter r0) {
        Of(r0);
    }

    public static final /* synthetic */ void qf(ThrowThunderPresenter r0, View r1) {
        r0.yf(r1);
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a rf(ThrowThunderPresenter r0) {
        return r0.Cf();
    }

    public static final /* synthetic */ h sf(ThrowThunderPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.throwthunder.service.b tf(ThrowThunderPresenter r0) {
        return r0.Df();
    }

    public static final /* synthetic */ boolean uf(ThrowThunderPresenter r0) {
        return r0.o;
    }

    public static final /* synthetic */ void vf(ThrowThunderPresenter r0) {
        r0.Jf();
    }

    public static final /* synthetic */ void wf(ThrowThunderPresenter r0, boolean r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void xf(ThrowThunderPresenter r0, ThunderMsg r1, boolean r2, Function1 r3) {
        r0.Uf(r1, r2, r3);
    }

    private final void yf(View r4) {
        if (Df().a().isPlaying() == true) goto L5;
        return;
    L5:
        if (isDestroyed() == false) goto L7;
        return;
    L7:
        if (this.n == false) goto L12;
        this.n = false;
        com.yy.appbase.account.a.a().putBoolean("key_throw_thunder_guide", false);
        Nf(r4);
        return;
    }

    private final Pair<View, BubbleTextView> zf(String r4) {
        View r0 = View.inflate(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.layout.layout_throw_thunder_intro_bubble, null);
        r0.setBackgroundColor(x0.b(R.color.color_cc000000));
        BubbleTextView r2 = (BubbleTextView) r0.findViewById(R.id.create_bubble_tv);
        r2.setText(r4);
        r2.setFillColor(x0.b(R.color.color_cc000000));
        r2.setTextColor(x0.b(R.color.white));
        r2.setCornerRadius(w0.d(5.0f));
        return new Pair(r0, r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == false) goto L5;
        return;
    L5:
        Df().m();
        Df().R9(new ThrowThunderPresenter$onPageAttach$1(this));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.mo751if(r4);
        getChannel().R2().Y2(this.p);
        DyResLoader r5 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.plugintools.a.r;
        Intrinsics.checkNotNullExpressionValue(r0, "throw_thunder_anim_normal");
        r5.c(r0, null);
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.plugintools.a.q;
        Intrinsics.checkNotNullExpressionValue(r1, "throw_thunder_anim_last_time");
        r5.c(r1, null);
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.plugintools.a.p;
        Intrinsics.checkNotNullExpressionValue(r2, "throw_thunder_anim_end");
        r5.c(r2, null);
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.plugintools.a.s;
        Intrinsics.checkNotNullExpressionValue(r3, "throw_thunder_anim_seat_bg");
        r5.c(r3, null);
        this.n = com.yy.appbase.account.a.a().getBoolean("key_throw_thunder_guide", true);
    }

    @Override // com.yy.hiyo.plugintools.AbsPlayToolsPresenter
    public void jf(@Nullable final com.yy.appbase.callback.b<String> r3) {
        ((com.yy.hiyo.plugintools.throwthunder.service.b) getChannel().c3(com.yy.hiyo.plugintools.throwthunder.service.b.class)).C(new ThrowThunderPresenter$onClose$1(r3));
        ((ThrowThunderPanelPresenter) getPresenter(ThrowThunderPanelPresenter.class)).qf();
    }

    @Override // com.yy.hiyo.plugintools.AbsPlayToolsPresenter
    public void lf(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if (((com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class)).Ph(RoomPluginType.RPT_COUNTER.getValue()) == false) goto L5;
        Kf();
        return;
    L5:
        ((ThrowThunderPanelPresenter) getPresenter(ThrowThunderPanelPresenter.class)).sf("0");
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Cf().a();
        getChannel().R2().k1(this.p);
        Jf();
        this.j = null;
        Df().i();
        Df().a().clearData();
    }

    @KvoMethodAnnotation(name = "key_throw_thunder_guide", sourceClass = ThrowThunderData.class)
    public final void onGuideShow(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        com.yy.hiyo.plugintools.throwthunder.data.a r7 = (com.yy.hiyo.plugintools.throwthunder.data.a) r6.o();
        if (r7 != null) goto L5;
        return;
    L5:
        if (isDestroyed() == false) goto L7;
        return;
    L7:
        if (hf() == true) goto L9;
        return;
    L9:
        if (r7.a() > 0) goto L11;
        return;
    L11:
        if (r7.b() == true) goto L18;
        r7.c(true);
        Mf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @KvoMethodAnnotation(name = "isSeatChanged", sourceClass = SeatData.class)
    public final void onSeatDataChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (Df().a().isGaming() == true) goto L5;
        return;
    L5:
        k.w(this, new AnonymousClass1(this));
    }

    @KvoMethodAnnotation(name = "key_play_tools_list", sourceClass = SeatIndexHolderData.class)
    public final void onSeatIndexChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (Df().a().isPlaying() == true) goto L5;
        return;
    L5:
        k.w(this, new C40381(this));
    }

    @KvoMethodAnnotation(name = "key_throw_thunder_status", sourceClass = ThrowThunderData.class)
    public final void onStatusChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Tf();
    }

    @KvoMethodAnnotation(name = "key_throw_thunder_result", sourceClass = ThrowThunderData.class)
    public final void onThunderResultShow(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        com.yy.hiyo.plugintools.throwthunder.data.b r7 = (com.yy.hiyo.plugintools.throwthunder.data.b) r6.o();
        if (r7 == null) goto L10;
        Long r0 = r7.a().uid;
        Intrinsics.checkNotNullExpressionValue(r0, "it.user.uid");
        if (r0.longValue() > 0) goto L7;
        return;
    L7:
        if (r7.b() == true) goto L12;
        r7.d(true);
        Pf(r7.a(), r7.c());
        return;
    L12:
        return;
    }

    @KvoMethodAnnotation(name = "key_throw_thunder_user", sourceClass = ThrowThunderData.class)
    public final void onThunderUserChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        Uf((ThunderMsg) r3.o(), true, new C40391(this));
    }
}
