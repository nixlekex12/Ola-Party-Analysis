package com.yy.hiyo.bbs.home.ui;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.bbs.databinding.h2;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DiscoveryNoticeIcon extends YYFrameLayout implements com.yy.hiyo.mvp.base.g, androidx.lifecycle.m, com.yy.base.memoryrecycle.views.g.a {

    @NotNull
    private final h2 a;
    private volatile boolean b;

    @NotNull
    private Runnable c;

    public static final class a implements Animator.AnimatorListener {
        final /* synthetic */ DiscoveryNoticeIcon a;

        a(DiscoveryNoticeIcon r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            DiscoveryNoticeIcon.uc(this.a, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            DiscoveryNoticeIcon.uc(this.a, false);
            DiscoveryNoticeIcon.qc(this.a);
            com.yy.base.taskexecutor.u.Y(DiscoveryNoticeIcon.pc(this.a));
            com.yy.base.taskexecutor.u.X(DiscoveryNoticeIcon.pc(this.a), 4000);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }
    }

    @JvmOverloads
    public DiscoveryNoticeIcon(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public DiscoveryNoticeIcon(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        h2 r8 = h2.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Mai…bsNoticeBinding::inflate)");
        this.a = r8;
        addListener(this);
        this.c = new c(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = h2.b(r9, this);
        goto L7
    }

    public /* synthetic */ DiscoveryNoticeIcon(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private static final void Ac(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private static final void Bc(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$presenter");
        r0.Y0();
        com.yy.hiyo.bbs.home.b.a.d();
    }

    private static final void Cc(DiscoveryNoticeIcon r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.getAnimation() == null) goto L5;
        return;
    L5:
        YYTextView r0 = r4.a.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.redDotText");
        if (r0.getVisibility() != 0) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == true) goto L13;
        r4.stopAnim();
        return;
    L13:
        if (r4.b == false) goto L15;
        return;
    L15:
        r4.b = true;
        r4.setTag(R.anim.hago_shake, Boolean.TRUE);
        ObjectAnimator r2 = com.yy.base.ani.g.b(r4, "rotation", new float[]{-10.0f, 10.0f});
        r2.setDuration(100);
        r2.setRepeatCount(10);
        r2.setRepeatMode(2);
        r2.setInterpolator(new LinearInterpolator());
        r2.addListener(new a(r4));
        r2.start();
        return;
    L8:
        r1 = false;
        goto L9
    }

    public static /* synthetic */ void gc(DiscoveryNoticeIcon r0) {
        wc(r0);
    }

    public static /* synthetic */ void hc(DiscoveryNoticeIcon r0) {
        Cc(r0);
    }

    public static /* synthetic */ void jc(g r0, View r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void lc(Function1 r0, Object r1) {
        Ac(r0, r1);
    }

    public static final /* synthetic */ h2 mc(DiscoveryNoticeIcon r0) {
        return r0.a;
    }

    public static final /* synthetic */ Runnable pc(DiscoveryNoticeIcon r0) {
        return r0.c;
    }

    public static final /* synthetic */ void qc(DiscoveryNoticeIcon r0) {
        r0.xc();
    }

    public static final /* synthetic */ void uc(DiscoveryNoticeIcon r0, boolean r1) {
        r0.b = r1;
    }

    private static final void wc(DiscoveryNoticeIcon r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (Intrinsics.c(Boolean.TRUE, r2.getTag(R.anim.hago_shake)) == true) goto L5;
        return;
    L5:
        if (r2.isAttachToWindow() == true) goto L7;
        return;
    L7:
        if (r2.isWindowInVisible() == true) goto L12;
        r2.startAnim();
        return;
    }

    private final void xc() {
        setRotation(0.0f);
        com.yy.base.logger.m.l("DiscoveryNotice", "resetObjectAni", new Object[0]);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public void onViewInvisible(@Nullable com.yy.base.memoryrecycle.views.g r3) {
        com.yy.base.logger.m.l("DiscoveryNotice", "onViewInvisible", new Object[0]);
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public void onViewVisible(@Nullable com.yy.base.memoryrecycle.views.g r3) {
        com.yy.base.logger.m.l("DiscoveryNotice", "onViewVisible", new Object[0]);
        if (Intrinsics.c(Boolean.TRUE, getTag(R.anim.hago_shake)) == false) goto L6;
        startAnim();
        return;
    }

    public void setPresenter(@NotNull final g r5) {
        Intrinsics.checkNotNullParameter(r5, "presenter");
        r5.mo770getLifeCycleOwner().getLifecycle().a(this);
        LiveData<Integer> r0 = r5.r1();
        com.yy.hiyo.mvp.base.i r1 = r5.mo770getLifeCycleOwner();
        final Function1<Integer, Unit> r2 = new AnonymousClass1(this);
        r0.j(r1, new e(r2));
        setOnClickListener(new f(r5));
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((g) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void startAnim() {
        postDelayed(new d(this), 500);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void stopAnim() {
        com.yy.base.logger.m.l("DiscoveryNotice", "stopAnim on Pause or force", new Object[0]);
        setTag(R.anim.hago_shake, Boolean.FALSE);
        clearAnimation();
    }
}
