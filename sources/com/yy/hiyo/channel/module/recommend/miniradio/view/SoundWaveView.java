package com.yy.hiyo.channel.module.recommend.miniradio.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.ani.h;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class SoundWaveView extends YYView {

    @NotNull
    public static final a u = null;
    private static final int v = 0;
    private int f;
    private int g;
    private int h;

    @Nullable
    private Paint i;

    @Nullable
    private Random j;
    private float k;
    private float l;
    private int m;

    @Nullable
    private List<b> n;

    @NotNull
    private final int[] o;

    @NotNull
    private final int[] p;

    @NotNull
    private final float[] q;
    private boolean r;
    private boolean s;

    @NotNull
    private final c t;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public final class b {
        private boolean a;
        private int b;
        private int c;
        private int d;
        private double e;
        private double f;
        private float g;
        private int h;
        private int i;

        @Nullable
        private Paint j;
        final /* synthetic */ SoundWaveView k;

        public b(SoundWaveView r2, int r3) {
            this.k = r2;
            if (SoundWaveView.m(r2) == true) goto L5;
            float r4 = 2.0f;
        L9:
            this.g = r4;
            SoundWaveView.n(r2, r2.getMeasuredHeight());
            SoundWaveView.o(r2, r2.getMeasuredWidth());
            h();
            return;
        L5:
            if ((r3 % 2) != 0) goto L7;
            r4 = 4.0f;
            goto L9
        L7:
            r4 = 1.3333334f;
            goto L9
        }

        private final void a(Canvas r25) {
            Path r2 = new Path();
            Path r3 = new Path();
            r2.moveTo(SoundWaveView.g(this.k) / 4.0f, SoundWaveView.e(this.k) / 2.0f);
            r3.moveTo(SoundWaveView.g(this.k) / 4.0f, SoundWaveView.e(this.k) / 2.0f);
            double r8 = ((double) (SoundWaveView.g(this.k) / this.g)) + (((double) ((-SoundWaveView.g(this.k)) / 6.0f)) + (this.e * ((double) (SoundWaveView.g(this.k) / 3.0f))));
            double r6 = SoundWaveView.e(this.k) / 2.0f;
            double r12 = -1.0d;
            double r14 = 0.0d;
        L4:
            if (r12 > 1.0d) goto L16;
            double r18 = r6;
            double r10 = ((((double) this.c) * r12) * ((double) SoundWaveView.j(this.k))) + r8;
            double r4 = c(r12) * ((double) this.h);
            double r7 = r18 + r4;
            if (r14 <= 0.0d) goto L8;
        L11:
            double r9 = SoundWaveView.g(this.k) / 4.0f;
        L13:
            if (r7 <= 0.1d) goto L15;
            float r11 = (float) r10;
            r2.lineTo(r11, (float) r7);
            r3.lineTo(r11, (float) (((double) ((float) r18)) - r4));
        L15:
            r12 = r12 + 0.02d;
            r14 = r9;
            r6 = r18;
            r8 = r8;
            goto L4
        L8:
            if (r10 > 0.0d) goto L11;
            r9 = r14;
            goto L13
        L16:
            Paint r5 = this.j;
            if (r5 == null) goto L20;
            r5.setColor(this.k.getResources().getColor(this.d));
        L20:
            Paint r13 = this.j;
            Intrinsics.e(r13);
            r25.drawPath(r2, r13);
            Paint r15 = this.j;
            Intrinsics.e(r15);
            r25.drawPath(r3, r15);
        }

        private final double c(double r7) {
            double r2 = 1;
            return (((double) SoundWaveView.k(this.k)) * (-1.0d)) * Math.pow(r2 / (Math.pow(this.f * Math.abs(r7), 2.0d) + r2), 2.0d);
        }

        public final void b(@NotNull Canvas r2, @Nullable Paint r3) {
            Intrinsics.checkNotNullParameter(r2, "canvas");
            this.j = r3;
            a(r2);
        }

        public final int d() {
            return this.i;
        }

        public final int e() {
            return this.b;
        }

        public final boolean f() {
            return this.a;
        }

        public final int g() {
            return this.h;
        }

        public final void h() {
            this.e = Math.random();
            if ((SoundWaveView.g(this.k) / 16) <= 0) goto L5;
            Random r0 = SoundWaveView.h(this.k);
            Intrinsics.e(r0);
            int r1 = r0.nextInt(SoundWaveView.g(this.k) / 16) + ((SoundWaveView.g(this.k) * 3) / 11);
        L6:
            this.c = r1;
            if ((SoundWaveView.f(this.k) / 6) <= 0) goto L24;
            double r4 = this.e;
            if (r4 > 0.2d) goto L12;
        L10:
            Random r2 = SoundWaveView.h(this.k);
            Intrinsics.e(r2);
            int r3 = r2.nextInt(SoundWaveView.f(this.k) / 6) + (SoundWaveView.f(this.k) / 5);
        L25:
            this.b = r3;
            this.f = 2.0d;
        L26:
            Random r5 = SoundWaveView.h(this.k);
            Intrinsics.e(r5);
            this.i = r5.nextInt(1000) + 700;
            int[] r6 = SoundWaveView.d(this.k);
            Random r7 = SoundWaveView.h(this.k);
            Intrinsics.e(r7);
            this.d = r6[r7.nextInt(3)];
            return;
        L12:
            if (r4 > 0.3d) goto L16;
        L13:
            Random r8 = SoundWaveView.h(this.k);
            Intrinsics.e(r8);
            int r9 = r8.nextInt(SoundWaveView.f(this.k) / 3);
            int r10 = SoundWaveView.f(this.k);
        L14:
            this.b = r9 + (r10 / 5);
            this.f = 3.0d;
            goto L26
        L16:
            if (r4 > 0.7d) goto L19;
            Random r11 = SoundWaveView.h(this.k);
            Intrinsics.e(r11);
            r9 = r11.nextInt(SoundWaveView.f(this.k) / 2);
            r10 = SoundWaveView.f(this.k) * 2;
            goto L14
        L19:
            if (r4 <= 0.8d) goto L13;
            if (r4 <= 0.8d) goto L26;
        L24:
            r3 = w0.d(10.0f);
            goto L25
        L5:
            r1 = w0.d(50.0f);
            goto L6
        }

        public final void i(boolean r1) {
            this.a = r1;
        }

        public final void j(int r1) {
            this.h = r1;
        }

        @NotNull
        public String toString() {
            return "Wave{maxHight=" + this.b + ", maxWidth=" + this.c + ", color=" + this.d + ", amplitude=" + SoundWaveView.k(this.k) + ", seed=" + this.e + ", mOpenClass=" + this.f + ", paint=" + this.j + '}';
        }
    }

    public static final class c extends Handler {
        final /* synthetic */ SoundWaveView a;

        c(SoundWaveView r1) {
            this.a = r1;
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            super.handleMessage(r2);
            if (r2.what == 1) goto L5;
            return;
        L5:
            if (this.a.getRunning() == true) goto L9;
            this.a.setRunning(true);
            SoundWaveView.c(this.a);
            SoundWaveView r3 = this.a;
            r3.p(SoundWaveView.i(r3));
            this.a.postInvalidate();
            return;
        }
    }

    public static final class d extends AnimatorListenerAdapter {
        final /* synthetic */ SoundWaveView a;
        final /* synthetic */ b b;

        d(SoundWaveView r1, b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            if (this.a.getRunning() == true) goto L5;
            return;
        L5:
            if (this.b.f() == false) goto L9;
            this.b.h();
            SoundWaveView.l(this.a, this.b);
            return;
        }
    }

    static {
        u = new a(null);
        v = 15;
    }

    @JvmOverloads
    public SoundWaveView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public SoundWaveView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.k = 0.3f;
        this.l = 1.0f;
        this.o = new int[]{R.color.color_green, R.color.color_blue, R.color.color_0bd68b};
        this.p = new int[]{-15658735, -1, -1, -15658735};
        this.q = new float[]{0.0f, 0.1f, 0.9f, 1.0f};
        this.t = new c(this);
        s();
    }

    public /* synthetic */ SoundWaveView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void b(b r0, ValueAnimator r1) {
        u(r0, r1);
    }

    public static final /* synthetic */ void c(SoundWaveView r0) {
        r0.q();
    }

    public static final /* synthetic */ int[] d(SoundWaveView r0) {
        return r0.o;
    }

    public static final /* synthetic */ int e(SoundWaveView r0) {
        return r0.g;
    }

    public static final /* synthetic */ int f(SoundWaveView r0) {
        return r0.h;
    }

    public static final /* synthetic */ int g(SoundWaveView r0) {
        return r0.f;
    }

    public static final /* synthetic */ Random h(SoundWaveView r0) {
        return r0.j;
    }

    public static final /* synthetic */ int i(SoundWaveView r0) {
        return r0.m;
    }

    public static final /* synthetic */ float j(SoundWaveView r0) {
        return r0.l;
    }

    public static final /* synthetic */ float k(SoundWaveView r0) {
        return r0.k;
    }

    public static final /* synthetic */ void l(SoundWaveView r0, b r1) {
        r0.t(r1);
    }

    public static final /* synthetic */ boolean m(SoundWaveView r0) {
        return r0.s;
    }

    public static final /* synthetic */ void n(SoundWaveView r0, int r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void o(SoundWaveView r0, int r1) {
        r0.f = r1;
    }

    private final void q() {
        int r1 = 0;
        if (r.f(this.n) == false) goto L7;
        this.n = new ArrayList();
        int r0 = v;
    L5:
        if (r1 >= r0) goto L13;
        b r2 = new b(this, r1);
        t(r2);
        List<b> r3 = this.n;
        Intrinsics.e(r3);
        r3.add(r2);
        r1 = r1 + 1;
        goto L5
    L13:
        return;
    L7:
        int r4 = v;
    L8:
        if (r1 >= r4) goto L18;
        b r5 = new b(this, r1);
        t(r5);
        List<b> r6 = this.n;
        Intrinsics.e(r6);
        if (r1 >= r6.size()) goto L12;
        List<b> r7 = this.n;
        Intrinsics.e(r7);
        r7.set(r1, r5);
    L12:
        r1 = r1 + 1;
        goto L8
    }

    private final void r(Canvas r11) {
        r11.save();
        int r0 = this.f;
        LinearGradient r8 = new LinearGradient(r0 / 40.0f, 0.0f, (r0 * 39) / 40.0f, 0.0f, this.p, this.q, Shader.TileMode.MIRROR);
        Paint r1 = this.i;
        Intrinsics.e(r1);
        r1.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        Paint r2 = this.i;
        Intrinsics.e(r2);
        r2.setShader(r8);
        Paint r3 = this.i;
        Intrinsics.e(r3);
        r3.setStrokeWidth(2.0f);
        int r4 = this.f;
        int r5 = this.g;
        Paint r9 = this.i;
        Intrinsics.e(r9);
        r11.drawLine(r4 / 40.0f, r5 / 2.0f, (r4 * 39) / 40.0f, r5 / 2.0f, r9);
        Paint r6 = this.i;
        Intrinsics.e(r6);
        r6.setXfermode(null);
        Paint r7 = this.i;
        Intrinsics.e(r7);
        r7.setShader(null);
        Paint r10 = this.i;
        Intrinsics.e(r10);
        r10.clearShadowLayer();
        r11.restore();
    }

    private final void s() {
        this.i = new Paint();
        this.j = new Random();
        this.n = new ArrayList();
        this.r = false;
        Paint r0 = this.i;
        Intrinsics.e(r0);
        r0.setAntiAlias(true);
        Paint r1 = this.i;
        Intrinsics.e(r1);
        r1.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
    }

    private final void t(final b r4) {
        ValueAnimator r0 = h.ofInt(new int[]{0, r4.e()});
        r0.setDuration(r4.d());
        r0.setInterpolator(new AccelerateDecelerateInterpolator());
        com.yy.base.ani.a.c(r0, this, "SoundWaveView");
        r0.addUpdateListener(new com.yy.hiyo.channel.module.recommend.miniradio.view.c(r4));
        r0.addListener(new d(this, r4));
        r0.start();
    }

    private static final void u(b r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "$waveBean");
        Intrinsics.checkNotNullParameter(r2, "animation");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Int");
        r1.j(((Integer) r3).intValue());
        if (r1.g() <= (r1.e() / 2)) goto L6;
        r1.j(r1.e() - r1.g());
        return;
    }

    public final boolean getRunning() {
        return this.r;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas r4) {
        Intrinsics.checkNotNullParameter(r4, "canvas");
        super.onDraw(r4);
        if (this.r == true) goto L5;
        return;
    L5:
        r(r4);
        Paint r0 = this.i;
        Intrinsics.e(r0);
        r0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
        List<b> r1 = this.n;
        Intrinsics.e(r1);
        Iterator<b> r2 = r1.iterator();
    L7:
        if (r2.hasNext() == false) goto L11;
        b r3 = r2.next();
        if (r3.f() == false) goto L7;
        r3.b(r4, this.i);
        goto L7
    L11:
        postInvalidateDelayed(50);
    }

    @Override // android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        this.g = getMeasuredHeight();
        this.f = getMeasuredWidth();
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.g = r2;
        this.f = r1;
        this.h = (r2 * 2) / 3;
    }

    public final void p(int r6) {
        List<b> r0 = this.n;
        Intrinsics.e(r0);
        int r1 = r0.size();
        if (r6 <= r1) goto L5;
        r6 = r1;
    L5:
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L17;
        if (r.f(this.n) == true) goto L23;
        List<b> r3 = this.n;
        Intrinsics.e(r3);
        if (r3.size() <= r2) goto L24;
        List<b> r4 = this.n;
        Intrinsics.e(r4);
        b r5 = r4.get(r2);
        if (r2 >= r6) goto L15;
        boolean r7 = true;
    L16:
        r5.i(r7);
        r2 = r2 + 1;
        goto L6
    L15:
        r7 = false;
        goto L16
    L24:
        return;
    L23:
        return;
    }

    public final void setRunning(boolean r1) {
        this.r = r1;
    }

    public final void setVolume(float r3) {
        if (r3 > 10.0f) goto L6;
        this.k = 0.1f;
        this.m = 5;
        this.l = 1.2f;
    L13:
        p(this.m);
        return;
    L6:
        if (r3 >= 40.0f) goto L9;
        this.k = 0.5f;
        this.m = 10;
        this.l = 1.0f;
        goto L13
    L9:
        if (r3 >= 60.0f) goto L11;
        this.k = 0.9f;
        int r4 = 15;
    L12:
        this.m = r4;
        goto L13
    L11:
        this.k = 1.2f;
        r4 = 20;
        goto L12
    }

    public final void v() {
        this.s = true;
        this.k = 1.0f;
        this.m = 8;
        this.l = 1.5f;
        p(8);
    }

    public final void w() {
        if (this.r == true) goto L6;
        this.t.sendEmptyMessage(1);
        return;
    }

    public final void x() {
        if (this.r == false) goto L6;
        this.r = false;
        this.m = 0;
        p(0);
        return;
    }
}
