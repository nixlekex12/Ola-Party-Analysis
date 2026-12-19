package com.yy.hiyo.tools.revenue.roomfloatmsg.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.floatingmsg.BgColorDirection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class d extends YYConstraintLayout {

    @NotNull
    public static final a x = null;

    @NotNull
    private com.yy.hiyo.tools.revenue.roomfloatmsg.a d;

    @NotNull
    private com.yy.appbase.roomfloat.a f;

    @Nullable
    private String g;
    private float h;
    private float i;
    private int j;
    private float k;
    private final AnimatorSet l;
    private float m;
    private boolean n;

    @Nullable
    private ViewGroup o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private boolean u;
    private long v;

    @NotNull
    private Runnable w;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
            this.a.getMUiCallback().onFinish();
            this.a.J3();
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

    public static final class c implements Animator.AnimatorListener {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
            this.a.setMIsPlayAnim(false);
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

    /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d$d, reason: collision with other inner class name */
    public static final class C2377d extends AnimatorListenerAdapter {
        final /* synthetic */ d a;

        C2377d(d r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            this.a.setStartDelaying(true);
            com.yy.base.taskexecutor.u.X(this.a.getDelayRunnable(), this.a.getMDuration());
        }
    }

    public static final class e extends AnimatorListenerAdapter {
        final /* synthetic */ d a;

        e(d r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            this.a.getMUiCallback().onFinish();
            this.a.u3();
        }
    }

    static {
        x = new a(null);
    }

    public d(@NotNull Context r3, @NotNull com.yy.hiyo.tools.revenue.roomfloatmsg.a r4, @NotNull com.yy.appbase.roomfloat.a r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "callback");
        Intrinsics.checkNotNullParameter(r5, "msgInfo");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CHANNEL_ID);
        super(r3);
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.l = com.yy.base.ani.f.a();
        this.s = com.yy.base.utils.w0.d(8.0f);
        this.v = 10000;
        float r7 = com.yy.base.utils.w0.j(r3);
        this.k = r7;
        this.m = -r7;
        if (com.yy.base.utils.e0.i() == false) goto L5;
        this.m = this.k;
    L5:
        this.v = r5.f();
        this.w = new com.yy.hiyo.tools.revenue.roomfloatmsg.ui.c(this);
    }

    private final void B3(final int r6, final int r7, int r8, int r9) {
        com.yy.base.taskexecutor.u.Z(this.w);
        this.u = true;
        if (r7 != 1) goto L5;
        r8 = r9;
    L5:
        ValueAnimator r10 = com.yy.base.ani.h.ofInt(new int[]{Math.abs(r6), r8});
        com.yy.base.ani.a.c(r10, this, "");
        r10.setDuration(500);
        r10.setRepeatCount(0);
        r10.setRepeatMode(1);
        r10.addUpdateListener(new com.yy.hiyo.tools.revenue.roomfloatmsg.ui.b(r7, r6, this));
        r10.addListener(new b(this));
        r10.start();
    }

    private static final void C3(int r2, int r3, d r4, ValueAnimator r5) {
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

    private final void D3(final int r7, final int r8) {
        this.u = true;
        ValueAnimator r1 = com.yy.base.ani.h.ofInt(new int[]{Math.abs(r7), 0});
        com.yy.base.ani.a.c(r1, this, "");
        r1.setDuration(50);
        r1.setRepeatCount(0);
        r1.setRepeatMode(1);
        r1.addUpdateListener(new com.yy.hiyo.tools.revenue.roomfloatmsg.ui.a(r7, r8, this));
        r1.addListener(new c(this));
        r1.start();
    }

    private static final void H3(int r1, int r2, d r3, ValueAnimator r4) {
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

    private final void M3() {
        ViewGroup r0 = this.o;
        if (r0 != null) goto L5;
        return;
    L5:
        ObjectAnimator r1 = ObjectAnimator.ofPropertyValuesHolder(r0, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{0.0f, this.m})});
        Intrinsics.checkNotNullExpressionValue(r1, "ofPropertyValuesHolder(\n… 0f, trans)\n            )");
        r1.setInterpolator(new LinearInterpolator());
        r1.setDuration(400);
        r1.addListener(new e(this));
        r1.start();
    }

    private final boolean N3() {
        int r1 = 0;
        if (this.t == 1) goto L5;
    L20:
        return false;
    L5:
        if (this.r == 0) goto L20;
        ViewGroup r0 = this.o;
        if (r0 == null) goto L10;
        r1 = r0.getMeasuredWidth();
    L10:
        ViewGroup r2 = this.o;
        if (r2 == null) goto L14;
        r2.getMeasuredHeight();
    L14:
        if (this.t == 1) goto L16;
    L19:
        return true;
    L16:
        if (Math.abs(this.r) <= ((r1 * 2) / 10)) goto L18;
        B3(this.r, 1, getMeasuredHeight(), getMeasuredWidth());
        goto L19
    L18:
        D3(this.r, 1);
        goto L19
    }

    public static /* synthetic */ void r3(int r0, int r1, d r2, ValueAnimator r3) {
        H3(r0, r1, r2, r3);
    }

    public static /* synthetic */ void s3(d r0) {
        v3(r0);
    }

    public static /* synthetic */ void t3(int r0, int r1, d r2, ValueAnimator r3) {
        C3(r0, r1, r2, r3);
    }

    private static final void v3(d r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.M3();
    }

    private final int y3(int r7, int r8) {
        if (((int) Math.sqrt(Math.pow(r7 - this.q, 2.0d) + Math.pow(r8 - this.p, 2.0d))) >= this.s) goto L6;
        return 0;
    L6:
        if (Math.abs(r7 - this.q) < Math.abs(r8 - this.p)) goto L8;
        int r9 = 1;
    L9:
        com.yy.base.logger.m.l("MessageToastView", "judgeMoveDirection value: %s", new Object[]{Integer.valueOf(r9)});
        return r9;
    L8:
        r9 = 2;
        goto L9
    }

    private final boolean z3(MotionEvent r3) {
        if (Math.abs(r3.getX() - this.i) <= Math.abs(r3.getY() - this.h)) goto L5;
        return true;
    L5:
        return false;
    }

    public void J3() {
    }

    public final void K3() {
        List<String> r0 = this.f.b();
        int r2 = 0;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L38;
        GradientDrawable r3 = com.yy.base.utils.p.b(com.yy.appbase.f.E);
        List<String> r4 = this.f.b();
        Intrinsics.e(r4);
        if (r4.size() <= 1) goto L29;
        List<String> r5 = this.f.b();
        Intrinsics.e(r5);
        int[] r6 = new int[r5.size()];
        List<String> r7 = this.f.b();
        if (r7 == null) goto L24;
        Iterator<T> r8 = r7.iterator();
    L15:
        if (r8.hasNext() == false) goto L24;
        Object r9 = r8.next();
        int r10 = r2 + 1;
        if (r2 >= 0) goto L19;
        kotlin.collections.r.v();
    L19:
        String r11 = (String) r9;
        List<String> r12 = this.f.b();
        if (r12 == null) goto L22;
        String r13 = r12.get(r2);
    L23:
        r6[r2] = com.yy.base.utils.i.f(r13, -1);
        r2 = r10;
        goto L15
    L22:
        r13 = null;
    L24:
        r3.setColors(r6);
        if (this.f.c() != BgColorDirection.BgColorDirectionUpDown) goto L27;
        GradientDrawable.Orientation r14 = GradientDrawable.Orientation.TOP_BOTTOM;
    L28:
        r3.setOrientation(r14);
    L30:
        ViewGroup r15 = this.o;
        if (r15 == null) goto L39;
        r15.setBackground(r3);
        return;
    L39:
        return;
    L27:
        r14 = GradientDrawable.Orientation.LEFT_RIGHT;
        goto L28
    L29:
        List<String> r16 = this.f.b();
        Intrinsics.e(r16);
        r3.setColor(com.yy.base.utils.i.f((String) kotlin.collections.r.h0(r16), -1));
        goto L30
    L38:
        return;
    L5:
        if (r0.isEmpty() == true) goto L7;
        r1 = true;
        goto L8
    }

    public final void L3() {
        ViewGroup r0 = this.o;
        if (r0 != null) goto L5;
        return;
    L5:
        ObjectAnimator r1 = ObjectAnimator.ofPropertyValuesHolder(r0, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{this.m, 0.0f})});
        Intrinsics.checkNotNullExpressionValue(r1, "ofPropertyValuesHolder(\n… trans, 0f)\n            )");
        r1.setInterpolator(new LinearInterpolator());
        r1.setDuration(400);
        r1.addListener(new C2377d(this));
        r1.start();
        show();
    }

    public final void exit() {
        if (this.n == true) goto L5;
        return;
    L5:
        com.yy.base.ani.a.c(this.l, this, "");
        this.l.end();
        M3();
        com.yy.base.taskexecutor.u.Z(this.w);
    }

    @Nullable
    public final String getChannelId() {
        return this.g;
    }

    @NotNull
    public final Runnable getDelayRunnable() {
        return this.w;
    }

    @NotNull
    public final com.yy.appbase.roomfloat.a getFloatMsgInfo() {
        return this.f;
    }

    @Nullable
    public final ViewGroup getLlContainer() {
        return this.o;
    }

    public final long getMDuration() {
        return this.v;
    }

    public final boolean getMIsPlayAnim() {
        return this.u;
    }

    @NotNull
    public final com.yy.hiyo.tools.revenue.roomfloatmsg.a getMUiCallback() {
        return this.d;
    }

    public final boolean getStartDelaying() {
        return this.n;
    }

    public final float getTrans() {
        return this.m;
    }

    public final float getTranslationWidth() {
        return this.k;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r6) {
        Integer r0 = null;
        if (r6 == null) goto L5;
        Integer r1 = Integer.valueOf(r6.getAction());
    L7:
        if (r1 == null) goto L14;
        if (r1.intValue() != 0) goto L14;
        this.p = (int) r6.getRawY();
        this.q = (int) r6.getRawX();
        this.j = 0;
    L12:
        boolean r2 = false;
    L26:
        if (r6 == null) goto L28;
        this.i = r6.getX();
    L28:
        if (r6 == null) goto L30;
        this.h = r6.getY();
    L30:
        StringBuilder r3 = new StringBuilder();
        r3.append("isIntercept ");
        r3.append(r2);
        r3.append(" action ");
        if (r6 == null) goto L33;
        r0 = Integer.valueOf(r6.getAction());
    L33:
        r3.append(r0);
        com.yy.base.logger.m.b("BaseFloatMsgView", r3.toString(), new Object[0]);
        return r2;
    L14:
        if (r1 == null) goto L23;
        if (r1.intValue() != 2) goto L23;
        if (this.j != 0) goto L21;
        this.j = y3((int) r6.getRawX(), (int) r6.getRawY());
        goto L12
    L21:
        r2 = z3(r6);
    L23:
        if (r1 == null) goto L12;
        r1.intValue();
        goto L12
    L5:
        r1 = null;
        goto L7
    }

    @Override // android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r5) {
        if (this.u == true) goto L25;
        if (r5 == null) goto L25;
        int r0 = r5.getAction();
        if (r0 == 0) goto L23;
        if (r0 == 1) goto L22;
        if (r0 != 2) goto L12;
        int r1 = (int) r5.getRawX();
        int r6 = (int) r5.getRawY();
        int r3 = this.t;
        if (r3 != 0) goto L19;
        this.t = y3(r1, r6);
    L24:
        return true;
    L19:
        if (r3 != 1) goto L24;
        int r2 = r1 - this.q;
        this.r = r2;
        scrollTo(-r2, 0);
        goto L24
    L12:
        if (r0 != 3) goto L14;
        return true;
    L14:
        return N3();
    L22:
        return N3();
    L23:
        this.r = 0;
        this.t = 0;
        this.p = (int) r5.getRawY();
        this.q = (int) r5.getRawX();
    L25:
        return false;
    }

    public final void setChannelId(@Nullable String r1) {
        this.g = r1;
    }

    public final void setDelayRunnable(@NotNull Runnable r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.w = r2;
    }

    public final void setDuration(long r1) {
        this.v = r1;
    }

    public final void setFloatMsgInfo(@NotNull com.yy.appbase.roomfloat.a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void setLlContainer(@Nullable ViewGroup r1) {
        this.o = r1;
    }

    public final void setMDuration(long r1) {
        this.v = r1;
    }

    public final void setMIsPlayAnim(boolean r1) {
        this.u = r1;
    }

    public final void setMUiCallback(@NotNull com.yy.hiyo.tools.revenue.roomfloatmsg.a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void setStartDelaying(boolean r1) {
        this.n = r1;
    }

    public final void setTrans(float r1) {
        this.m = r1;
    }

    public final void setTranslationWidth(float r1) {
        this.k = r1;
    }

    public void show() {
        com.yy.hiyo.channel.cbase.channelhiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r1 = this.f.u();
        String r2 = "";
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        String r3 = this.f.t();
        if (r3 == null) goto L9;
        r2 = r3;
    L9:
        r0.c0(r1, r2);
    }

    public void u3() {
        com.yy.hiyo.channel.cbase.channelhiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r1 = this.f.u();
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        r0.b0(r1);
    }

    public final void w3(@NotNull YYTextView r14, @NotNull String r15) {
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r15, "defaultColor");
        List<com.yy.appbase.roomfloat.a.c> r0 = this.f.w();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        r14.setText(this.f.d());
    L11:
        SpannableStringBuilder r2 = new SpannableStringBuilder(this.f.d());
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        Resources r4 = r14.getResources();
        Intrinsics.checkNotNullExpressionValue(r4, "content.resources");
        com.yy.weight.utils.f r11 = new com.yy.weight.utils.f(r3, r4);
        List<com.yy.appbase.roomfloat.a.c> r5 = this.f.w();
        Intrinsics.e(r5);
        Iterator<com.yy.appbase.roomfloat.a.c> r12 = r5.iterator();
    L13:
        if (r12.hasNext() == false) goto L30;
        com.yy.appbase.roomfloat.a.c r6 = r12.next();
        if (r6.c() == 0) goto L16;
        if (r6.c() != 1) goto L13;
        com.yy.weight.utils.f.n(r11, r6.b(), r2, r6.d(), r14, false, 16, null);
        goto L13
    L16:
        String r7 = r6.b();
        String r8 = r6.d();
        String r9 = r6.a();
        if (r9 != null) goto L19;
    L22:
        boolean r10 = true;
    L23:
        if (r10 == false) goto L25;
        String r13 = r15;
    L26:
        r11.r(r7, r8, r13, r2);
        goto L13
    L25:
        r13 = r6.a();
        goto L26
    L19:
        if (r9.length() == 0) goto L22;
        r10 = false;
        goto L23
    L30:
        r14.setText(r2);
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }
}
