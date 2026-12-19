package androidx.appcompat.graphics.drawable;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.x1;
import androidx.collection.i;
import androidx.core.content.res.m;
import androidx.core.graphics.drawable.q;
import androidx.vectordrawable.graphics.drawable.h;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
public class a extends androidx.appcompat.graphics.drawable.d implements q {
    private static final String u = null;
    private c p;
    private g q;
    private int r;
    private int s;
    private boolean t;

    /* JADX INFO: renamed from: androidx.appcompat.graphics.drawable.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0021a {
    }

    private static class b extends g {
        private final Animatable a;

        b(Animatable r2) {
            super(null);
            this.a = r2;
        }

        @Override // androidx.appcompat.graphics.drawable.a.g
        public void c() {
            this.a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.a.g
        public void d() {
            this.a.stop();
        }
    }

    static class c extends androidx.appcompat.graphics.drawable.d.a {
        androidx.collection.e<Long> K;
        i<Integer> L;

        c(@Nullable c r1, @NonNull a r2, @Nullable Resources r3) {
            super(r1, r2, r3);
            if (r1 == null) goto L5;
            this.K = r1.K;
            i<Integer> r4 = r1.L;
        L6:
            this.L = r4;
            return;
        L5:
            this.K = new androidx.collection.e();
            r4 = new i();
            goto L6
        }

        private static long D(int r2, int r3) {
            long r0 = ((long) r2) << 32;
            return ((long) r3) | r0;
        }

        int B(@NonNull int[] r1, @NonNull Drawable r2, int r3) {
            int r4 = super.z(r1, r2);
            this.L.l(r4, Integer.valueOf(r3));
            return r4;
        }

        int C(int r10, int r11, @NonNull Drawable r12, boolean r13) {
            int r14 = super.a(r12);
            long r0 = D(r10, r11);
            if (r13 == false) goto L5;
            long r2 = 8589934592L;
        L6:
            long r5 = r14;
            this.K.b(r0, Long.valueOf(r5 | r2));
            if (r13 == false) goto L9;
            this.K.b(D(r11, r10), Long.valueOf((4294967296L | r5) | r2));
        L9:
            return r14;
        L5:
            r2 = 0;
            goto L6
        }

        int E(int r3) {
            if (r3 >= 0) goto L6;
            return 0;
        L6:
            return this.L.h(r3, 0).intValue();
        }

        int F(@NonNull int[] r1) {
            int r2 = super.A(r1);
            if (r2 < 0) goto L6;
            return r2;
        L6:
            return super.A(StateSet.WILD_CARD);
        }

        int G(int r4, int r5) {
            long r6 = D(r4, r5);
            return (int) this.K.j(r6, -1L).longValue();
        }

        boolean H(int r4, int r5) {
            long r6 = D(r4, r5);
            if ((this.K.j(r6, -1L).longValue() & 4294967296L) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        boolean I(int r4, int r5) {
            long r6 = D(r4, r5);
            if ((this.K.j(r6, -1L).longValue() & 8589934592L) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // androidx.appcompat.graphics.drawable.d.a, android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new a(this, null);
        }

        @Override // androidx.appcompat.graphics.drawable.d.a, android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources r2) {
            return new a(this, r2);
        }

        @Override // androidx.appcompat.graphics.drawable.d.a, androidx.appcompat.graphics.drawable.b.d
        void r() {
            this.K = this.K.e();
            this.L = this.L.e();
        }
    }

    private static class d extends g {
        private final androidx.vectordrawable.graphics.drawable.c a;

        d(androidx.vectordrawable.graphics.drawable.c r2) {
            super(null);
            this.a = r2;
        }

        @Override // androidx.appcompat.graphics.drawable.a.g
        public void c() {
            this.a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.a.g
        public void d() {
            this.a.stop();
        }
    }

    private static class e extends g {
        private final ObjectAnimator a;
        private final boolean b;

        e(AnimationDrawable r6, boolean r7, boolean r8) {
            super(null);
            int r0 = r6.getNumberOfFrames();
            if (r7 == false) goto L5;
            int r2 = r0 - 1;
        L7:
            if (r7 == false) goto L9;
            int r1 = 0;
        L10:
            f r4 = new f(r6, r7);
            ObjectAnimator r9 = ObjectAnimator.ofInt(r6, "currentIndex", new int[]{r2, r1});
            androidx.appcompat.resources.b.a(r9, true);
            r9.setDuration(r4.a());
            r9.setInterpolator(r4);
            this.b = r8;
            this.a = r9;
            return;
        L9:
            r1 = r0 - 1;
            goto L10
        L5:
            r2 = 0;
            goto L7
        }

        @Override // androidx.appcompat.graphics.drawable.a.g
        public boolean a() {
            return this.b;
        }

        @Override // androidx.appcompat.graphics.drawable.a.g
        public void b() {
            this.a.reverse();
        }

        @Override // androidx.appcompat.graphics.drawable.a.g
        public void c() {
            this.a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.a.g
        public void d() {
            this.a.cancel();
        }
    }

    private static class f implements TimeInterpolator {
        private int[] a;
        private int b;
        private int c;

        f(AnimationDrawable r1, boolean r2) {
            b(r1, r2);
        }

        int a() {
            return this.c;
        }

        int b(AnimationDrawable r6, boolean r7) {
            int r0 = r6.getNumberOfFrames();
            this.b = r0;
            int[] r1 = this.a;
            if (r1 != null) goto L5;
        L6:
            this.a = new int[r0];
        L7:
            int[] r2 = this.a;
            int r3 = 0;
            int r4 = 0;
        L8:
            if (r3 >= r0) goto L13;
            if (r7 == false) goto L11;
            int r5 = (r0 - r3) - 1;
        L12:
            int r8 = r6.getDuration(r5);
            r2[r3] = r8;
            r4 = r4 + r8;
            r3 = r3 + 1;
            goto L8
        L11:
            r5 = r3;
            goto L12
        L13:
            this.c = r4;
            return r4;
        L5:
            if (r1.length >= r0) goto L7;
            goto L6
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float r5) {
            int r6 = (int) ((r5 * this.c) + 0.5f);
            int r0 = this.b;
            int[] r1 = this.a;
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L7;
            int r3 = r1[r2];
            if (r6 < r3) goto L7;
            r6 = r6 - r3;
            r2 = r2 + 1;
        L7:
            if (r2 >= r0) goto L9;
            float r7 = r6 / this.c;
        L11:
            return (r2 / r0) + r7;
        L9:
            r7 = 0.0f;
            goto L11
        }
    }

    private static abstract class g {
        private g() {
        }

        /* synthetic */ g(C0021a r1) {
            this();
        }

        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    static {
        u = a.class.getSimpleName();
    }

    public a() {
        this(null, null);
    }

    a(@Nullable c r2, @Nullable Resources r3) {
        super(null);
        this.r = -1;
        this.s = -1;
        h(new c(r2, this, r3));
        onStateChange(getState());
        jumpToCurrentState();
    }

    public static a m(@NonNull Context r8, @NonNull Resources r9, @NonNull XmlPullParser r10, @NonNull AttributeSet r11, @Nullable Resources.Theme r12) throws IOException, XmlPullParserException {
        String r0 = r10.getName();
        if (r0.equals("animated-selector") == false) goto L7;
        a r1 = new a();
        r1.n(r8, r9, r10, r11, r12);
        return r1;
    L7:
        throw new XmlPullParserException(r10.getPositionDescription() + ": invalid animated-selector tag " + r0);
    }

    private void o(@NonNull Context r6, @NonNull Resources r7, @NonNull XmlPullParser r8, @NonNull AttributeSet r9, @Nullable Resources.Theme r10) throws XmlPullParserException, IOException {
        int r0 = r8.getDepth() + 1;
    L3:
        int r2 = r8.next();
        if (r2 == 1) goto L20;
        int r3 = r8.getDepth();
        if (r3 >= r0) goto L10;
        if (r2 != 3) goto L10;
        return;
    L10:
        if (r2 != 2) goto L3;
        if (r3 > r0) goto L3;
        if (r8.getName().equals("item") == true) goto L16;
        if (r8.getName().equals("transition") == false) goto L3;
        r(r6, r7, r8, r9, r10);
        goto L3
    L16:
        q(r6, r7, r8, r9, r10);
        goto L3
    }

    private void p() {
        onStateChange(getState());
    }

    private int q(@NonNull Context r6, @NonNull Resources r7, @NonNull XmlPullParser r8, @NonNull AttributeSet r9, @Nullable Resources.Theme r10) throws XmlPullParserException, IOException {
        TypedArray r1 = m.k(r7, r10, r9, new int[]{R.attr.id, R.attr.drawable});
        int r2 = r1.getResourceId(0, 0);
        int r3 = r1.getResourceId(1, -1);
        if (r3 <= 0) goto L5;
        Drawable r11 = x1.h().j(r6, r3);
    L6:
        r1.recycle();
        int[] r4 = k(r9);
        if (r11 != null) goto L18;
    L8:
        int r12 = r8.next();
        if (r12 == 4) goto L8;
        if (r12 != 2) goto L17;
        if (r8.getName().equals("vector") == false) goto L15;
        r11 = h.c(r7, r8, r9, r10);
        goto L18
    L15:
        r11 = androidx.appcompat.resources.c.a(r7, r8, r9, r10);
        goto L18
    L17:
        throw new XmlPullParserException(r8.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    L18:
        if (r11 == null) goto L22;
        return this.p.B(r4, r11, r2);
    L22:
        throw new XmlPullParserException(r8.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    L5:
        r11 = null;
        goto L6
    }

    private int r(@NonNull Context r10, @NonNull Resources r11, @NonNull XmlPullParser r12, @NonNull AttributeSet r13, @Nullable Resources.Theme r14) throws XmlPullParserException, IOException {
        TypedArray r1 = m.k(r11, r14, r13, new int[]{R.attr.drawable, R.attr.toId, R.attr.fromId, R.attr.reversible});
        int r4 = r1.getResourceId(2, -1);
        int r5 = r1.getResourceId(1, -1);
        int r7 = r1.getResourceId(0, -1);
        if (r7 <= 0) goto L5;
        Drawable r8 = x1.h().j(r10, r7);
    L6:
        boolean r6 = r1.getBoolean(3, false);
        r1.recycle();
        if (r8 != null) goto L18;
    L8:
        int r9 = r12.next();
        if (r9 == 4) goto L8;
        if (r9 != 2) goto L17;
        if (r12.getName().equals("animated-vector") == false) goto L15;
        r8 = androidx.vectordrawable.graphics.drawable.c.a(r10, r11, r12, r13, r14);
        goto L18
    L15:
        r8 = androidx.appcompat.resources.c.a(r11, r12, r13, r14);
        goto L18
    L17:
        throw new XmlPullParserException(r12.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
    L18:
        if (r8 == null) goto L26;
        if (r4 == (-1)) goto L24;
        if (r5 == (-1)) goto L24;
        return this.p.C(r4, r5, r8, r6);
    L24:
        throw new XmlPullParserException(r12.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
    L26:
        throw new XmlPullParserException(r12.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
    L5:
        r8 = null;
        goto L6
    }

    private boolean s(int r10) {
        g r0 = this.q;
        if (r0 != null) goto L5;
        int r2 = c();
    L15:
        this.q = null;
        this.s = -1;
        this.r = -1;
        c r1 = this.p;
        int r3 = r1.E(r2);
        int r4 = r1.E(r10);
        if (r4 == 0) goto L33;
        if (r3 == 0) goto L33;
        int r6 = r1.G(r3, r4);
        if (r6 >= 0) goto L22;
        return false;
    L22:
        boolean r7 = r1.I(r3, r4);
        g(r6);
        Object r8 = getCurrent();
        if ((r8 instanceof AnimationDrawable) == false) goto L26;
        AnimationDrawable r9 = (AnimationDrawable) r8;
        g r5 = new e(r9, r1.H(r3, r4), r7);
    L31:
        r5.c();
        this.q = r5;
        this.s = r2;
        this.r = r10;
        return true;
    L26:
        if ((r8 instanceof androidx.vectordrawable.graphics.drawable.c) == false) goto L29;
        r5 = new d((androidx.vectordrawable.graphics.drawable.c) r8);
        goto L31
    L29:
        if ((r8 instanceof Animatable) == false) goto L33;
        r5 = new b((Animatable) r8);
    L33:
        return false;
    L5:
        if (r10 != this.r) goto L8;
        return true;
    L8:
        if (r10 == this.s) goto L10;
    L13:
        r2 = this.r;
        r0.d();
        goto L15
    L10:
        if (r0.a() == false) goto L13;
        r0.b();
        this.r = this.s;
        this.s = r10;
        return true;
    }

    private void t(TypedArray r4) {
        c r0 = this.p;
        r0.d |= androidx.appcompat.resources.c.b(r4);
        r0.x(r4.getBoolean(2, r0.i));
        r0.t(r4.getBoolean(3, r0.l));
        r0.u(r4.getInt(4, r0.A));
        r0.v(r4.getInt(5, r0.B));
        setDither(r4.getBoolean(0, r0.x));
    }

    @Override // androidx.appcompat.graphics.drawable.d, androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    @RequiresApi
    public /* bridge */ /* synthetic */ void applyTheme(@NonNull Resources.Theme r1) {
        super.applyTheme(r1);
    }

    @Override // androidx.appcompat.graphics.drawable.d, androidx.appcompat.graphics.drawable.b
    /* bridge */ /* synthetic */ androidx.appcompat.graphics.drawable.b.d b() {
        return l();
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    @RequiresApi
    public /* bridge */ /* synthetic */ boolean canApplyTheme() {
        return super.canApplyTheme();
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void draw(@NonNull Canvas r1) {
        super.draw(r1);
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getChangingConfigurations() {
        return super.getChangingConfigurations();
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    @NonNull
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getHotspotBounds(@NonNull Rect r1) {
        super.getHotspotBounds(r1);
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicHeight() {
        return super.getIntrinsicHeight();
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicWidth() {
        return super.getIntrinsicWidth();
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    @RequiresApi
    public /* bridge */ /* synthetic */ void getOutline(@NonNull Outline r1) {
        super.getOutline(r1);
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(@NonNull Rect r1) {
        return super.getPadding(r1);
    }

    @Override // androidx.appcompat.graphics.drawable.d, androidx.appcompat.graphics.drawable.b
    void h(@NonNull androidx.appcompat.graphics.drawable.b.d r2) {
        super.h(r2);
        if ((r2 instanceof c) == false) goto L6;
        this.p = (c) r2;
        return;
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void invalidateDrawable(@NonNull Drawable r1) {
        super.invalidateDrawable(r1);
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
        return super.isAutoMirrored();
    }

    @Override // androidx.appcompat.graphics.drawable.d, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // androidx.appcompat.graphics.drawable.d
    /* bridge */ /* synthetic */ androidx.appcompat.graphics.drawable.d.a j() {
        return l();
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g r0 = this.q;
        if (r0 == null) goto L6;
        r0.d();
        this.q = null;
        g(this.r);
        this.r = -1;
        this.s = -1;
        return;
    }

    c l() {
        return new c(this.p, this, null);
    }

    @Override // androidx.appcompat.graphics.drawable.d, androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.t == false) goto L5;
    L7:
        return this;
    L5:
        if (super.mutate() != this) goto L7;
        this.p.r();
        this.t = true;
        goto L7
    }

    public void n(@NonNull Context r4, @NonNull Resources r5, @NonNull XmlPullParser r6, @NonNull AttributeSet r7, @Nullable Resources.Theme r8) throws XmlPullParserException, IOException {
        TypedArray r0 = m.k(r5, r8, r7, new int[]{R.attr.dither, R.attr.visible, R.attr.variablePadding, R.attr.constantSize, R.attr.enterFadeDuration, R.attr.exitFadeDuration});
        setVisible(r0.getBoolean(1, true), true);
        t(r0);
        i(r5);
        r0.recycle();
        o(r4, r5, r6, r7, r8);
        p();
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean onLayoutDirectionChanged(int r1) {
        return super.onLayoutDirectionChanged(r1);
    }

    @Override // androidx.appcompat.graphics.drawable.d, androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] r3) {
        int r0 = this.p.F(r3);
        if (r0 != c()) goto L5;
    L9:
        boolean r1 = false;
    L10:
        Drawable r2 = getCurrent();
        if (r2 != null) goto L13;
        return r1;
    L13:
        return r1 | r2.setState(r3);
    L5:
        if (s(r0) == false) goto L7;
    L8:
        r1 = true;
        goto L10
    L7:
        if (g(r0) == false) goto L9;
        goto L8
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void scheduleDrawable(@NonNull Drawable r1, @NonNull Runnable r2, long r3) {
        super.scheduleDrawable(r1, r2, r3);
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int r1) {
        super.setAlpha(r1);
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAutoMirrored(boolean r1) {
        super.setAutoMirrored(r1);
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter r1) {
        super.setColorFilter(r1);
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setDither(boolean r1) {
        super.setDither(r1);
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float r1, float r2) {
        super.setHotspot(r1, r2);
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int r1, int r2, int r3, int r4) {
        super.setHotspotBounds(r1, r2, r3, r4);
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setTintList(ColorStateList r1) {
        super.setTintList(r1);
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setTintMode(@NonNull PorterDuff.Mode r1) {
        super.setTintMode(r1);
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean r3, boolean r4) {
        boolean r0 = super.setVisible(r3, r4);
        g r1 = this.q;
        if (r1 == null) goto L9;
        if (r0 == true) goto L6;
        if (r4 == false) goto L9;
    L6:
        if (r3 == false) goto L8;
        r1.c();
        goto L9
    L8:
        jumpToCurrentState();
    L9:
        return r0;
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void unscheduleDrawable(@NonNull Drawable r1, @NonNull Runnable r2) {
        super.unscheduleDrawable(r1, r2);
    }
}
