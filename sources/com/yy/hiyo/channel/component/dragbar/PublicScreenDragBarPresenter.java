package com.yy.hiyo.channel.component.dragbar;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.transition.ChangeBounds;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.IdRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.callback.f;
import com.yy.appbase.callback.i;
import com.yy.base.ani.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.SeatViewContainer;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class PublicScreenDragBarPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements e {
    private boolean A;

    @SuppressLint({"StaticFieldLeak"})
    public ConstraintLayout h;

    @IdRes
    private int i;

    @IdRes
    private int j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private final float o;
    private final float p;

    @NotNull
    private final com.yy.hiyo.channel.component.seat.d<Boolean> q;
    private boolean r;

    @Nullable
    private RecycleImageView s;

    @Nullable
    private YYView t;

    @Nullable
    private YYView u;

    @Nullable
    private YYFrameLayout v;

    @Nullable
    private YYView w;
    private float x;
    private float y;
    private long z;

    public static final class a extends i {
        final /* synthetic */ PublicScreenDragBarPresenter a;

        a(PublicScreenDragBarPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.i, android.transition.Transition.TransitionListener
        public void onTransitionEnd(@Nullable Transition r2) {
            super.onTransitionEnd(r2);
            PublicScreenDragBarPresenter.nf(this.a, true);
            PublicScreenDragBarPresenter r3 = this.a;
            r3.Cf(PublicScreenDragBarPresenter.mf(r3));
        }

        @Override // com.yy.appbase.callback.i, android.transition.Transition.TransitionListener
        public void onTransitionStart(@Nullable Transition r2) {
            super.onTransitionStart(r2);
            PublicScreenDragBarPresenter.nf(this.a, false);
        }
    }

    public static final class b extends f {
        final /* synthetic */ PublicScreenDragBarPresenter a;

        b(PublicScreenDragBarPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            if (((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).isDestroy() == false) goto L5;
            return;
        L5:
            ((SeatPresenter) this.a.getPresenter(SeatPresenter.class)).Bg(true);
            PublicScreenDragBarPresenter.pf(this.a, true);
        }
    }

    public static final class c extends f {
        final /* synthetic */ PublicScreenDragBarPresenter a;

        c(PublicScreenDragBarPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            if (((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).isDestroy() == false) goto L5;
            return;
        L5:
            SeatViewContainer r4 = ((SeatPresenter) this.a.getPresenter(SeatPresenter.class)).Rf();
            if (r4 == null) goto L9;
            r4.setVisibility(8);
        L9:
            ((SeatPresenter) this.a.getPresenter(SeatPresenter.class)).Bg(false);
            PublicScreenDragBarPresenter.pf(this.a, false);
        }
    }

    public PublicScreenDragBarPresenter() {
        this.l = true;
        this.m = true;
        this.n = true;
        this.o = 200.0f;
        this.p = 20.0f;
        this.q = new com.yy.hiyo.channel.component.seat.d();
        this.r = true;
    }

    private final void Bf() {
        ConstraintLayout.LayoutParams r2 = null;
        if (this.k == false) goto L15;
        View r0 = bf().o().findViewById(R.id.dragBarHolder);
        if (r0 == null) goto L7;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
    L9:
        if ((r1 instanceof ConstraintLayout.LayoutParams) == false) goto L11;
        ConstraintLayout.LayoutParams r3 = (ConstraintLayout.LayoutParams) r1;
    L12:
        if (r3 == null) goto L15;
        ((ViewGroup.MarginLayoutParams) r3).topMargin = w0.d(10.0f);
        goto L15
    L11:
        r3 = null;
        goto L12
    L7:
        r1 = null;
    L15:
        View r4 = bf().o().findViewById(R.id.space);
        if (r4 == null) goto L18;
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
    L20:
        if ((r5 instanceof ConstraintLayout.LayoutParams) == false) goto L22;
        r2 = (ConstraintLayout.LayoutParams) r5;
    L22:
        if (r2 == null) goto L26;
        ((ViewGroup.MarginLayoutParams) r2).topMargin = w0.d(10.0f);
        return;
    L26:
        return;
    L18:
        r5 = null;
        goto L20
    }

    private final boolean Df(MotionEvent r8) {
        if (r8 == null) goto L4;
        Integer r0 = Integer.valueOf(r8.getAction());
    L5:
        boolean r1 = true;
        if (r0 == null) goto L13;
        if (r0.intValue() != 0) goto L13;
        this.x = r8.getY();
        this.y = 0.0f;
        this.z = SystemClock.uptimeMillis();
        this.A = false;
        return true;
    L13:
        if (r0 != null) goto L16;
    L18:
        if (r0 != null) goto L21;
    L32:
        return this.A;
    L21:
        if (r0.intValue() != 1) goto L32;
        if ((SystemClock.uptimeMillis() - this.z) > this.o) goto L25;
    L27:
        r1 = false;
    L28:
        this.A = r1;
        if (this.m == false) goto L32;
        sf(r1);
        goto L32
    L25:
        if (this.y <= this.p) goto L27;
    L16:
        if (r0.intValue() != 2) goto L18;
        this.y += Math.abs(r8.getY() - this.x);
        this.x = r8.getY();
        this.A = false;
        goto L32
    L4:
        r0 = null;
        goto L5
    }

    private final void Ef(boolean r4, boolean r5) {
        m.l(com.yy.appbase.extensions.b.a(this), "reportDragBarClickOrDrag isDrag: " + r4 + " , isCollapsed: " + r5, new Object[0]);
        int r0 = 2;
        if (r4 == false) goto L5;
        int r6 = 2;
    L6:
        if (r5 == true) goto L9;
        r0 = 1;
    L9:
        com.yy.hiyo.channel.base.service.plugin.a r7 = getChannel().R2();
        if (r7 == null) goto L14;
        ChannelPluginData r8 = r7.yf();
        if (r8 == null) goto L14;
        String r9 = r8.getId();
    L15:
        if (r9 != null) goto L17;
        r9 = "";
    L17:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.B(r6, r0, r9);
        return;
    L14:
        r9 = null;
        goto L15
    L5:
        r6 = 1;
        goto L6
    }

    private final void Ff() {
        com.yy.hiyo.channel.base.service.plugin.a r0 = getChannel().R2();
        if (r0 == null) goto L7;
        ChannelPluginData r1 = r0.yf();
        if (r1 == null) goto L7;
        String r2 = r1.getId();
    L8:
        if (r2 != null) goto L10;
        r2 = "";
    L10:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.u5(e(), r2);
        return;
    L7:
        r2 = null;
        goto L8
    }

    private static final boolean If(PublicScreenDragBarPresenter r0, View r1, MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        return r0.Df(r2);
    }

    private static final boolean Jf(PublicScreenDragBarPresenter r0, View r1, MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        return r0.Df(r2);
    }

    private static final boolean Kf(PublicScreenDragBarPresenter r0, View r1, MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        return r0.Df(r2);
    }

    public static /* synthetic */ boolean jf(PublicScreenDragBarPresenter r0, View r1, MotionEvent r2) {
        return Jf(r0, r1, r2);
    }

    public static /* synthetic */ boolean kf(PublicScreenDragBarPresenter r0, View r1, MotionEvent r2) {
        return If(r0, r1, r2);
    }

    public static /* synthetic */ boolean lf(PublicScreenDragBarPresenter r0, View r1, MotionEvent r2) {
        return Kf(r0, r1, r2);
    }

    public static final /* synthetic */ boolean mf(PublicScreenDragBarPresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ void nf(PublicScreenDragBarPresenter r0, boolean r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void pf(PublicScreenDragBarPresenter r0, boolean r1) {
        r0.n = r1;
    }

    private final void sf(boolean r6) {
        ChangeBounds r1 = new ChangeBounds();
        r1.setDuration(250);
        r1.setInterpolator(new AccelerateDecelerateInterpolator());
        r1.addTarget(bf().o().findViewById(R.id.dragBarHolder));
        r1.addTarget(bf().o().findViewById(R.id.publicScreenHolder));
        qf(r1);
        r1.addListener(new a(this));
        ViewGroup r2 = (ViewGroup) bf().o().findViewById(R.id.dragBarHolder);
        if (r2 == null) goto L19;
        TransitionManager.beginDelayedTransition(r2, r1);
        boolean r3 = false;
        if (this.l == false) goto L7;
        uf();
    L18:
        this.l = r3;
        goto L19
    L7:
        SeatViewContainer r4 = ((SeatPresenter) getPresenter(SeatPresenter.class)).Rf();
        if (r4 == null) goto L12;
        r4.setVisibility(0);
    L12:
        if (this.r == false) goto L17;
        SeatViewContainer r0 = ((SeatPresenter) getPresenter(SeatPresenter.class)).Rf();
        if (r0 == null) goto L17;
        r0.setAlpha(0.0f);
    L17:
        tf();
        r3 = true;
    L19:
        Ef(r6, this.l);
    }

    private final void yf() {
        RecycleImageView r0 = this.s;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        YYView r1 = this.t;
        if (r1 == null) goto L10;
        r1.setVisibility(8);
    L10:
        YYView r2 = this.u;
        if (r2 == null) goto L14;
        r2.setVisibility(8);
    L14:
        ViewGroup.LayoutParams r4 = null;
        if (B() != 104) goto L28;
        YYView r3 = this.w;
        if (r3 == null) goto L19;
        r4 = r3.getLayoutParams();
    L19:
        if (r4 == null) goto L22;
        r4.height = -1;
    L22:
        YYView r5 = this.w;
        if (r5 == null) goto L51;
    L25:
        Drawable r6 = x0.f(R.drawable.shape_channel_cloud_game_public_screen_drag_bar, ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext().getTheme());
    L26:
        r5.setBackground(r6);
        return;
    L51:
        return;
    L28:
        if (B() == 14) goto L30;
    L40:
        YYView r7 = this.w;
        if (r7 == null) goto L43;
        r4 = r7.getLayoutParams();
    L43:
        if (r4 == null) goto L46;
        r4.height = w0.d(150.0f);
    L46:
        r5 = this.w;
        if (r5 == null) goto L53;
        r6 = x0.f(R.drawable.shape_channel_public_screen_drag_bar, ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext().getTheme());
        goto L26
    L53:
        return;
    L30:
        if (((IRadioModulePresenter) getPresenter(IRadioModulePresenter.class)).uf() == false) goto L40;
        YYView r8 = this.w;
        if (r8 == null) goto L34;
        r4 = r8.getLayoutParams();
    L34:
        if (r4 == null) goto L37;
        r4.height = -1;
    L37:
        r5 = this.w;
        if (r5 != null) goto L25;
    }

    @NotNull
    public final com.yy.hiyo.channel.component.seat.d<Boolean> Af() {
        return this.q;
    }

    protected void Cf(boolean r1) {
    }

    public final void Gf(boolean r1) {
        this.r = r1;
    }

    public final void Hf(int r1) {
        this.j = r1;
    }

    public final void Lf(int r1) {
        this.i = r1;
    }

    public final void Mf(boolean r3) {
        ViewGroup.LayoutParams r0 = null;
        if (r3 == false) goto L15;
        setVisible(true);
        YYView r4 = this.w;
        if (r4 == null) goto L7;
        r0 = r4.getLayoutParams();
    L7:
        if (r0 == null) goto L10;
        r0.height = -1;
    L10:
        YYView r5 = this.w;
        if (r5 == null) goto L14;
        r5.setBackground(x0.f(R.drawable.shape_channel_cloud_game_public_screen_drag_bar, ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext().getTheme()));
    L14:
        vf();
        return;
    L15:
        YYView r6 = this.w;
        if (r6 == null) goto L18;
        r0 = r6.getLayoutParams();
    L18:
        if (r0 == null) goto L21;
        r0.height = w0.d(150.0f);
    L21:
        YYView r7 = this.w;
        if (r7 == null) goto L25;
        r7.setBackground(x0.f(R.drawable.shape_channel_public_screen_drag_bar, ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext().getTheme()));
    L25:
        wf();
        setVisible(false);
    }

    public final void Nf(boolean r1) {
        this.k = r1;
    }

    public final void Of(@NotNull ConstraintLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    protected void qf(@NotNull ChangeBounds r2) {
        Intrinsics.checkNotNullParameter(r2, "changeBounds");
    }

    public final void rf() {
        if (this.l == true) goto L6;
        sf(false);
        return;
    }

    public final void setVisible(boolean r2) {
        YYFrameLayout r0 = this.v;
        if (r0 == null) goto L10;
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "container");
        if ((r8 instanceof YYPlaceHolderView) == true) goto L5;
        DragBarView r9 = (DragBarView) r8;
    L6:
        this.s = r9.getBinding().d;
        this.t = r9.getBinding().b;
        this.u = r9.getBinding().h;
        this.v = r9.getBinding().c;
        this.w = r9.getBinding().f;
        r9.getBinding().g.setOnTouchListener(new com.yy.hiyo.channel.component.dragbar.b(this));
        r9.getBinding().b.setOnTouchListener(new com.yy.hiyo.channel.component.dragbar.c(this));
        r9.getBinding().h.setOnTouchListener(new d(this));
        r9.setPresenter(this);
        Bf();
        Ff();
        yf();
        return;
    L5:
        YYPlaceHolderView r10 = (YYPlaceHolderView) r8;
        Context r1 = r10.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "container.context");
        DragBarView r6 = new DragBarView(r1, null, 0, 6, null);
        r10.c(r6);
        r9 = r6;
        goto L6
    }

    protected void tf() {
        RecycleImageView r0 = this.s;
        if (r0 == null) goto L5;
        r0.setImageResource(R.drawable.icon_publicscreen_dragbar_expand);
    L5:
        androidx.constraintlayout.widget.b r1 = new androidx.constraintlayout.widget.b();
        r1.n(R.id.dragBarHolder, 6, 0, 6);
        r1.n(R.id.dragBarHolder, 3, this.j, 4);
        r1.n(R.id.dragBarHolder, 7, 0, 7);
        r1.n(R.id.dragBarHolder, 4, R.id.bottomHolder, 3);
        r1.d(xf());
        Bf();
        if (this.r == false) goto L9;
        ObjectAnimator r2 = g.b(bf().o().findViewById(R.id.seatHolder), "alpha", new float[]{0.0f, 1.0f});
        r2.setInterpolator(new AccelerateDecelerateInterpolator());
        r2.setDuration(250);
        r2.addListener(new b(this));
        r2.start();
        return;
    }

    protected void uf() {
        RecycleImageView r0 = this.s;
        if (r0 == null) goto L5;
        r0.setImageResource(R.drawable.icon_publicscreen_dragbar_collapse);
    L5:
        androidx.constraintlayout.widget.b r1 = new androidx.constraintlayout.widget.b();
        r1.n(R.id.dragBarHolder, 6, 0, 6);
        r1.n(R.id.dragBarHolder, 3, this.i, 4);
        r1.n(R.id.dragBarHolder, 7, 0, 7);
        r1.n(R.id.dragBarHolder, 4, R.id.bottomHolder, 3);
        r1.d(xf());
        if (this.r == false) goto L8;
        ObjectAnimator r2 = g.b(bf().o().findViewById(R.id.seatHolder), "alpha", new float[]{1.0f, 0.0f});
        r2.setInterpolator(new AccelerateDecelerateInterpolator());
        r2.setDuration(250);
        r2.addListener(new c(this));
        r2.start();
    L8:
        ObjectAnimator r3 = g.b(bf().o().findViewById(R.id.publicScreenHolder), "alpha", new float[]{0.0f, 1.0f});
        r3.setDuration(250);
        r3.start();
    }

    public final void vf() {
        this.l = false;
        rf();
    }

    public final void wf() {
        this.l = true;
        rf();
    }

    @NotNull
    public final ConstraintLayout xf() {
        ConstraintLayout r0 = this.h;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("parentLayout");
        return null;
    }

    public final boolean zf() {
        return this.n;
    }
}
