package com.yy.hiyo.channel.plugins.teamup.push;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.config.cc;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.teamup.base.push.bean.TeamUpRecommendRoomBean;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class TeamUpNotifyView extends YYFrameLayout implements View.OnTouchListener {

    @NotNull
    private final com.yy.hiyo.channel.plugins.teamup.databinding.a a;
    private boolean b;

    @Nullable
    private b c;

    @Nullable
    private a d;
    private boolean f;
    private TeamUpRecommendRoomBean g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private boolean m;
    private final int n;

    public interface a {
        void a(@NotNull String r1);
    }

    public interface b {
        void Y();

        void a(@NotNull TeamUpNotifyView r1);

        void b(@NotNull TeamUpNotifyView r1);

        void c(@NotNull TeamUpNotifyView r1);

        void d(@NotNull TeamUpNotifyView r1);
    }

    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ TeamUpNotifyView a;

        c(TeamUpNotifyView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            this.a.requestLayout();
            b r3 = this.a.getPushAnimListener();
            if (r3 == null) goto L6;
            r3.Y();
            return;
        }
    }

    public static final class d implements Animator.AnimatorListener {
        final /* synthetic */ TeamUpNotifyView a;

        d(TeamUpNotifyView r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
            b r3 = this.a.getPushAnimListener();
            if (r3 == null) goto L6;
            r3.b(this.a);
            return;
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

    public static final class e implements Animator.AnimatorListener {
        final /* synthetic */ TeamUpNotifyView a;

        e(TeamUpNotifyView r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
            if (this.a.getPushAnimListener() == null) goto L7;
            b r3 = this.a.getPushAnimListener();
            if (r3 == null) goto L7;
            r3.a(this.a);
        L7:
            TeamUpNotifyView.wc(this.a, false);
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

    @JvmOverloads
    public TeamUpNotifyView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public TeamUpNotifyView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.teamup.databinding.a r8 = com.yy.hiyo.channel.plugins.teamup.databinding.a.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…PushViewBinding::inflate)");
        this.a = r8;
        setOnTouchListener(this);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        r8.i.setOnClickListener(new n(this));
        r8.b.setOnClickListener(new o(this));
        this.k = w0.d(8.0f);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.channel.plugins.teamup.databinding.a.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ TeamUpNotifyView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void Ac() {
        this.a.b().setTranslationY(-this.a.b().getHeight());
        this.a.b().setVisibility(0);
        setFocusable(true);
        ObjectAnimator r2 = ObjectAnimator.ofFloat(this.a.b(), "translationY", new float[]{-this.a.b().getHeight(), 0.0f});
        r2.setDuration(300);
        r2.addListener(new c(this));
        float r4 = w0.d(8.0f);
        ObjectAnimator r5 = ObjectAnimator.ofFloat(this.a.b(), "translationX", new float[]{0.0f, -r4, 0.0f, r4, 0.0f});
        r5.setInterpolator(new LinearInterpolator());
        r5.setRepeatCount(1);
        r5.setDuration(200);
        AnimatorSet r6 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r6, this, "");
        r6.playSequentially(new Animator[]{r2, r5});
        r6.start();
    }

    private final int Bc(int r7, int r8) {
        if (((int) Math.sqrt(Math.pow(r7 - this.i, 2.0d) + Math.pow(r8 - this.h, 2.0d))) >= this.k) goto L6;
        return 0;
    L6:
        if (Math.abs(r7 - this.i) < Math.abs(r8 - this.h)) goto L8;
        int r9 = 1;
    L9:
        com.yy.base.logger.m.l("TeamUpNotifyView", "judgeMoveDirection value: %s", new Object[]{Integer.valueOf(r9)});
        return r9;
    L8:
        r9 = 2;
        goto L9
    }

    private static final void Cc(TeamUpNotifyView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Ac();
    }

    private static final void Fc(TeamUpNotifyView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        b r0 = r1.c;
        if (r0 == null) goto L6;
        r0.b(r1);
        return;
    }

    private final void Ic(final int r6, final int r7, int r8, int r9) {
        this.f = true;
        if (r7 != 1) goto L5;
        r8 = r9;
    L5:
        ValueAnimator r10 = com.yy.base.ani.h.ofInt(new int[]{Math.abs(r6), r8});
        com.yy.base.ani.a.c(r10, this, "");
        r10.setDuration(500);
        r10.setRepeatCount(0);
        r10.setRepeatMode(1);
        r10.addUpdateListener(new p(r7, r6, this));
        r10.addListener(new d(this));
        r10.start();
    }

    private static final void Jc(int r2, int r3, TeamUpNotifyView r4, ValueAnimator r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "valueAnimator");
        Object r6 = r5.getAnimatedValue();
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Int");
        int r7 = ((Integer) r6).intValue();
        if (r2 != 1) goto L7;
        if (r3 <= 0) goto L6;
        r7 = -r7;
    L6:
        r4.scrollTo(r7, 0);
        return;
    L7:
        r4.scrollTo(0, r7);
    }

    private final void Kc(final int r7, final int r8) {
        this.f = true;
        ValueAnimator r1 = com.yy.base.ani.h.ofInt(new int[]{Math.abs(r7), 0});
        com.yy.base.ani.a.c(r1, this, "");
        r1.setDuration(50);
        r1.setRepeatCount(0);
        r1.setRepeatMode(1);
        r1.addUpdateListener(new m(r7, r8, this));
        r1.addListener(new e(this));
        r1.start();
    }

    private static final void Mc(int r1, int r2, TeamUpNotifyView r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "valueAnimator");
        Object r5 = r4.getAnimatedValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Int");
        int r6 = ((Integer) r5).intValue();
        if (r1 <= 0) goto L6;
        r6 = -r6;
    L6:
        if (r2 != 1) goto L8;
        r3.scrollTo(r6, 0);
        return;
    L8:
        r3.scrollTo(0, r6);
    }

    public static /* synthetic */ void gc(TeamUpNotifyView r0) {
        Cc(r0);
    }

    public static /* synthetic */ void hc(int r0, int r1, TeamUpNotifyView r2, ValueAnimator r3) {
        Jc(r0, r1, r2, r3);
    }

    public static /* synthetic */ void jc(TeamUpNotifyView r0, View r1) {
        qc(r0, r1);
    }

    public static /* synthetic */ void lc(TeamUpNotifyView r0) {
        Fc(r0);
    }

    public static /* synthetic */ void mc(TeamUpNotifyView r0, View r1) {
        uc(r0, r1);
    }

    public static /* synthetic */ void pc(int r0, int r1, TeamUpNotifyView r2, ValueAnimator r3) {
        Mc(r0, r1, r2, r3);
    }

    private static final void qc(TeamUpNotifyView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.c;
        if (r2 == null) goto L6;
        r2.b(r0);
        return;
    }

    private static final void uc(TeamUpNotifyView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.d;
        if (r2 == null) goto L9;
        TeamUpRecommendRoomBean r3 = r0.g;
        if (r3 != null) goto L7;
        Intrinsics.x(RemoteMessageConst.DATA);
        r3 = null;
    L7:
        r2.a(r3.getCid());
        return;
    }

    public static final /* synthetic */ void wc(TeamUpNotifyView r0, boolean r1) {
        r0.f = r1;
    }

    private final void xc() {
    }

    public final void Ec() {
        ViewCompat.e(this.a.b()).q(-this.a.b().getHeight()).i(300).j(new AccelerateInterpolator()).r(new q(this)).o();
    }

    @Nullable
    public final a getClickListener() {
        return this.d;
    }

    @Nullable
    public final b getPushAnimListener() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (this.b == true) goto L6;
        this.b = true;
        post(new l(this));
        return;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(@Nullable View r4, @NotNull MotionEvent r5) {
        Intrinsics.checkNotNullParameter(r5, "motionEvent");
        if (this.f == false) goto L5;
        return false;
    L5:
        int r6 = r5.getAction();
        if (r6 != 0) goto L8;
        this.j = 0;
        this.l = 0;
        this.h = (int) r5.getRawY();
        this.i = (int) r5.getRawX();
        b r7 = this.c;
        if (r7 == null) goto L70;
        r7.d(this);
    L70:
        this.m = false;
    L71:
        return true;
    L8:
        if (r6 == 1) goto L47;
        if (r6 != 2) goto L11;
        int r8 = (int) r5.getRawX();
        int r9 = (int) r5.getRawY();
        int r2 = this.l;
        if (r2 != 0) goto L34;
        this.l = Bc(r8, r9);
    L40:
        if (this.m == true) goto L71;
        if (Math.abs(r8 - this.i) <= this.n) goto L44;
    L45:
        this.m = true;
        goto L71
    L44:
        if (Math.abs(r9 - this.h) <= this.n) goto L71;
    L34:
        if (r2 != 1) goto L36;
        int r3 = r8 - this.i;
        this.j = r3;
        scrollTo(-r3, 0);
        goto L40
    L36:
        int r10 = this.h;
        if (r10 < r9) goto L40;
        int r11 = r10 - r9;
        this.j = r11;
        scrollTo(0, r11);
        goto L40
    L11:
        if (this.l != 0) goto L13;
    L25:
        b r12 = this.c;
        if (r12 == null) goto L29;
        r12.c(this);
    L29:
        if (this.m == true) goto L71;
    L66:
        xc();
        goto L71
    L13:
        if (this.j == 0) goto L25;
        int r13 = this.a.b().getMeasuredWidth();
        int r14 = this.a.b().getMeasuredHeight();
        if (this.l != 1) goto L22;
        if (Math.abs(this.j) <= ((r13 * 2) / 10)) goto L20;
        Ic(this.j, 1, getMeasuredHeight(), getMeasuredWidth());
        goto L29
    L20:
        Kc(this.j, 1);
        goto L29
    L22:
        if (Math.abs(this.j) <= ((r14 * 2) / 10)) goto L24;
        Ic(this.j, 2, getMeasuredHeight(), getMeasuredWidth());
        goto L29
    L24:
        Kc(this.j, 2);
        goto L29
    L47:
        if (this.l != 0) goto L49;
    L61:
        b r15 = this.c;
        if (r15 == null) goto L65;
        r15.c(this);
    L65:
        if (this.m == true) goto L71;
    L49:
        if (this.j == 0) goto L61;
        int r16 = this.a.b().getMeasuredWidth();
        int r17 = this.a.b().getMeasuredHeight();
        if (this.l != 1) goto L58;
        if (Math.abs(this.j) <= ((r16 * 2) / 10)) goto L56;
        Ic(this.j, 1, getMeasuredHeight(), getMeasuredWidth());
        goto L65
    L56:
        Kc(this.j, 1);
        goto L65
    L58:
        if (Math.abs(this.j) <= ((r17 * 2) / 10)) goto L60;
        Ic(this.j, 2, getMeasuredHeight(), getMeasuredWidth());
        goto L65
    L60:
        Kc(this.j, 2);
        goto L65
    }

    public final void setClickListener(@Nullable a r1) {
        this.d = r1;
    }

    public final void setData(@NotNull TeamUpRecommendRoomBean r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        this.g = r4;
        com.yy.base.imageloader.g.Q(this.a.c, cc.b.a(r4.getGid()));
        GridLayoutManager r0 = new GridLayoutManager(getContext(), 5);
        r0.setOrientation(1);
        this.a.g.setLayoutManager(r0);
        com.yy.hiyo.channel.plugins.teamup.push.adapter.c r1 = new com.yy.hiyo.channel.plugins.teamup.push.adapter.c();
        r1.setData(r4.getUids());
        this.a.g.setAdapter(r1);
    }

    public final void setPushAnimListener(@Nullable b r1) {
        this.c = r1;
    }
}
