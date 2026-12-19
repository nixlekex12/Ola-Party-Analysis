package androidx.appcompat.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
class b extends Drawable implements Drawable.Callback {
    private d a;
    private Rect b;
    private Drawable c;
    private Drawable d;
    private int f;
    private boolean g;
    private int h;
    private boolean i;
    private Runnable j;
    private long k;
    private long l;
    private c m;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(true);
            this.a.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.graphics.drawable.b$b, reason: collision with other inner class name */
    @RequiresApi
    private static class C0022b {
        public static boolean a(Drawable.ConstantState r0) {
            return r0.canApplyTheme();
        }

        public static void b(Drawable r0, Outline r1) {
            r0.getOutline(r1);
        }

        public static Resources c(Resources.Theme r0) {
            return r0.getResources();
        }
    }

    static class c implements Drawable.Callback {
        private Drawable.Callback a;

        c() {
        }

        public Drawable.Callback a() {
            Drawable.Callback r0 = this.a;
            this.a = null;
            return r0;
        }

        public c b(Drawable.Callback r1) {
            this.a = r1;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@NonNull Drawable r1) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(@NonNull Drawable r2, @NonNull Runnable r3, long r4) {
            Drawable.Callback r0 = this.a;
            if (r0 == null) goto L6;
            r0.scheduleDrawable(r2, r3, r4);
            return;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(@NonNull Drawable r2, @NonNull Runnable r3) {
            Drawable.Callback r0 = this.a;
            if (r0 == null) goto L6;
            r0.unscheduleDrawable(r2, r3);
            return;
        }
    }

    static abstract class d extends Drawable.ConstantState {
        int A;
        int B;
        boolean C;
        ColorFilter D;
        boolean E;
        ColorStateList F;
        PorterDuff.Mode G;
        boolean H;
        boolean I;
        final b a;
        Resources b;
        int c;
        int d;
        int e;
        SparseArray<Drawable.ConstantState> f;
        Drawable[] g;
        int h;
        boolean i;
        boolean j;
        Rect k;
        boolean l;
        boolean m;
        int n;
        int o;
        int p;
        int q;
        boolean r;
        int s;
        boolean t;
        boolean u;
        boolean v;
        boolean w;
        boolean x;
        boolean y;
        int z;

        d(d r4, b r5, Resources r6) {
            this.x = true;
            this.a = r5;
            Rect r7 = null;
            if (r6 == null) goto L5;
            Resources r1 = r6;
        L8:
            this.b = r1;
            int r2 = 0;
            if (r4 == null) goto L11;
            int r3 = r4.c;
        L12:
            int r8 = b.f(r6, r3);
            this.c = r8;
            if (r4 == null) goto L44;
            this.d = r4.d;
            this.e = r4.e;
            this.v = true;
            this.w = true;
            this.i = r4.i;
            this.l = r4.l;
            this.x = r4.x;
            this.y = r4.y;
            this.z = r4.z;
            this.A = r4.A;
            this.B = r4.B;
            this.C = r4.C;
            this.D = r4.D;
            this.E = r4.E;
            this.F = r4.F;
            this.G = r4.G;
            this.H = r4.H;
            this.I = r4.I;
            if (r4.c != r8) goto L26;
            if (r4.j == false) goto L23;
            if (r4.k == null) goto L21;
            r7 = new Rect(r4.k);
        L21:
            this.k = r7;
            this.j = true;
        L23:
            if (r4.m == false) goto L26;
            this.n = r4.n;
            this.o = r4.o;
            this.p = r4.p;
            this.q = r4.q;
            this.m = true;
        L26:
            if (r4.r == false) goto L29;
            this.s = r4.s;
            this.r = true;
        L29:
            if (r4.t == false) goto L31;
            this.u = r4.u;
            this.t = true;
        L31:
            Drawable[] r9 = r4.g;
            this.g = new Drawable[r9.length];
            this.h = r4.h;
            SparseArray<Drawable.ConstantState> r10 = r4.f;
            if (r10 == null) goto L34;
            SparseArray<Drawable.ConstantState> r11 = r10.clone();
        L35:
            this.f = r11;
            int r12 = this.h;
        L36:
            if (r2 >= r12) goto L50;
            Drawable r13 = r9[r2];
            if (r13 == null) goto L43;
            Drawable.ConstantState r14 = r13.getConstantState();
            if (r14 == null) goto L42;
            this.f.put(r2, r14);
            goto L43
        L42:
            this.g[r2] = r9[r2];
        L43:
            r2 = r2 + 1;
            goto L36
        L50:
            return;
        L34:
            r11 = new SparseArray(this.h);
            goto L35
        L44:
            this.g = new Drawable[10];
            this.h = 0;
            return;
        L11:
            r3 = 0;
            goto L12
        L5:
            if (r4 == null) goto L7;
            r1 = r4.b;
            goto L8
        L7:
            r1 = null;
            goto L8
        }

        private void e() {
            SparseArray<Drawable.ConstantState> r0 = this.f;
            if (r0 == null) goto L10;
            int r1 = r0.size();
            int r2 = 0;
        L5:
            if (r2 >= r1) goto L7;
            int r3 = this.f.keyAt(r2);
            Drawable.ConstantState r4 = this.f.valueAt(r2);
            this.g[r3] = s(r4.newDrawable(this.b));
            r2 = r2 + 1;
            goto L5
        L7:
            this.f = null;
            return;
        }

        private Drawable s(Drawable r3) {
            if (Build.VERSION.SDK_INT < 23) goto L5;
            androidx.core.graphics.drawable.a.m(r3, this.z);
        L5:
            Drawable r4 = r3.mutate();
            r4.setCallback(this.a);
            return r4;
        }

        public final int a(Drawable r5) {
            int r0 = this.h;
            if (r0 < this.g.length) goto L5;
            o(r0, r0 + 10);
        L5:
            r5.mutate();
            r5.setVisible(false, true);
            r5.setCallback(this.a);
            this.g[r0] = r5;
            this.h++;
            this.e = r5.getChangingConfigurations() | this.e;
            p();
            this.k = null;
            this.j = false;
            this.m = false;
            this.v = false;
            return r0;
        }

        @RequiresApi
        final void b(Resources.Theme r6) {
            if (r6 == null) goto L17;
            e();
            int r0 = this.h;
            Drawable[] r1 = this.g;
            int r2 = 0;
        L4:
            if (r2 >= r0) goto L11;
            Drawable r3 = r1[r2];
            if (r3 == null) goto L10;
            if (androidx.core.graphics.drawable.a.b(r3) == false) goto L10;
            androidx.core.graphics.drawable.a.a(r1[r2], r6);
            this.e |= r1[r2].getChangingConfigurations();
        L10:
            r2 = r2 + 1;
            goto L4
        L11:
            y(C0022b.c(r6));
            return;
        }

        public boolean c() {
            if (this.v == true) goto L5;
            e();
            this.v = true;
            int r1 = this.h;
            Drawable[] r2 = this.g;
            int r4 = 0;
        L7:
            if (r4 >= r1) goto L13;
            if (r2[r4].getConstantState() == null) goto L10;
            r4 = r4 + 1;
            goto L7
        L10:
            this.w = false;
            return false;
        L13:
            this.w = true;
            return true;
        L5:
            return this.w;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @RequiresApi
        public boolean canApplyTheme() {
            int r0 = this.h;
            Drawable[] r1 = this.g;
            int r3 = 0;
        L3:
            if (r3 >= r0) goto L15;
            Drawable r4 = r1[r3];
            if (r4 != null) goto L7;
            Drawable.ConstantState r5 = this.f.get(r3);
            if (r5 == null) goto L14;
            if (C0022b.a(r5) == false) goto L14;
            return true;
        L14:
            r3 = r3 + 1;
            goto L3
        L7:
            if (androidx.core.graphics.drawable.a.b(r4) == false) goto L14;
            return true;
        L15:
            return false;
        }

        protected void d() {
            this.m = true;
            e();
            int r0 = this.h;
            Drawable[] r1 = this.g;
            this.o = -1;
            this.n = -1;
            int r2 = 0;
            this.q = 0;
            this.p = 0;
        L3:
            if (r2 >= r0) goto L17;
            Drawable r3 = r1[r2];
            int r4 = r3.getIntrinsicWidth();
            if (r4 <= this.n) goto L7;
            this.n = r4;
        L7:
            int r5 = r3.getIntrinsicHeight();
            if (r5 <= this.o) goto L10;
            this.o = r5;
        L10:
            int r6 = r3.getMinimumWidth();
            if (r6 <= this.p) goto L13;
            this.p = r6;
        L13:
            int r7 = r3.getMinimumHeight();
            if (r7 <= this.q) goto L16;
            this.q = r7;
        L16:
            r2 = r2 + 1;
            goto L3
        }

        final int f() {
            return this.g.length;
        }

        public final Drawable g(int r5) {
            Drawable r0 = this.g[r5];
            if (r0 == null) goto L5;
            return r0;
        L5:
            SparseArray<Drawable.ConstantState> r1 = this.f;
            if (r1 == null) goto L13;
            int r2 = r1.indexOfKey(r5);
            if (r2 < 0) goto L13;
            Drawable r3 = s(this.f.valueAt(r2).newDrawable(this.b));
            this.g[r5] = r3;
            this.f.removeAt(r2);
            if (this.f.size() != 0) goto L12;
            this.f = null;
        L12:
            return r3;
        L13:
            return null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.d | this.e;
        }

        public final int h() {
            return this.h;
        }

        public final int i() {
            if (this.m == true) goto L6;
            d();
        L6:
            return this.o;
        }

        public final int j() {
            if (this.m == true) goto L6;
            d();
        L6:
            return this.q;
        }

        public final int k() {
            if (this.m == true) goto L6;
            d();
        L6:
            return this.p;
        }

        public final Rect l() {
            Rect r1 = null;
            if (this.i == false) goto L5;
            return null;
        L5:
            Rect r0 = this.k;
            if (r0 == null) goto L8;
        L31:
            return r0;
        L8:
            if (this.j == true) goto L31;
            e();
            Rect r2 = new Rect();
            int r3 = this.h;
            Drawable[] r4 = this.g;
            int r5 = 0;
        L11:
            if (r5 >= r3) goto L29;
            if (r4[r5].getPadding(r2) == false) goto L28;
            if (r1 != null) goto L16;
            r1 = new Rect(0, 0, 0, 0);
        L16:
            int r6 = r2.left;
            if (r6 <= r1.left) goto L19;
            r1.left = r6;
        L19:
            int r7 = r2.top;
            if (r7 <= r1.top) goto L22;
            r1.top = r7;
        L22:
            int r8 = r2.right;
            if (r8 <= r1.right) goto L25;
            r1.right = r8;
        L25:
            int r9 = r2.bottom;
            if (r9 <= r1.bottom) goto L28;
            r1.bottom = r9;
        L28:
            r5 = r5 + 1;
            goto L11
        L29:
            this.j = true;
            this.k = r1;
            return r1;
        }

        public final int m() {
            if (this.m == true) goto L6;
            d();
        L6:
            return this.n;
        }

        public final int n() {
            if (this.r == true) goto L5;
            e();
            int r0 = this.h;
            Drawable[] r1 = this.g;
            if (r0 <= 0) goto L9;
            int r2 = r1[0].getOpacity();
        L10:
            int r4 = 1;
        L11:
            if (r4 >= r0) goto L13;
            r2 = Drawable.resolveOpacity(r2, r1[r4].getOpacity());
            r4 = r4 + 1;
            goto L11
        L13:
            this.s = r2;
            this.r = true;
            return r2;
        L9:
            r2 = -2;
            goto L10
        L5:
            return this.s;
        }

        public void o(int r3, int r4) {
            Drawable[] r5 = new Drawable[r4];
            Drawable[] r0 = this.g;
            if (r0 == null) goto L5;
            System.arraycopy(r0, 0, r5, 0, r3);
        L5:
            this.g = r5;
        }

        void p() {
            this.r = false;
            this.t = false;
        }

        public final boolean q() {
            return this.l;
        }

        abstract void r();

        public final void t(boolean r1) {
            this.l = r1;
        }

        public final void u(int r1) {
            this.A = r1;
        }

        public final void v(int r1) {
            this.B = r1;
        }

        final boolean w(int r9, int r10) {
            int r0 = this.h;
            Drawable[] r1 = this.g;
            int r3 = 0;
            boolean r4 = false;
        L3:
            if (r3 >= r0) goto L13;
            Drawable r5 = r1[r3];
            if (r5 == null) goto L12;
            if (Build.VERSION.SDK_INT < 23) goto L9;
            boolean r6 = androidx.core.graphics.drawable.a.m(r5, r9);
        L10:
            if (r3 != r10) goto L12;
            r4 = r6;
            goto L12
        L9:
            r6 = false;
        L12:
            r3 = r3 + 1;
            goto L3
        L13:
            this.z = r9;
            return r4;
        }

        public final void x(boolean r1) {
            this.i = r1;
        }

        final void y(Resources r2) {
            if (r2 == null) goto L7;
            this.b = r2;
            int r3 = b.f(r2, this.c);
            int r0 = this.c;
            this.c = r3;
            if (r0 == r3) goto L8;
            this.m = false;
            this.j = false;
            return;
        L8:
            return;
        }
    }

    b() {
        this.f = 255;
        this.h = -1;
    }

    private void d(Drawable r5) {
        if (this.m != null) goto L5;
        this.m = new c();
    L5:
        r5.setCallback(this.m.b(r5.getCallback()));
    L28:
        th = move-exception;
        r5.setCallback(this.m.a());
        throw th;
    L7:
        if (this.a.A <= 0) goto L9;
    L11:
        d r0 = this.a;     // Catch: Throwable -> L28
        if (r0.E == false) goto L15;
        r5.setColorFilter(r0.D);     // Catch: Throwable -> L28
    L20:
        r5.setVisible(isVisible(), true);     // Catch: Throwable -> L28
        r5.setDither(this.a.x);     // Catch: Throwable -> L28
        r5.setState(getState());     // Catch: Throwable -> L28
        r5.setLevel(getLevel());     // Catch: Throwable -> L28
        r5.setBounds(getBounds());     // Catch: Throwable -> L28
        if (Build.VERSION.SDK_INT < 23) goto L23;
        androidx.core.graphics.drawable.a.m(r5, androidx.core.graphics.drawable.a.f(this));     // Catch: Throwable -> L28
    L23:
        androidx.core.graphics.drawable.a.j(r5, this.a.C);     // Catch: Throwable -> L28
        Rect r1 = this.b;     // Catch: Throwable -> L28
        if (r1 == null) goto L26;
        androidx.core.graphics.drawable.a.l(r5, r1.left, r1.top, r1.right, r1.bottom);     // Catch: Throwable -> L28
    L26:
        r5.setCallback(this.m.a());
        return;
    L15:
        if (r0.H == false) goto L17;
        androidx.core.graphics.drawable.a.o(r5, r0.F);     // Catch: Throwable -> L28
    L17:
        d r2 = this.a;     // Catch: Throwable -> L28
        if (r2.I == false) goto L20;
        androidx.core.graphics.drawable.a.p(r5, r2.G);     // Catch: Throwable -> L28
        goto L20
    L9:
        if (this.g == false) goto L11;
        r5.setAlpha(this.f);     // Catch: Throwable -> L28
        goto L11
    }

    private boolean e() {
        if (isAutoMirrored() == true) goto L5;
    L7:
        return false;
    L5:
        if (androidx.core.graphics.drawable.a.f(this) != 1) goto L7;
        return true;
    }

    static int f(@Nullable Resources r0, int r1) {
        if (r0 == null) goto L5;
        r1 = r0.getDisplayMetrics().densityDpi;
    L5:
        if (r1 != 0) goto L8;
        return 160;
    L8:
        return r1;
    }

    void a(boolean r14) {
        boolean r0 = true;
        this.g = true;
        long r1 = SystemClock.uptimeMillis();
        Drawable r3 = this.c;
        if (r3 == null) goto L10;
        long r9 = this.k;
        if (r9 != 0) goto L7;
    L11:
        boolean r4 = false;
    L12:
        Drawable r10 = this.d;
        if (r10 == null) goto L20;
        long r11 = this.l;
        if (r11 != 0) goto L17;
    L21:
        r0 = r4;
    L22:
        if (r14 == false) goto L26;
        if (r0 == false) goto L27;
        scheduleSelf(this.j, r1 + 16);
        return;
    L27:
        return;
    L26:
        return;
    L17:
        if (r11 > r1) goto L19;
        r10.setVisible(false, false);
        this.d = null;
        goto L20
    L19:
        r10.setAlpha(((((int) ((r11 - r1) * 255)) / this.a.B) * this.f) / 255);
    L20:
        this.l = 0;
        goto L21
    L7:
        if (r9 > r1) goto L9;
        r3.setAlpha(this.f);
        goto L10
    L9:
        r3.setAlpha(((255 - (((int) ((r9 - r1) * 255)) / this.a.A)) * this.f) / 255);
        r4 = true;
    L10:
        this.k = 0;
        goto L11
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi
    public void applyTheme(@NonNull Resources.Theme r2) {
        this.a.b(r2);
    }

    d b() {
        throw null;
    }

    int c() {
        return this.h;
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi
    public boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r2) {
        Drawable r0 = this.c;
        if (r0 == null) goto L5;
        r0.draw(r2);
    L5:
        Drawable r1 = this.d;
        if (r1 == null) goto L9;
        r1.draw(r2);
        return;
    }

    boolean g(int r10) {
        if (r10 != this.h) goto L5;
        return false;
    L5:
        long r2 = SystemClock.uptimeMillis();
        if (this.a.B <= 0) goto L14;
        Drawable r0 = this.d;
        if (r0 == null) goto L10;
        r0.setVisible(false, false);
    L10:
        Drawable r1 = this.c;
        if (r1 == null) goto L13;
        this.d = r1;
        this.l = ((long) this.a.B) + r2;
    L17:
        if (r10 < 0) goto L26;
        d r3 = this.a;
        if (r10 >= r3.h) goto L26;
        Drawable r4 = r3.g(r10);
        this.c = r4;
        this.h = r10;
        if (r4 == null) goto L28;
        int r11 = this.a.A;
        if (r11 <= 0) goto L25;
        this.k = r2 + ((long) r11);
    L25:
        d(r4);
    L28:
        if (this.k == 0) goto L30;
    L31:
        Runnable r5 = this.j;
        if (r5 != null) goto L34;
        this.j = new a(this);
    L35:
        a(true);
    L36:
        invalidateSelf();
        return true;
    L34:
        unscheduleSelf(r5);
        goto L35
    L30:
        if (this.l == 0) goto L36;
    L26:
        this.c = null;
        this.h = -1;
        goto L28
    L13:
        this.d = null;
        this.l = 0;
        goto L17
    L14:
        Drawable r6 = this.c;
        if (r6 == null) goto L17;
        r6.setVisible(false, false);
        goto L17
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.a.c() == false) goto L6;
        d r0 = this.a;
        r0.d = getChangingConfigurations();
        return this.a;
    L6:
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable getCurrent() {
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(@NonNull Rect r2) {
        Rect r0 = this.b;
        if (r0 == null) goto L5;
        r2.set(r0);
        return;
    L5:
        super.getHotspotBounds(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.a.q() == true) goto L5;
        Drawable r0 = this.c;
        if (r0 != null) goto L11;
        return -1;
    L11:
        return r0.getIntrinsicHeight();
    L5:
        return this.a.i();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.a.q() == true) goto L5;
        Drawable r0 = this.c;
        if (r0 != null) goto L11;
        return -1;
    L11:
        return r0.getIntrinsicWidth();
    L5:
        return this.a.m();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.a.q() == true) goto L5;
        Drawable r0 = this.c;
        if (r0 != null) goto L11;
        return 0;
    L11:
        return r0.getMinimumHeight();
    L5:
        return this.a.j();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.a.q() == true) goto L5;
        Drawable r0 = this.c;
        if (r0 != null) goto L11;
        return 0;
    L11:
        return r0.getMinimumWidth();
    L5:
        return this.a.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable r0 = this.c;
        if (r0 != null) goto L5;
    L8:
        return -2;
    L5:
        if (r0.isVisible() == false) goto L8;
        return this.a.n();
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi
    public void getOutline(@NonNull Outline r2) {
        Drawable r0 = this.c;
        if (r0 == null) goto L6;
        C0022b.b(r0, r2);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect r4) {
        Rect r0 = this.a.l();
        if (r0 == null) goto L8;
        r4.set(r0);
        int r1 = (r0.left | r0.top) | r0.bottom;
        if ((r0.right | r1) == 0) goto L7;
        boolean r2 = true;
    L13:
        if (e() == false) goto L15;
        int r3 = r4.left;
        r4.left = r4.right;
        r4.right = r3;
    L15:
        return r2;
    L7:
        r2 = false;
        goto L13
    L8:
        Drawable r5 = this.c;
        if (r5 == null) goto L11;
        r2 = r5.getPadding(r4);
        goto L13
    L11:
        r2 = super.getPadding(r4);
        goto L13
    }

    void h(d r2) {
        this.a = r2;
        int r0 = this.h;
        if (r0 < 0) goto L7;
        Drawable r3 = r2.g(r0);
        this.c = r3;
        if (r3 == null) goto L7;
        d(r3);
    L7:
        this.d = null;
    }

    final void i(Resources r2) {
        this.a.y(r2);
    }

    public void invalidateDrawable(@NonNull Drawable r2) {
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.p();
    L6:
        if (r2 == this.c) goto L8;
        return;
    L8:
        if (getCallback() == null) goto L12;
        getCallback().invalidateDrawable(this);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.a.C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        Drawable r0 = this.d;
        boolean r1 = true;
        if (r0 == null) goto L5;
        r0.jumpToCurrentState();
        this.d = null;
        boolean r2 = true;
    L6:
        Drawable r3 = this.c;
        if (r3 == null) goto L12;
        r3.jumpToCurrentState();
        if (this.g == false) goto L12;
        this.c.setAlpha(this.f);
    L12:
        if (this.l == 0) goto L15;
        this.l = 0;
        r2 = true;
    L15:
        if (this.k == 0) goto L17;
        this.k = 0;
    L18:
        if (r1 == false) goto L21;
        invalidateSelf();
        return;
    L21:
        return;
    L17:
        r1 = r2;
        goto L18
    L5:
        r2 = false;
        goto L6
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.i == false) goto L5;
    L7:
        return this;
    L5:
        if (super.mutate() != this) goto L7;
        d r0 = b();
        r0.r();
        h(r0);
        this.i = true;
        goto L7
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r2) {
        Drawable r0 = this.d;
        if (r0 == null) goto L5;
        r0.setBounds(r2);
    L5:
        Drawable r1 = this.c;
        if (r1 == null) goto L9;
        r1.setBounds(r2);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int r3) {
        return this.a.w(r3, c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int r2) {
        Drawable r0 = this.d;
        if (r0 != null) goto L5;
        Drawable r1 = this.c;
        if (r1 != null) goto L9;
        return false;
    L9:
        return r1.setLevel(r2);
    L5:
        return r0.setLevel(r2);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] r2) {
        Drawable r0 = this.d;
        if (r0 != null) goto L5;
        Drawable r1 = this.c;
        if (r1 != null) goto L9;
        return false;
    L9:
        return r1.setState(r2);
    L5:
        return r0.setState(r2);
    }

    public void scheduleDrawable(@NonNull Drawable r2, @NonNull Runnable r3, long r4) {
        if (r2 == this.c) goto L5;
        return;
    L5:
        if (getCallback() == null) goto L9;
        getCallback().scheduleDrawable(this, r3, r4);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r7) {
        if (this.g == true) goto L5;
    L6:
        this.g = true;
        this.f = r7;
        Drawable r0 = this.c;
        if (r0 != null) goto L9;
        return;
    L9:
        if (this.k != 0) goto L11;
        r0.setAlpha(r7);
        return;
    L11:
        a(false);
        return;
    L5:
        if (this.f != r7) goto L6;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean r3) {
        d r0 = this.a;
        if (r0.C == r3) goto L8;
        r0.C = r3;
        Drawable r1 = this.c;
        if (r1 == null) goto L9;
        androidx.core.graphics.drawable.a.j(r1, r3);
        return;
    L9:
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        d r0 = this.a;
        r0.E = true;
        if (r0.D == r3) goto L8;
        r0.D = r3;
        Drawable r1 = this.c;
        if (r1 == null) goto L9;
        r1.setColorFilter(r3);
        return;
    L9:
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean r3) {
        d r0 = this.a;
        if (r0.x == r3) goto L8;
        r0.x = r3;
        Drawable r1 = this.c;
        if (r1 == null) goto L9;
        r1.setDither(r3);
        return;
    L9:
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float r2, float r3) {
        Drawable r0 = this.c;
        if (r0 == null) goto L6;
        androidx.core.graphics.drawable.a.k(r0, r2, r3);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int r2, int r3, int r4, int r5) {
        Rect r0 = this.b;
        if (r0 != null) goto L5;
        this.b = new Rect(r2, r3, r4, r5);
    L6:
        Drawable r1 = this.c;
        if (r1 == null) goto L10;
        androidx.core.graphics.drawable.a.l(r1, r2, r3, r4, r5);
        return;
    L10:
        return;
    L5:
        r0.set(r2, r3, r4, r5);
        goto L6
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList r3) {
        d r0 = this.a;
        r0.H = true;
        if (r0.F == r3) goto L6;
        r0.F = r3;
        androidx.core.graphics.drawable.a.o(this.c, r3);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@NonNull PorterDuff.Mode r3) {
        d r0 = this.a;
        r0.I = true;
        if (r0.G == r3) goto L6;
        r0.G = r3;
        androidx.core.graphics.drawable.a.p(this.c, r3);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean r3, boolean r4) {
        boolean r0 = super.setVisible(r3, r4);
        Drawable r1 = this.d;
        if (r1 == null) goto L5;
        r1.setVisible(r3, r4);
    L5:
        Drawable r2 = this.c;
        if (r2 == null) goto L8;
        r2.setVisible(r3, r4);
    L8:
        return r0;
    }

    public void unscheduleDrawable(@NonNull Drawable r2, @NonNull Runnable r3) {
        if (r2 == this.c) goto L5;
        return;
    L5:
        if (getCallback() == null) goto L9;
        getCallback().unscheduleDrawable(this, r3);
        return;
    }
}
