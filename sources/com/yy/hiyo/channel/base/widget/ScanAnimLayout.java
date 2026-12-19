package com.yy.hiyo.channel.base.widget;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.AccelerateInterpolator;
import androidx.annotation.DrawableRes;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class ScanAnimLayout extends YYRelativeLayout {

    @NotNull
    public static final a v = null;
    private static final int w = 0;
    private static final int x = 0;
    private static final int y = 0;
    private static final int z = 0;
    private long a;
    private int b;
    private boolean c;
    private boolean d;
    private int f;
    private int g;

    @Nullable
    private ShimmerGroup h;
    private int i;
    private int j;

    @Nullable
    private Bitmap k;
    private int l;

    @NotNull
    private TimeInterpolator m;

    @Nullable
    private b<? extends Shader> n;

    @Nullable
    private b<Integer> o;

    @Nullable
    private b<? extends Matrix> p;
    private int q;
    private boolean r;

    @NotNull
    private final Paint s;
    private int t;

    @Nullable
    private com.yy.hiyo.channel.base.widget.e u;

    @SourceDebugExtension
    public final class ShimmerGroup {

        @NotNull
        private final CopyOnWriteArrayList<WeakReference<ScanAnimLayout>> a;

        @Nullable
        private ValueAnimator b;
        private float c;
        final /* synthetic */ ScanAnimLayout d;

        public static final class a implements Animator.AnimatorListener {
            final /* synthetic */ ScanAnimLayout a;
            final /* synthetic */ ShimmerGroup b;

            a(ScanAnimLayout r1, ShimmerGroup r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator r2) {
                Intrinsics.checkNotNullParameter(r2, "animation");
                com.yy.hiyo.channel.base.widget.e r3 = ScanAnimLayout.S(this.a);
                if (r3 == null) goto L5;
                r3.onAnimationCancel();
            L5:
                this.a.setAnimating(false);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator r2) {
                Intrinsics.checkNotNullParameter(r2, "animation");
                com.yy.hiyo.channel.base.widget.e r3 = ScanAnimLayout.S(this.a);
                if (r3 == null) goto L5;
                r3.onAnimationEnd();
            L5:
                this.a.setAnimating(false);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator r2) {
                Intrinsics.checkNotNullParameter(r2, "animation");
                com.yy.hiyo.channel.base.widget.e r3 = ScanAnimLayout.S(this.a);
                if (r3 == null) goto L5;
                r3.b();
            L5:
                ShimmerGroup.c(this.b);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator r2) {
                Intrinsics.checkNotNullParameter(r2, "animation");
                com.yy.hiyo.channel.base.widget.e r3 = ScanAnimLayout.S(this.a);
                if (r3 == null) goto L5;
                r3.a();
            L5:
                this.a.setAnimating(true);
            }
        }

        public ShimmerGroup(ScanAnimLayout r1) {
            this.d = r1;
            this.a = new CopyOnWriteArrayList();
        }

        public static /* synthetic */ void a(ShimmerGroup r0, ValueAnimator r1) {
            k(r0, r1);
        }

        public static /* synthetic */ void b(ShimmerGroup r0) {
            i(r0);
        }

        public static final /* synthetic */ void c(ShimmerGroup r0) {
            r0.e();
        }

        private final void e() {
            if (ScanAnimLayout.U(this.d) == false) goto L10;
            ValueAnimator r0 = this.b;
            if (r0 == null) goto L11;
            Intrinsics.e(r0);
            if (r0.getRepeatCount() != (-1)) goto L12;
            ScanAnimLayout.V(this.d, false);
            ValueAnimator r1 = this.b;
            Intrinsics.e(r1);
            r1.removeAllUpdateListeners();
            ValueAnimator r2 = this.b;
            Intrinsics.e(r2);
            r2.removeAllListeners();
            ValueAnimator r3 = this.b;
            Intrinsics.e(r3);
            long r4 = r3.getDuration();
            ValueAnimator r5 = this.b;
            Intrinsics.e(r5);
            TimeInterpolator r6 = r5.getInterpolator();
            Intrinsics.checkNotNullExpressionValue(r6, "valueAnimator!!.interpolator");
            j(r4, r6, -1);
            return;
        L12:
            return;
        L11:
            return;
        }

        private final void g(float r3) {
            this.c = r3;
            Iterator<WeakReference<ScanAnimLayout>> r4 = this.a.iterator();
            Intrinsics.checkNotNullExpressionValue(r4, "invalidateViews$lambda$5");
        L4:
            if (r4.hasNext() == false) goto L15;
            ScanAnimLayout r0 = r4.next().get();
            if (r0 != null) goto L8;
            Unit r1 = null;
        L13:
            if (r1 != null) goto L4;
            r4.remove();
            goto L4
        L8:
            if (r0.isShown() == false) goto L10;
            r0.invalidate();
        L11:
            r1 = Unit.a;
            goto L13
        L10:
            r0.g0();
            goto L11
        }

        private static final void i(ShimmerGroup r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            if (r1.a.isEmpty() == false) goto L12;
            ValueAnimator r0 = r1.b;
            if (r0 == null) goto L7;
            r0.removeAllUpdateListeners();
        L7:
            ValueAnimator r2 = r1.b;
            if (r2 == null) goto L10;
            r2.end();
        L10:
            r1.b = null;
            return;
        }

        private final void j(long r5, TimeInterpolator r7, int r8) {
            ValueAnimator r0 = com.yy.base.ani.h.ofFloat(new float[]{(-this.d.getMScanMaskWidth()) / ScanAnimLayout.T(this.d), 1.0f});
            ScanAnimLayout r1 = this.d;
            r0.setInterpolator(r7);
            r0.setDuration(r5);
            r0.setRepeatCount(r8);
            r0.addListener(new a(r1, this));
            r0.addUpdateListener(new h(this));
            r0.start();
            this.b = r0;
            if (this.a.size() > 0) goto L5;
            return;
        L5:
            if (this.a.get(0) == null) goto L11;
            ScanAnimLayout r6 = this.a.get(0).get();
            if (r6 == null) goto L12;
            com.yy.base.ani.a.c(this.b, r6, "ScanAnimLayout");
            return;
        L12:
            return;
        }

        private static final void k(ShimmerGroup r1, ValueAnimator r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "animation");
            Object r3 = r2.getAnimatedValue();
            Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Float");
            r1.g(((Float) r3).floatValue());
        }

        private final void l(long r2, TimeInterpolator r4, int r5) {
            ValueAnimator r0 = this.b;
            if (r0 == null) goto L8;
            Intrinsics.e(r0);
            if (r0.isRunning() == true) goto L10;
            ValueAnimator r3 = this.b;
            Intrinsics.e(r3);
            r3.start();
            return;
        L10:
            return;
        L8:
            j(r2, r4, r5);
        }

        public final void d(@NotNull final ScanAnimLayout r3, long r4, @NotNull TimeInterpolator r6, int r7) {
            Intrinsics.checkNotNullParameter(r3, "layout");
            Intrinsics.checkNotNullParameter(r6, "timeInterpolator");
            r.H(this.a, new ScanAnimLayout$ShimmerGroup$addView$1(r3));
            this.a.add(new WeakReference(r3));
            l(r4, r6, r7);
        }

        public final float f() {
            return this.c;
        }

        public final void h(@NotNull final ScanAnimLayout r3) {
            Intrinsics.checkNotNullParameter(r3, "layout");
            r.H(this.a, new ScanAnimLayout$ShimmerGroup$removeView$1(r3));
            ValueAnimator r4 = this.b;
            boolean r0 = true;
            if (r4 != null) goto L5;
        L7:
            r0 = false;
        L8:
            if (r0 == true) goto L10;
            return;
        L10:
            if (this.a.isEmpty() == false) goto L14;
            u.X(new g(this), 500);
            return;
        L14:
            return;
        L5:
            if (r4.isStarted() != true) goto L7;
            goto L7
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b<T> {
        T a(float r1);
    }

    public static final class c implements b<Matrix> {
        final /* synthetic */ ScanAnimLayout a;

        c(ScanAnimLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.widget.ScanAnimLayout.b
        public /* bridge */ /* synthetic */ Matrix a(float r1) {
            return b(r1);
        }

        @NotNull
        public Matrix b(float r3) {
            Matrix r0 = new Matrix();
            r0.setTranslate(r3 * ScanAnimLayout.T(this.a), 0.0f);
            return r0;
        }
    }

    public static final class d implements b<Integer> {
        final /* synthetic */ Function1<Float, Integer> a;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super Float, Integer> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.widget.ScanAnimLayout.b
        public /* bridge */ /* synthetic */ Integer a(float r1) {
            return b(r1);
        }

        @NotNull
        public Integer b(float r2) {
            return this.a.invoke(Float.valueOf(r2));
        }
    }

    public static final class e implements b<Matrix> {
        final /* synthetic */ Function1<Float, Matrix> a;

        /* JADX WARN: Multi-variable type inference failed */
        e(Function1<? super Float, ? extends Matrix> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.widget.ScanAnimLayout.b
        public /* bridge */ /* synthetic */ Matrix a(float r1) {
            return b(r1);
        }

        @NotNull
        public Matrix b(float r2) {
            return this.a.invoke(Float.valueOf(r2));
        }
    }

    public static final class f implements b<Shader> {
        final /* synthetic */ Function1<Float, Shader> a;

        /* JADX WARN: Multi-variable type inference failed */
        f(Function1<? super Float, ? extends Shader> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.widget.ScanAnimLayout.b
        public /* bridge */ /* synthetic */ Shader a(float r1) {
            return b(r1);
        }

        @NotNull
        public Shader b(float r2) {
            return this.a.invoke(Float.valueOf(r2));
        }
    }

    static {
        v = new a(null);
        w = R.dimen.scan_mask_width_default;
        x = R.dimen.scan_mask_height_default;
        y = R.color.white;
        z = R.dimen.scan_mask_width_center_default;
    }

    public ScanAnimLayout(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, null);
    }

    public ScanAnimLayout(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public ScanAnimLayout(@NotNull Context r5, @Nullable AttributeSet r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6, r7);
        this.l = -1;
        this.m = new AccelerateInterpolator();
        this.p = new c(this);
        Paint r0 = new Paint();
        r0.setDither(true);
        r0.setFilterBitmap(true);
        r0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        this.s = r0;
        setWillNotDraw(false);
        TypedArray r8 = r5.getTheme().obtainStyledAttributes(r6, new int[]{R.attr.scan_animation_duration, R.attr.scan_auto_start, R.attr.scan_mask_angle, R.attr.scan_mask_center_width, R.attr.scan_mask_color, R.attr.scan_mask_drawable, R.attr.scan_mask_height, R.attr.scan_mask_repeat_count, R.attr.scan_mask_width, R.attr.scan_reverse_animation}, r7, 0);
        Intrinsics.checkNotNullExpressionValue(r8, "context.theme.obtainStyl…nAnimLayout, defStyle, 0)");
        this.i = r8.getInteger(2, 20);     // Catch: Throwable -> L16
        this.a = r8.getInteger(0, 1000);     // Catch: Throwable -> L16
        if (isInEditMode() == true) goto L6;
        int r9 = x0.b(y);     // Catch: Throwable -> L16
    L7:
        setMScanMaskColor(r8.getColor(4, r9));     // Catch: Throwable -> L16
        this.f = r8.getDimensionPixelSize(8, getResources().getDimensionPixelSize(w));     // Catch: Throwable -> L16
        this.g = r8.getDimensionPixelSize(6, getResources().getDimensionPixelSize(x));     // Catch: Throwable -> L16
        this.j = r8.getDimensionPixelSize(3, getResources().getDimensionPixelSize(z));     // Catch: Throwable -> L16
        this.d = r8.getBoolean(1, false);     // Catch: Throwable -> L16
        this.b = r8.getInt(7, 0);     // Catch: Throwable -> L16
        Drawable r10 = r8.getDrawable(5);     // Catch: Throwable -> L16
        if (r10 == null) goto L10;
        this.k = Y(r10);     // Catch: Throwable -> L16
    L10:
        r8.recycle();
        if (this.d == true) goto L13;
        return;
    L13:
        if (getVisibility() != 0) goto L22;
        f0();
        return;
    L22:
        return;
    L6:
        r9 = -16777216;
    L16:
        th = move-exception;
        r8.recycle();
        throw th;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.widget.e S(ScanAnimLayout r0) {
        return r0.u;
    }

    public static final /* synthetic */ int T(ScanAnimLayout r0) {
        return r0.q;
    }

    public static final /* synthetic */ boolean U(ScanAnimLayout r0) {
        return r0.r;
    }

    public static final /* synthetic */ void V(ScanAnimLayout r0, boolean r1) {
        r0.r = r1;
    }

    private final void W(float r3) {
        b<? extends Shader> r0 = this.n;
        if (r0 == null) goto L5;
        this.s.setShader(r0.a(r3));
    L5:
        b<Integer> r1 = this.o;
        if (r1 == null) goto L8;
        setMScanMaskColor(r1.a(r3).intValue());
    L8:
        b<? extends Matrix> r2 = this.p;
        if (r2 == null) goto L12;
        this.s.getShader().setLocalMatrix(r2.a(r3));
        return;
    }

    private final void X(Canvas r3) {
        ShimmerGroup r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        r3.saveLayer(null, null);
        super.dispatchDraw(r3);
        W(r0.f());
        r3.drawPaint(this.s);
        r3.restore();
    }

    private final Shader Z(int r10, double r11, int r13, int r14) {
        float r12 = r10;
        float r15 = (r13 / 2.0f) / r12;
        float r16 = (r14 / 2.0f) / r12;
        double r17 = Math.toRadians(r11);
        return new LinearGradient(0.0f, 0.0f, ((float) Math.cos(r17)) * r12, ((float) Math.sin(r17)) * r12, new int[]{0, -16777216, -16777216, 0}, new float[]{0.5f - r15, 0.5f - r16, r16 + 0.5f, r15 + 0.5f}, Shader.TileMode.CLAMP);
    }

    private final Shader b0(Bitmap r3) {
        Shader.TileMode r1 = Shader.TileMode.CLAMP;
        return new BitmapShader(r3, r1, r1);
    }

    @NotNull
    protected final Bitmap Y(@NotNull Drawable r6) {
        Intrinsics.checkNotNullParameter(r6, "drawable");
        Bitmap r0 = com.yy.base.memoryrecycle.b.a(this.f, this.g, Bitmap.Config.ARGB_8888);
        Canvas r1 = new Canvas(r0);
        r6.setBounds(0, 0, this.f, this.g);
        r6.draw(r1);
        Intrinsics.checkNotNullExpressionValue(r0, "bitmap");
        return r0;
    }

    protected final boolean c0() {
        return this.c;
    }

    public final boolean d0() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(@NotNull Canvas r2) {
        Intrinsics.checkNotNullParameter(r2, "canvas");
        if (this.c == true) goto L5;
    L10:
        super.dispatchDraw(r2);
        return;
    L5:
        if (getWidth() <= 0) goto L10;
        if (getHeight() <= 0) goto L10;
        X(r2);
    }

    public void f0() {
        if (this.c == false) goto L5;
        return;
    L5:
        if (getWidth() > 0) goto L7;
        return;
    L7:
        if (isShown() == false) goto L23;
        this.c = true;
        if (this.h != null) goto L12;
        this.h = new ShimmerGroup(this);
    L12:
        if (this.n != null) goto L17;
        Bitmap r0 = this.k;
        if (r0 == null) goto L16;
        Paint r1 = this.s;
        Intrinsics.e(r0);
        r1.setShader(b0(r0));
        goto L17
    L16:
        this.s.setShader(Z(getWidth(), this.i, this.f, this.j));
    L17:
        this.q = Math.max(getWidth(), getHeight());
        ShimmerGroup r2 = this.h;
        if (r2 == null) goto L24;
        r2.d(this, this.a, this.m, this.b);
        return;
    L24:
        return;
    }

    public final void g0() {
        if (this.c == true) goto L5;
        return;
    L5:
        ShimmerGroup r0 = this.h;
        if (r0 == null) goto L8;
        r0.h(this);
    L8:
        this.c = false;
    }

    protected final long getMAnimDuration() {
        return this.a;
    }

    protected final int getMRepeatCount() {
        return this.b;
    }

    @Nullable
    protected final Bitmap getMScanMaskBitmap() {
        return this.k;
    }

    protected final int getMScanMaskColor() {
        return this.t;
    }

    protected final int getMScanMaskHeight() {
        return this.g;
    }

    protected final int getMScanMaskResId() {
        return this.l;
    }

    protected final int getMScanMaskWidth() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void h0() {
        if (getWidth() > 0) goto L5;
        return;
    L5:
        if (this.q == getWidth()) goto L9;
        this.q = getWidth();
        this.r = true;
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        g0();
        super.onDetachedFromWindow();
    }

    public final void setAnimAutoStart(boolean r1) {
        this.d = r1;
    }

    protected final void setAnimating(boolean r1) {
        this.c = r1;
    }

    protected final void setAutoStart(boolean r1) {
        this.d = r1;
    }

    @Override // android.view.View
    public void setBackground(@Nullable Drawable r2) {
        super.setBackground(r2);
        if (com.yy.base.g.f == true) goto L5;
        return;
    L5:
        if (com.yy.base.utils.g.e() == true) goto L8;
        return;
    L8:
        throw new IllegalStateException("Setting background is not supported and will affect the sweep effect");
    }

    @Override // android.view.View
    public void setBackgroundColor(int r2) {
        super.setBackgroundColor(r2);
        if (com.yy.base.g.f == true) goto L5;
        return;
    L5:
        if (com.yy.base.utils.g.e() == true) goto L8;
        return;
    L8:
        throw new IllegalStateException("Setting background is not supported and will affect the sweep effect");
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.View
    public void setBackgroundResource(int r2) {
        super.setBackgroundResource(r2);
        if (com.yy.base.g.f == true) goto L5;
        return;
    L5:
        if (com.yy.base.utils.g.e() == true) goto L8;
        return;
    L8:
        throw new IllegalStateException("Setting background is not supported and will affect the sweep effect");
    }

    public final void setColorEvaluator(@NotNull Function1<? super Float, Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.o = new d(r2);
    }

    protected final void setMAnimDuration(long r1) {
        this.a = r1;
    }

    protected final void setMRepeatCount(int r1) {
        this.b = r1;
    }

    protected final void setMScanMaskBitmap(@Nullable Bitmap r1) {
        this.k = r1;
    }

    protected final void setMScanMaskColor(int r4) {
        this.s.setColorFilter(new PorterDuffColorFilter(r4, PorterDuff.Mode.SRC_IN));
        this.t = r4;
    }

    protected final void setMScanMaskHeight(int r1) {
        this.g = r1;
    }

    protected final void setMScanMaskResId(int r1) {
        this.l = r1;
    }

    protected final void setMScanMaskWidth(int r1) {
        this.f = r1;
    }

    public final void setMatrixEvaluator(@NotNull Function1<? super Float, ? extends Matrix> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.p = new e(r2);
    }

    public final void setOnAnimationListener(@Nullable com.yy.hiyo.channel.base.widget.e r1) {
        this.u = r1;
    }

    public final void setPaintColorFilter(@Nullable ColorFilter r2) {
        this.s.setColorFilter(r2);
    }

    public final void setPaintXFermode(@NotNull Xfermode r2) {
        Intrinsics.checkNotNullParameter(r2, "mode");
        this.s.setXfermode(r2);
    }

    public final void setRepeatCount(int r1) {
        this.b = r1;
    }

    public final void setScanMaskDrawable(@DrawableRes int r2) {
        if (this.l != r2) goto L5;
        return;
    L5:
        this.l = r2;
        Drawable r3 = x0.e(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "drawable");
        this.k = Y(r3);
    }

    public final void setScanMaskHeight(int r1) {
        this.g = r1;
    }

    public final void setScanMaskWidth(int r1) {
        this.f = r1;
    }

    public final void setShaderEvaluator(@NotNull Function1<? super Float, ? extends Shader> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.n = new f(r2);
    }

    public final void setTimeInterpolator(@NotNull TimeInterpolator r2) {
        Intrinsics.checkNotNullParameter(r2, "interpolator");
        this.m = r2;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 != 0) goto L8;
        if (this.d == false) goto L11;
        f0();
        return;
    L11:
        return;
    L8:
        if (isShown() == true) goto L13;
        g0();
        return;
    }
}
