package com.opensource.svgaplayer;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.live.party.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.collections.r;
import kotlin.collections.s0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public class SVGAImageView extends AppCompatImageView {

    @NotNull
    private final String a;
    private boolean b;
    private int c;
    private boolean d;
    private boolean f;

    @NotNull
    private FillMode g;

    @Nullable
    private e h;

    @Nullable
    private ValueAnimator i;

    @Nullable
    private f j;
    private boolean k;
    private boolean l;

    @NotNull
    private final a m;

    @NotNull
    private final b n;
    private int o;
    private int p;

    @NotNull
    private final List<Integer> q;
    private boolean r;

    public static final enum FillMode extends Enum<FillMode> {
        private static final /* synthetic */ FillMode[] $VALUES = null;
        public static final FillMode Backward = null;
        public static final FillMode Clear = null;
        public static final FillMode Forward = null;

        private static final /* synthetic */ FillMode[] $values() {
            return new FillMode[]{Backward, Forward, Clear};
        }

        static {
            Backward = new FillMode("Backward", 0);
            Forward = new FillMode("Forward", 1);
            Clear = new FillMode("Clear", 2);
            $VALUES = $values();
        }

        private FillMode(String r1, int r2) {
            super(r1, r2);
        }

        public static FillMode valueOf(String r1) {
            return (FillMode) Enum.valueOf(FillMode.class, r1);
        }

        public static FillMode[] values() {
            return (FillMode[]) $VALUES.clone();
        }
    }

    private static final class a implements Animator.AnimatorListener {

        @NotNull
        private final WeakReference<SVGAImageView> a;

        public a(@NotNull SVGAImageView r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
            this.a = new WeakReference(r2);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            SVGAImageView r0 = this.a.get();
            if (r0 == null) goto L6;
            r0.o(r2);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            SVGAImageView r0 = this.a.get();
            if (r0 == null) goto L6;
            r0.p(r2);
        L6:
            if (com.opensource.svgaplayer.d.l() == true) goto L8;
            return;
        L8:
            if (com.opensource.svgaplayer.d.a.p() == false) goto L20;
            SVGAImageView r3 = this.a.get();
            if (r3 == null) goto L21;
            h r4 = SVGAImageView.f(r3);
            if (r4 == null) goto L22;
            z r5 = r4.f();
            if (r5 == null) goto L23;
            com.opensource.svgaplayer.trace.d r6 = r5.x();
            if (r6 == null) goto L24;
            r6.d();
            return;
        L24:
            return;
        L23:
            return;
        L22:
            return;
        L21:
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            SVGAImageView r0 = this.a.get();
            if (r0 == null) goto L6;
            r0.q(r2);
        L6:
            if (com.opensource.svgaplayer.d.l() == true) goto L8;
            return;
        L8:
            if (com.opensource.svgaplayer.d.a.p() == false) goto L20;
            SVGAImageView r3 = this.a.get();
            if (r3 == null) goto L21;
            h r4 = SVGAImageView.f(r3);
            if (r4 == null) goto L22;
            z r5 = r4.f();
            if (r5 == null) goto L23;
            com.opensource.svgaplayer.trace.d r6 = r5.x();
            if (r6 == null) goto L24;
            r6.d();
            return;
        L24:
            return;
        L23:
            return;
        L22:
            return;
        L21:
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            SVGAImageView r0 = this.a.get();
            if (r0 == null) goto L6;
            r0.r(r2);
            return;
        }
    }

    private static final class b implements ValueAnimator.AnimatorUpdateListener {

        @NotNull
        private final WeakReference<SVGAImageView> a;

        public b(@NotNull SVGAImageView r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
            this.a = new WeakReference(r2);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NotNull ValueAnimator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            SVGAImageView r0 = this.a.get();
            if (r0 == null) goto L6;
            SVGAImageView.g(r0, r2);
            return;
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[FillMode.values().length];
            r0[FillMode.Backward.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[FillMode.Forward.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[FillMode.Clear.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final class d implements SVGAParser.b {
        final /* synthetic */ WeakReference<SVGAImageView> a;

        d(WeakReference<SVGAImageView> r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void a(@Nullable Throwable r1, @NotNull String r2) {
            SVGAParser.b.a.a(this, r1, r2);
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void b(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "videoItem");
            SVGAImageView r0 = this.a.get();
            if (r0 == null) goto L6;
            SVGAImageView.h(r0, r2);
            return;
        }

        @Override // com.opensource.svgaplayer.SVGAParser.b
        public void onError() {
        }
    }

    @JvmOverloads
    public SVGAImageView(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, null, 0, 6, null);
    }

    @JvmOverloads
    public SVGAImageView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public SVGAImageView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = "SVGAImageView";
        this.d = true;
        this.g = FillMode.Forward;
        this.k = true;
        this.l = true;
        this.m = new a(this);
        this.n = new b(this);
        this.q = new ArrayList();
        if (r3 == null) goto L6;
        n(r3);
        return;
    }

    public /* synthetic */ SVGAImageView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void B(final z r2) {
        post(new k(r2, this));
    }

    private final void D(com.opensource.svgaplayer.utils.d r2, boolean r3, boolean r4) {
        J(false);
        w(r2, r3);
        if (r4 == true) goto L5;
        return;
    L5:
        if (com.opensource.svgaplayer.d.n() == true) goto L7;
        return;
    L7:
        if (this.r == false) goto L19;
        com.opensource.svgaplayer.load.b r5 = com.opensource.svgaplayer.d.i();
        if (r5 == null) goto L20;
        h r6 = getSVGADrawable();
        if (r6 == null) goto L21;
        z r7 = r6.f();
        if (r7 == null) goto L22;
        r5.l(r7);
        return;
    L22:
        return;
    L21:
        return;
    L20:
        return;
    }

    private static final void E(z r2, SVGAImageView r3) {
        Intrinsics.checkNotNullParameter(r2, "$videoItem");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r2.K(r3.k);
        r3.setVideoItem(r2);
        h r4 = r3.getSVGADrawable();
        if (r4 == null) goto L7;
        ImageView.ScaleType r0 = r3.getScaleType();
        Intrinsics.checkNotNullExpressionValue(r0, "scaleType");
        r4.i(r0);
    L7:
        if (r3.l == false) goto L10;
        r3.A();
        return;
    }

    public static /* synthetic */ void e(z r0, SVGAImageView r1) {
        E(r0, r1);
    }

    public static final /* synthetic */ h f(SVGAImageView r0) {
        return r0.getSVGADrawable();
    }

    public static final /* synthetic */ void g(SVGAImageView r0, ValueAnimator r1) {
        r0.s(r1);
    }

    @Deprecated
    public static /* synthetic */ void getClearsAfterStop$annotations() {
    }

    private final h getSVGADrawable() {
        Drawable r0 = getDrawable();
        if ((r0 instanceof h) == true) goto L7;
        return null;
    L7:
        return (h) r0;
    }

    public static final /* synthetic */ void h(SVGAImageView r0, z r1) {
        r0.B(r1);
    }

    private final SVGAParser.b j(WeakReference<SVGAImageView> r2) {
        return new d(r2);
    }

    private final Set<Integer> k(int r7, int r8) {
        int r0 = r8 - r7;
        com.opensource.svgaplayer.d r1 = com.opensource.svgaplayer.d.a;
        a0 r2 = r1.s();
        if (r2 == null) goto L5;
        int r3 = r2.b();
    L6:
        if (r0 <= r3) goto L8;
        com.opensource.svgaplayer.utils.log.d.a(this.a, "Total frames: " + r0);
        a0 r4 = r1.s();
        if (r4 == null) goto L12;
        float r5 = r4.e();
    L13:
        a0 r6 = r1.s();
        if (r6 == null) goto L16;
        float r9 = r6.d();
    L17:
        a0 r10 = r1.s();
        if (r10 == null) goto L20;
        int r11 = r10.c();
    L22:
        if (com.opensource.svgaplayer.d.o() == false) goto L25;
        r5 = r5 * r11;
    L25:
        if (com.opensource.svgaplayer.d.o() == false) goto L27;
        r9 = r9 * r11;
    L27:
        float r12 = r0;
        int r13 = Random.Default.nextInt(kotlin.ranges.l.c((int) (r5 * r12), 1), kotlin.ranges.l.f((int) (r12 * r9), r0 - 2) + 1);
        LinkedHashSet r14 = new LinkedHashSet();
    L29:
        if (r14.size() >= r13) goto L34;
        int r15 = Random.Default.nextInt(r7 + 1, r8);
        if (r15 == r7) goto L29;
        if (r15 == r8) goto L29;
        r14.add(Integer.valueOf(r15));
        goto L29
    L34:
        return r14;
    L20:
        r11 = 2;
        goto L22
    L16:
        r9 = 0.2f;
        goto L17
    L12:
        r5 = 0.1f;
        goto L13
    L8:
        return s0.d();
    L5:
        r3 = 10;
        goto L6
    }

    private final double l() {
        double r0 = 1.0d;
        Class<?> r2 = Class.forName("android.animation.ValueAnimator");     // Catch: Exception -> L21
        Method r3 = r2.getDeclaredMethod("getDurationScale", new Class[0]);     // Catch: Exception -> L21
        if (r3 != null) goto L6;
        return 1.0d;
    L6:
        Object r4 = r3.invoke(r2, new Object[0]);     // Catch: Exception -> L21
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Float");     // Catch: Exception -> L21
        double r5 = ((Float) r4).floatValue();     // Catch: Exception -> L21
        if (r5 != 0.0d) goto L10;
        boolean r7 = true;
    L11:
        if (r7 == false) goto L28;
        Method r8 = r2.getDeclaredMethod("setDurationScale", new Class[]{Float.TYPE});     // Catch: Exception -> L18
        if (r8 != null) goto L15;
        return r5;
    L15:
        r8.setAccessible(true);     // Catch: Exception -> L18
        r8.invoke(r2, new Object[]{Float.valueOf(1.0f)});     // Catch: Exception -> L18
        com.opensource.svgaplayer.utils.log.d.e(this.a, "The animation duration scale has been reset to 1.0x, because you closed it on developer options.");     // Catch: Exception -> L21
        return 1.0d;
    L18:
        e = e;
        r0 = r5;
    L22:
        e.printStackTrace();
        return r0;
    L28:
        return r5;
    L10:
        r7 = false;
    L21:
        e = e;
        goto L22
    }

    private final void n(AttributeSet r4) {
        TypedArray r5 = getContext().getTheme().obtainStyledAttributes(r4, new int[]{R.attr.antiAlias, R.attr.autoPlay, R.attr.clearsAfterDetached, R.attr.clearsAfterStop, R.attr.fillMode, R.attr.loopCount, R.attr.source}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(r5, "context.theme.obtainStyl…able.SVGAImageView, 0, 0)");
        this.c = r5.getInt(5, 0);
        this.d = r5.getBoolean(3, true);
        this.f = r5.getBoolean(2, false);
        this.k = r5.getBoolean(0, true);
        this.l = r5.getBoolean(1, true);
        String r0 = r5.getString(4);
        if (r0 != null) goto L5;
    L20:
        String r1 = r5.getString(6);
        if (r1 == null) goto L23;
        u(r1);
    L23:
        r5.recycle();
        return;
    L5:
        switch(r0.hashCode()) {
            case 48: goto L16;
            case 49: goto L12;
            case 50: goto L8;
            default: goto L20;
        };
    L8:
        if (r0.equals("2") == false) goto L20;
        FillMode r2 = FillMode.Clear;
    L19:
        this.g = r2;
        goto L20
    L12:
        if (r0.equals("1") == false) goto L20;
        r2 = FillMode.Forward;
        goto L19
    L16:
        if (r0.equals("0") == false) goto L20;
        r2 = FillMode.Backward;
        goto L19
    }

    private final void s(ValueAnimator r6) {
        h r0 = getSVGADrawable();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r6 == null) goto L7;
        Object r7 = r6.getAnimatedValue();
    L8:
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Int");
        int r8 = ((Integer) r7).intValue();
        if ((!this.q.isEmpty()) == true) goto L11;
    L13:
        r0.h(r8);
        double r1 = ((double) (r0.d() + 1)) / ((double) r0.f().w());
        e r9 = this.h;
        if (r9 == null) goto L17;
        r9.b(r0.d(), r1);
        return;
    L17:
        return;
    L11:
        if (this.q.contains(Integer.valueOf(r8)) == false) goto L13;
        return;
    L7:
        r7 = null;
        goto L8
    }

    private final void t(z r4) {
        if (this.r == false) goto L5;
        return;
    L5:
        if (com.opensource.svgaplayer.d.n() == true) goto L7;
        return;
    L7:
        if (com.opensource.svgaplayer.d.i() != null) goto L9;
        return;
    L9:
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L12;
        com.opensource.svgaplayer.utils.log.d.e(this.a, "onResourceAcquired:  " + r4);
    L12:
        if (TextUtils.isEmpty(r4.A()) == true) goto L14;
        com.opensource.svgaplayer.load.b r0 = com.opensource.svgaplayer.d.i();
        if (r0 == null) goto L20;
        boolean r5 = r0.k(r4);
    L21:
        this.r = r5;
        return;
    L20:
        r5 = false;
        goto L21
    L14:
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L23;
        com.opensource.svgaplayer.utils.log.d.g(this.a, "onResourceAcquired:  videoItem uri is empty");
        return;
    }

    private final void u(String r8) {
        WeakReference<SVGAImageView> r0 = new WeakReference(this);
        SVGAParser r1 = new SVGAParser(getContext());
        z r5 = null;
        if (kotlin.text.h.P(r8, "http://", false, 2, null) == false) goto L5;
    L18:
        r1.N(r8);
        if (com.opensource.svgaplayer.d.n() == true) goto L21;
    L28:
        SVGAParser.w(r1, new URL(r8), j(r0), null, 4, null);
        return;
    L21:
        if (com.opensource.svgaplayer.d.i() == null) goto L28;
        com.opensource.svgaplayer.load.b r2 = com.opensource.svgaplayer.d.i();
        if (r2 == null) goto L25;
        r5 = r2.g(r8, 0, 0);
    L25:
        if (r5 == null) goto L28;
        B(r5);
        return;
    L5:
        if (kotlin.text.h.P(r8, "https://", false, 2, null) == true) goto L18;
        r1.N("file:///android_asset/" + r8);
        if (com.opensource.svgaplayer.d.n() == true) goto L10;
    L17:
        SVGAParser.n(r1, r8, j(r0), null, 4, null);
        return;
    L10:
        if (com.opensource.svgaplayer.d.i() == null) goto L17;
        com.opensource.svgaplayer.load.b r3 = com.opensource.svgaplayer.d.i();
        if (r3 == null) goto L14;
        r5 = r3.g("file:///android_asset/" + r8, 0, 0);
    L14:
        if (r5 == null) goto L17;
        B(r5);
    }

    private final void w(com.opensource.svgaplayer.utils.d r7, boolean r8) {
        com.opensource.svgaplayer.utils.log.d.e(this.a, "================ start animation ================");
        h r0 = getSVGADrawable();
        if (r0 != null) goto L5;
        return;
    L5:
        y();
        boolean r1 = false;
        if (r7 == null) goto L8;
        int r2 = r7.b();
    L9:
        this.o = Math.max(0, r2);
        z r3 = r0.f();
        int r4 = r3.w() - 1;
        if (r7 == null) goto L12;
        int r5 = r7.b();
    L13:
        if (r7 == null) goto L15;
        int r9 = r7.a();
    L16:
        int r10 = Math.min(r4, (r5 + r9) - 1);
        this.p = r10;
        ValueAnimator r11 = ValueAnimator.ofInt(new int[]{this.o, r10});
        r11.setInterpolator(new LinearInterpolator());
        this.q.clear();
        a0 r6 = com.opensource.svgaplayer.d.a.s();
        if (r6 != null) goto L19;
    L21:
        if (r1 == false) goto L23;
        this.q.addAll(z());
    L23:
        r11.setDuration((long) (((double) (((this.p - this.o) + 1) * (1000 / r3.s()))) / l()));
        int r12 = this.c;
        if (r12 > 0) goto L26;
        int r13 = 99999;
    L27:
        r11.setRepeatCount(r13);
        r11.addUpdateListener(this.n);
        r11.addListener(this.m);
        if (r8 == false) goto L30;
        r11.reverse();
    L31:
        this.i = r11;
        return;
    L30:
        r11.start();
        goto L31
    L26:
        r13 = r12 - 1;
        goto L27
    L19:
        if (r6.a() != true) goto L21;
        r1 = true;
        goto L21
    L15:
        r9 = Integer.MAX_VALUE;
        goto L16
    L12:
        r5 = 0;
        goto L13
    L8:
        r2 = 0;
        goto L9
    }

    private final void y() {
        h r0 = getSVGADrawable();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.g(false);
        ImageView.ScaleType r1 = getScaleType();
        Intrinsics.checkNotNullExpressionValue(r1, "scaleType");
        r0.i(r1);
    }

    private final List<Integer> z() {
        a0 r0 = com.opensource.svgaplayer.d.a.s();
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
        Set<Integer> r2 = k(this.o, this.p);
        com.opensource.svgaplayer.utils.log.d.g(this.a, "Skipping frames: " + r2);
        h r3 = getSVGADrawable();
        if (r3 == null) goto L14;
        int r4 = r3.f().w();
        ArrayList r5 = new ArrayList();
        Iterator<T> r6 = r2.iterator();
    L17:
        if (r6.hasNext() == false) goto L25;
        Object r7 = r6.next();
        int r8 = ((Number) r7).intValue();
        if (r8 < 0) goto L22;
        if (r8 >= r4) goto L22;
        boolean r9 = true;
    L23:
        if (r9 == false) goto L17;
        r5.add(r7);
    L22:
        r9 = false;
        goto L23
    L25:
        return r5;
    L14:
        return r.m();
    L10:
        return r.m();
    L5:
        if (r0.a() != true) goto L7;
        r1 = true;
        goto L8
    }

    public void A() {
        C(null, false);
    }

    public void C(@Nullable com.opensource.svgaplayer.utils.d r2, boolean r3) {
        D(r2, r3, false);
    }

    public void F() {
        D(null, false, true);
    }

    public void G(int r4, boolean r5) {
        v();
        h r0 = getSVGADrawable();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.h(r4);
        if (r5 == false) goto L11;
        A();
        ValueAnimator r6 = this.i;
        if (r6 == null) goto L12;
        r6.setCurrentPlayTime((long) (Math.max(0.0f, Math.min(1.0f, r4 / r0.f().w())) * r6.getDuration()));
        return;
    L12:
        return;
    }

    public void H(double r4, boolean r6) {
        Drawable r0 = getDrawable();
        if ((r0 instanceof h) == false) goto L5;
        h r1 = (h) r0;
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        int r5 = (int) (((double) r1.f().w()) * r4);
        if (r5 < r1.f().w()) goto L12;
        if (r5 <= 0) goto L12;
        r5 = r1.f().w() - 1;
    L12:
        G(r5, r6);
        return;
    L5:
        r1 = null;
        goto L6
    }

    public void I() {
        J(this.d);
    }

    public void J(boolean r2) {
        ValueAnimator r0 = this.i;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        ValueAnimator r1 = this.i;
        if (r1 == null) goto L8;
        r1.removeAllListeners();
    L8:
        ValueAnimator r3 = this.i;
        if (r3 == null) goto L11;
        r3.removeAllUpdateListeners();
    L11:
        h r4 = getSVGADrawable();
        if (r4 == null) goto L14;
        r4.j();
    L14:
        h r5 = getSVGADrawable();
        if (r5 == null) goto L18;
        r5.g(r2);
    L18:
        if (r2 == false) goto L23;
        h r6 = getSVGADrawable();
        if (r6 == null) goto L24;
        r6.b();
        return;
    L24:
        return;
    }

    @Nullable
    public final e getCallback() {
        return this.h;
    }

    public final boolean getClearsAfterStop() {
        return this.d;
    }

    @NotNull
    public final FillMode getFillMode() {
        return this.g;
    }

    public final int getLoops() {
        return this.c;
    }

    public final void i() {
        h r0 = getSVGADrawable();
        if (r0 == null) goto L6;
        r0.g(true);
    L6:
        h r1 = getSVGADrawable();
        if (r1 == null) goto L9;
        r1.a();
    L9:
        setImageDrawable(null);
    }

    public final boolean m() {
        return this.b;
    }

    public void o(@Nullable Animator r1) {
        this.b = false;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h r0 = getSVGADrawable();
        if (r0 == null) goto L10;
        z r1 = r0.f();
        if (r1 == null) goto L11;
        t(r1);
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L12;
        com.opensource.svgaplayer.utils.log.d.e(this.a, r1.A() + ":: onAttachedToWindow");
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        J(this.f);
        if (this.f == false) goto L5;
        i();
        return;
    L5:
        h r0 = getSVGADrawable();
        if (r0 == null) goto L10;
        r0.b();
        return;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@Nullable MotionEvent r8) {
        if (r8 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        h r3 = getSVGADrawable();
        if (r3 == null) goto L14;
        Iterator<Map.Entry<String, int[]>> r4 = r3.e().l().entrySet().iterator();
    L17:
        if (r4.hasNext() == false) goto L31;
        Map.Entry<String, int[]> r5 = r4.next();
        String r6 = r5.getKey();
        int[] r7 = r5.getValue();
        if (r8.getX() < r7[0]) goto L17;
        if (r8.getX() > r7[2]) goto L17;
        if (r8.getY() < r7[1]) goto L17;
        if (r8.getY() > r7[3]) goto L17;
        f r9 = this.j;
        if (r9 == null) goto L17;
        r9.a(r6);
        return true;
    L31:
        return super.onTouchEvent(r8);
    L14:
        return super.onTouchEvent(r8);
    L10:
        return super.onTouchEvent(r8);
    L5:
        if (r8.getAction() != 0) goto L7;
        r2 = true;
        goto L8
    }

    public void p(@Nullable Animator r4) {
        this.b = false;
        I();
        h r5 = getSVGADrawable();
        if (r5 == null) goto L15;
        FillMode r0 = this.g;
        int r1 = c.a[r0.ordinal()];
        if (r1 != 1) goto L7;
        int r2 = this.o;
    L14:
        r5.h(r2);
        goto L15
    L7:
        if (r1 != 2) goto L9;
        r2 = this.p;
        goto L14
    L9:
        if (r1 != 3) goto L15;
        r5.g(true);
    L15:
        e r6 = this.h;
        if (r6 == null) goto L19;
        r6.onFinished();
        return;
    }

    public void q(@Nullable Animator r1) {
        e r2 = this.h;
        if (r2 == null) goto L6;
        r2.d();
        return;
    }

    public void r(@Nullable Animator r1) {
        this.b = true;
    }

    public final void setAnimating(boolean r1) {
        this.b = r1;
    }

    @Deprecated
    public final void setAutoPlay(boolean r1) {
        this.l = r1;
    }

    public final void setCallback(@Nullable e r1) {
        this.h = r1;
    }

    public final void setClearsAfterStop(boolean r1) {
        this.d = r1;
    }

    public final void setFillMode(@NotNull FillMode r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    @Deprecated
    public final void setFillModeValue(int r2) {
        if (r2 != 0) goto L4;
        FillMode r3 = FillMode.Backward;
    L11:
        this.g = r3;
        return;
    L4:
        if (r2 != 1) goto L6;
        r3 = FillMode.Forward;
        goto L11
    L6:
        if (r2 != 3) goto L13;
        r3 = FillMode.Clear;
        goto L11
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable r1) {
        super.setImageDrawable(r1);
        h r2 = getSVGADrawable();
        if (r2 == null) goto L9;
        z r3 = r2.f();
        if (r3 == null) goto L10;
        t(r3);
        return;
    L10:
        return;
    }

    public final void setLoops(int r1) {
        this.c = r1;
    }

    public final void setOnAnimKeyClickListener(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "clickListener");
        this.j = r2;
    }

    public final void setVideoItem(@Nullable z r2) {
        x(r2, new SVGADynamicEntity());
    }

    public void v() {
        J(false);
        e r0 = this.h;
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    }

    public final void x(@Nullable z r2, @Nullable SVGADynamicEntity r3) {
        if (r2 != null) goto L5;
        setImageDrawable(null);
        return;
    L5:
        if (r3 != null) goto L7;
        r3 = new SVGADynamicEntity();
    L7:
        h r0 = new h(r2, r3);
        r0.g(true);
        setImageDrawable(r0);
    }
}
