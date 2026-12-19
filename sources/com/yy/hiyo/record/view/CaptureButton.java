package com.yy.hiyo.record.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.animation.LinearInterpolator;
import com.yy.base.ani.h;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.hook.f;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class CaptureButton extends SurfaceView implements SurfaceHolder.Callback {

    @NotNull
    public static final a o = null;
    private boolean a;
    private boolean b;
    private int c;
    private boolean d;

    @Nullable
    private ValueAnimator f;

    @NotNull
    private b g;
    private int h;

    @Nullable
    private c i;
    private Handler j;
    private HandlerThread k;
    private Handler l;
    private HandlerThread m;
    private d n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {
        private final int a;
        private final int b;

        public b(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        public final int a() {
            return this.b;
        }

        public final int b() {
            return this.a;
        }
    }

    public interface c {
        void a(int r1, boolean r2);
    }

    public static final class d extends Thread {

        @NotNull
        private final SurfaceHolder a;

        @NotNull
        private final RectF b;

        @NotNull
        private final Paint c;

        @NotNull
        private final Paint d;
        private final int f;
        private final int g;
        private final int h;
        private final int i;

        @NotNull
        private final WeakReference<SurfaceHolder> j;

        @NotNull
        private final Object k;
        private boolean l;
        private int m;

        public d(@NotNull SurfaceHolder r7) {
            Intrinsics.checkNotNullParameter(r7, "holder");
            super("\u200bcom.yy.hiyo.record.view.CaptureButton$SurfaceDrawThread");
            this.a = r7;
            this.b = new RectF();
            Paint r0 = new Paint();
            this.c = r0;
            Paint r1 = new Paint();
            this.d = r1;
            int r2 = i.e("#FF0000");
            this.f = r2;
            int r3 = i.e("#FFFFFF");
            this.g = r3;
            int r4 = w0.d(2.0f);
            this.h = r4;
            this.i = w0.d(1.0f);
            this.k = new Object();
            r0.setAntiAlias(true);
            r0.setColor(r2);
            r0.setStyle(Paint.Style.FILL);
            r1.setAntiAlias(true);
            r1.setColor(r3);
            r1.setStyle(Paint.Style.STROKE);
            r1.setStrokeWidth(r4);
            this.j = new WeakReference(r7);
            this.l = true;
        }

        private final int a(int r2, int r3, int r4, int r5) {
            return (r2 + Math.round((((r3 - r2) * 1.0f) * r5) / r4)) * this.i;
        }

        public final void b() {
            Object r0 = this.k;
            monitor-enter(r0);
            this.k.notify();     // Catch: Throwable -> L6 IllegalMonitorStateException -> L8
        L10:
            Unit r1 = Unit.a;     // Catch: Throwable -> L6
            monitor-exit(r0);
            return;
        L6:
            th = move-exception;
            throw th;
        L8:
            e = move-exception;
            e.printStackTrace();     // Catch: Throwable -> L6
            goto L10
        }

        public final void c(int r1) {
            this.m = r1;
            b();
        }

        public final void d(boolean r1) {
            this.l = r1;
            b();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        @SuppressLint({"LoopUsage"})
        public void run() {
            super.run();
        L4:
            if (this.l == false) goto L134;
            Canvas r2 = null;
            SurfaceHolder r3 = this.j.get();     // Catch: Throwable -> L103 Exception -> L105
            if (r3 == null) goto L89;
            monitor-enter(r3);     // Catch: Throwable -> L103 Exception -> L105
            r2 = r3.lockCanvas();     // Catch: Throwable -> L86
            if (r2 == null) goto L12;
            int r4 = r2.getWidth();     // Catch: Throwable -> L86
        L13:
            if (r2 == null) goto L15;
            int r5 = r2.getHeight();     // Catch: Throwable -> L86
        L16:
            if (r2 == null) goto L18;
            r2.drawColor(0, PorterDuff.Mode.CLEAR);     // Catch: Throwable -> L86
        L18:
            int r7 = this.m;     // Catch: Throwable -> L86
            if (r7 < 0) goto L23;
            if (r7 > 6) goto L23;
            int r8 = a(47, 59, 6, r7);     // Catch: Throwable -> L86
            int r9 = a(39, 22, 6, this.m);     // Catch: Throwable -> L86
            int r10 = a(20, 7, 6, this.m);     // Catch: Throwable -> L86
        L27:
            boolean r6 = true;
        L28:
            float r11 = 1.0f;
        L65:
            if (r6 == false) goto L66;
            this.c.setAlpha((int) (255 * r11));     // Catch: Throwable -> L86
            float r0 = r4;
            float r12 = (r0 / (this.i * 77.0f)) * 0.7f;     // Catch: Throwable -> L86
            int r13 = (int) (r8 * r12);     // Catch: Throwable -> L86
            int r14 = (int) (r9 * r12);     // Catch: Throwable -> L86
            int r15 = (int) (r10 * r12);     // Catch: Throwable -> L86
            float r16 = this.h * r12;     // Catch: Throwable -> L86
            this.d.setStrokeWidth(r16);     // Catch: Throwable -> L86
            if (r2 == null) goto L79;
            r2.drawCircle(r0 / 2.0f, r5 / 2.0f, (r13 / 2.0f) + (r16 / 2.0f), this.d);     // Catch: Throwable -> L86
        L79:
            if (r14 == 0) goto L83;
            float r1 = r0 / 2.0f;     // Catch: Throwable -> L86
            float r17 = r14 / 2.0f;     // Catch: Throwable -> L86
            float r18 = r5 / 2.0f;     // Catch: Throwable -> L86
            this.b.set(r1 - r17, r18 - r17, r1 + r17, r18 + r17);     // Catch: Throwable -> L86
            if (r2 == null) goto L83;
            float r19 = r15;
            r2.drawRoundRect(this.b, r19, r19, this.c);     // Catch: Throwable -> L86
        L83:
            m.w("CaptureButton", "draw keyframe = " + this.m, new Object[0]);     // Catch: Throwable -> L86
            Unit r20 = Unit.a;     // Catch: Throwable -> L86
            monitor-exit(r3);     // Catch: Throwable -> L103 Exception -> L105
            goto L89
        L66:
            monitor-exit(r3);     // Catch: Throwable -> L103 Exception -> L105
            if (r2 == null) goto L71;
            SurfaceHolder r21 = this.j.get();
            if (r21 == null) goto L71;
            r21.unlockCanvasAndPost(r2);
        L71:
            Object r22 = this.k;
            monitor-enter(r22);
            this.k.wait();
            Unit r23 = Unit.a;
            monitor-exit(r22);
            return;
        L23:
            if (r7 < 7) goto L30;
            if (r7 > 16) goto L30;
            r8 = a(59, 51, 9, r7 - 7);     // Catch: Throwable -> L86
            int r24 = this.i;     // Catch: Throwable -> L86
        L26:
            r9 = r24 * 22;     // Catch: Throwable -> L86
            r10 = r24 * 7;     // Catch: Throwable -> L86
        L30:
            if (r7 < 16) goto L33;
            if (r7 > 26) goto L33;
            r8 = a(51, 59, 9, r7 - 16);     // Catch: Throwable -> L86
            r24 = this.i;     // Catch: Throwable -> L86
        L33:
            if (r7 < 26) goto L38;
            if (r7 > 30) goto L38;
            r24 = this.i;     // Catch: Throwable -> L86
            r8 = r24 * 59;     // Catch: Throwable -> L86
        L38:
            if (r7 < 31) goto L45;
            if (r7 > 34) goto L45;
            r6 = false;
        L42:
            r8 = 0;
        L43:
            r10 = 0;
            r9 = 0;
        L45:
            if (r7 < 35) goto L49;
            if (r7 > 41) goto L49;
            r8 = a(47, 59, 6, r7 - 35);     // Catch: Throwable -> L86
            r9 = a(39, 22, 6, this.m - 35);     // Catch: Throwable -> L86
            r10 = a(20, 7, 6, this.m - 35);     // Catch: Throwable -> L86
        L49:
            if (r7 < 41) goto L53;
            if (r7 > 48) goto L53;
            r8 = a(59, 73, 7, r7 - 41);     // Catch: Throwable -> L86
            r9 = a(22, 0, 7, this.m - 41);     // Catch: Throwable -> L86
            int r25 = a(7, 0, 7, this.m - 41);     // Catch: Throwable -> L86
            r11 = 1.0f - ((this.m - 41) / 7.0f);     // Catch: Throwable -> L86
            r10 = r25;
            r6 = true;
        L53:
            if (r7 < 48) goto L58;
            if (r7 > 57) goto L58;
            r8 = a(73, 59, 9, r7 - 48);     // Catch: Throwable -> L86
        L56:
            r6 = true;
        L58:
            if (r7 < 57) goto L61;
            if (r7 > 67) goto L61;
            r8 = a(59, 73, 9, r7 - 57);     // Catch: Throwable -> L86
        L61:
            if (r7 >= 67) goto L63;
            r6 = true;
            goto L42
        L63:
            r8 = this.i * 73;
            goto L56
        L15:
            r5 = 0;
            goto L16
        L12:
            r4 = 0;
        L86:
            th = move-exception;
            throw th;     // Catch: Throwable -> L103 Exception -> L105
        L89:
            if (r2 != null) goto L145;
        L93:
            Object r26 = this.k;     // Catch: Exception -> L101
            monitor-enter(r26);     // Catch: Exception -> L101
            this.k.wait();     // Catch: Throwable -> L98
            Unit r27 = Unit.a;     // Catch: Throwable -> L98
        L96:
            monitor-exit(r26);     // Catch: Exception -> L101
        L98:
            th = move-exception;
            throw th;     // Catch: Exception -> L101
        L101:
            e = move-exception;
            e.printStackTrace();
            goto L4
        L145:
            SurfaceHolder r28 = this.j.get();     // Catch: Exception -> L101
            if (r28 == null) goto L93;
            r28.unlockCanvasAndPost(r2);     // Catch: Exception -> L101
        L105:
            e = move-exception;
            e.printStackTrace();     // Catch: Throwable -> L103
            if (0 == 0) goto L112;
            SurfaceHolder r29 = this.j.get();     // Catch: Exception -> L101
            if (r29 == null) goto L112;
            r29.unlockCanvasAndPost(null);     // Catch: Exception -> L101
        L112:
            monitor-enter(this.k);     // Catch: Exception -> L101
            this.k.wait();     // Catch: Throwable -> L116
            Unit r30 = Unit.a;     // Catch: Throwable -> L116
        L116:
            th = move-exception;
            throw th;     // Catch: Exception -> L101
        L103:
            th = move-exception;
            if (0 == 0) goto L124;
            SurfaceHolder r31 = this.j.get();     // Catch: Exception -> L131
            if (r31 == null) goto L124;
            r31.unlockCanvasAndPost(null);     // Catch: Exception -> L131
        L131:
            e = move-exception;
            e.printStackTrace();
            throw th;
        L124:
            monitor-enter(this.k);     // Catch: Exception -> L131
            this.k.wait();     // Catch: Throwable -> L128
            Unit r32 = Unit.a;     // Catch: Throwable -> L128
        L154:
            throw th;
        L128:
            th = move-exception;
            throw th;     // Catch: Exception -> L131
        }
    }

    public static final class e implements Animator.AnimatorListener {
        final /* synthetic */ CaptureButton a;
        final /* synthetic */ boolean b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        e(CaptureButton r1, boolean r2, int r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            CaptureButton.d(this.a, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            CaptureButton.d(this.a, false);
            if (this.a.getFillAfter() == true) goto L5;
            return;
        L5:
            if (this.b == false) goto L7;
            CaptureButton r3 = this.a;
            int r0 = this.c;
        L8:
            r3.setCurrentFrame(r0);
            return;
        L7:
            r3 = this.a;
            r0 = this.d;
            goto L8
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            CaptureButton.d(this.a, true);
        }
    }

    static {
        o = new a(null);
    }

    @JvmOverloads
    public CaptureButton(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public CaptureButton(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.b = true;
        this.g = new b(0, 0);
        setZOrderOnTop(true);
        getHolder().setFormat(-3);
        getHolder().addCallback(this);
    }

    public /* synthetic */ CaptureButton(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void a(CaptureButton r0) {
        i(r0);
    }

    public static /* synthetic */ void b(CaptureButton r0, boolean r1, ValueAnimator r2) {
        g(r0, r1, r2);
    }

    public static /* synthetic */ void c(CaptureButton r0, b r1, boolean r2) {
        f(r0, r1, r2);
    }

    public static final /* synthetic */ void d(CaptureButton r0, boolean r1) {
        r0.d = r1;
    }

    private static final void f(final CaptureButton r8, b r9, final boolean r10) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$drawRange");
        ValueAnimator r0 = r8.f;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        ValueAnimator r1 = r8.f;
        if (r1 == null) goto L8;
        r1.removeAllListeners();
    L8:
        ValueAnimator r2 = r8.f;
        if (r2 == null) goto L11;
        r2.removeAllUpdateListeners();
    L11:
        r8.g = r9;
        r8.a = r10;
        int r3 = r9.b();
        int r4 = (r9.b() + r9.a()) - 1;
        if (r3 <= r4) goto L15;
        r4 = r3;
    L15:
        ValueAnimator r5 = h.ofInt(new int[]{r9.b(), r4});
        r8.f = r5;
        com.yy.base.ani.a.c(r5, r8, "");
        ValueAnimator r6 = r8.f;
        if (r6 == null) goto L19;
        r6.setInterpolator(new LinearInterpolator());
    L19:
        ValueAnimator r7 = r8.f;
        if (r7 == null) goto L23;
        r7.setDuration(((r4 - r3) + 1) * 33);
    L23:
        ValueAnimator r11 = r8.f;
        if (r11 == null) goto L31;
        int r12 = r8.c;
        if (r12 > 0) goto L29;
        int r13 = 99999;
    L30:
        r11.setRepeatCount(r13);
        goto L31
    L29:
        r13 = r12 - 1;
    L31:
        StringBuilder r14 = new StringBuilder();
        r14.append("draw frame, from ");
        r14.append(r3);
        r14.append(" to ");
        r14.append(r4);
        r14.append(" , reverse = ");
        r14.append(r10);
        r14.append(", duration = ");
        ValueAnimator r15 = r8.f;
        if (r15 == null) goto L34;
        Long r16 = Long.valueOf(r15.getDuration());
    L35:
        r14.append(r16);
        r14.append(", range location = ");
        r14.append(r9.b());
        r14.append(", \" +\n            \"range = ");
        r14.append(r9.a());
        m.w("CaptureButton", r14.toString(), new Object[0]);
        ValueAnimator r17 = r8.f;
        if (r17 == null) goto L38;
        r17.addUpdateListener(new com.yy.hiyo.record.view.c(r8, r10));
    L38:
        ValueAnimator r18 = r8.f;
        if (r18 == null) goto L41;
        r18.addListener(new e(r8, r10, r3, r4));
    L41:
        ValueAnimator r19 = r8.f;
        if (r10 == false) goto L45;
        if (r19 == null) goto L48;
        r19.reverse();
        return;
    L48:
        return;
    L45:
        if (r19 == null) goto L50;
        r19.start();
        return;
    L50:
        return;
    L34:
        r16 = null;
        goto L35
    }

    private static final void g(CaptureButton r2, boolean r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r4, "it");
        Object r5 = r4.getAnimatedValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Int");
        int r6 = ((Integer) r5).intValue();
        if (r2.h == r6) goto L12;
        r2.h = r6;
        m.w("CaptureButton", "update frame listener = " + r2.h, new Object[0]);
        c r7 = r2.i;
        if (r7 == null) goto L7;
        r7.a(r2.h, r3);
    L7:
        d r8 = r2.n;
        if (r8 != null) goto L10;
        Intrinsics.x("surfaceThread");
        r8 = null;
    L10:
        r8.c(r2.h);
        return;
    }

    private static final void i(CaptureButton r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.w("CaptureButton", "stop animation", new Object[0]);
        ValueAnimator r0 = r3.f;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        ValueAnimator r1 = r3.f;
        if (r1 == null) goto L8;
        r1.removeAllListeners();
    L8:
        ValueAnimator r4 = r3.f;
        if (r4 == null) goto L12;
        r4.removeAllUpdateListeners();
        return;
    }

    public final void e(@NotNull final b r3, final boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "drawRange");
        Handler r0 = this.j;
        if (r0 != null) goto L5;
        Intrinsics.x("animatorHandler");
        r0 = null;
    L5:
        r0.post(new com.yy.hiyo.record.view.b(this, r3, r4));
    }

    public final int getCurrentFrame() {
        return this.h;
    }

    @Nullable
    public final c getDrawListener() {
        return this.i;
    }

    public final boolean getFillAfter() {
        return this.b;
    }

    public final int getLoops() {
        return this.c;
    }

    public final void h() {
        Handler r0 = this.j;
        if (r0 != null) goto L5;
        Intrinsics.x("animatorHandler");
        r0 = null;
    L5:
        r0.post(new com.yy.hiyo.record.view.a(this));
    }

    public final void setCurrentFrame(int r1) {
        this.h = r1;
    }

    public final void setDrawListener(@Nullable c r1) {
        this.i = r1;
    }

    public final void setFillAfter(boolean r1) {
        this.b = r1;
    }

    public final void setLoops(int r1) {
        this.c = r1;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(@NotNull SurfaceHolder r1, int r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "p0");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(@NotNull SurfaceHolder r7) {
        Intrinsics.checkNotNullParameter(r7, "p0");
        m.w("CaptureButton", " animation and surfaceCreated", new Object[0]);
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("animator thread", "\u200bcom.yy.hiyo.record.view.CaptureButton", "com.yy.hiyo.record.view.CaptureButton#surfaceCreated");
        this.k = r0;
        f.h(r0, "\u200bcom.yy.hiyo.record.view.CaptureButton").start();
        HandlerThread r2 = this.k;
        d r5 = null;
        if (r2 != null) goto L5;
        Intrinsics.x("animatorThreadHandler");
        r2 = null;
    L5:
        this.j = new Handler(r2.getLooper());
        com.yy.base.taskexecutor.hook.b r1 = new com.yy.base.taskexecutor.hook.b("surface draw thread", "\u200bcom.yy.hiyo.record.view.CaptureButton", "com.yy.hiyo.record.view.CaptureButton#surfaceCreated");
        this.m = r1;
        f.h(r1, "\u200bcom.yy.hiyo.record.view.CaptureButton").start();
        HandlerThread r3 = this.m;
        if (r3 != null) goto L8;
        Intrinsics.x("surfaceThreadHandler");
        r3 = null;
    L8:
        this.l = new Handler(r3.getLooper());
        SurfaceHolder r4 = getHolder();
        if (r4 == null) goto L19;
        m.w("CaptureButton", " holder and SurfaceDrawThread start", new Object[0]);
        this.n = new d(r4);
        Handler r8 = this.l;
        if (r8 != null) goto L13;
        Intrinsics.x("surfaceHandler");
        r8 = null;
    L13:
        d r6 = this.n;
        if (r6 != null) goto L16;
        Intrinsics.x("surfaceThread");
    L17:
        r8.post(r5);
        return;
    L16:
        r5 = r6;
        goto L17
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(@NotNull SurfaceHolder r4) {
        Intrinsics.checkNotNullParameter(r4, "p0");
        m.w("CaptureButton", "stop animation and distroyed", new Object[0]);
        h();
        d r0 = this.n;
        HandlerThread r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("surfaceThread");
        r0 = null;
    L5:
        r0.d(false);
        d r5 = this.n;     // Catch: InterruptedException -> L11
        if (r5 != null) goto L9;
        Intrinsics.x("surfaceThread");     // Catch: InterruptedException -> L11
        r5 = null;
    L9:
        r5.join();     // Catch: InterruptedException -> L11
    L13:
        HandlerThread r6 = this.m;
        if (r6 != null) goto L16;
        Intrinsics.x("surfaceThreadHandler");
        r6 = null;
    L16:
        r6.quitSafely();
        HandlerThread r7 = this.k;
        if (r7 != null) goto L19;
        Intrinsics.x("animatorThreadHandler");
    L20:
        r2.quitSafely();
        return;
    L19:
        r2 = r7;
    L11:
        e = move-exception;
        e.printStackTrace();
        goto L13
    }
}
