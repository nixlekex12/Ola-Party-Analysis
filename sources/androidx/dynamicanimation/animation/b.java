package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T extends b<T>> implements androidx.dynamicanimation.animation.a.b {
    public static final r m = null;
    public static final r n = null;
    public static final r o = null;
    public static final r p = null;
    public static final r q = null;
    public static final r r = null;
    public static final r s = null;
    public static final r t = null;
    public static final r u = null;
    public static final r v = null;
    public static final r w = null;
    public static final r x = null;
    public static final r y = null;
    public static final r z = null;
    float a;
    float b;
    boolean c;
    final Object d;
    final androidx.dynamicanimation.animation.f e;
    boolean f;
    float g;
    float h;
    private long i;
    private float j;
    private final ArrayList<p> k;
    private final ArrayList<q> l;

    static class a extends r {
        a(String r2) {
            super(r2, null);
        }

        public float a(View r1) {
            return r1.getY();
        }

        public void b(View r1, float r2) {
            r1.setY(r2);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ float getValue(View r1) {
            return a(r1);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ void setValue(View r1, float r2) {
            b(r1, r2);
        }
    }

    /* JADX INFO: renamed from: androidx.dynamicanimation.animation.b$b, reason: collision with other inner class name */
    static class C0058b extends r {
        C0058b(String r2) {
            super(r2, null);
        }

        public float a(View r1) {
            return ViewCompat.V(r1);
        }

        public void b(View r1, float r2) {
            ViewCompat.e1(r1, r2);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ float getValue(View r1) {
            return a(r1);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ void setValue(View r1, float r2) {
            b(r1, r2);
        }
    }

    static class c extends r {
        c(String r2) {
            super(r2, null);
        }

        public float a(View r1) {
            return r1.getAlpha();
        }

        public void b(View r1, float r2) {
            r1.setAlpha(r2);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ float getValue(View r1) {
            return a(r1);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ void setValue(View r1, float r2) {
            b(r1, r2);
        }
    }

    static class d extends r {
        d(String r2) {
            super(r2, null);
        }

        public float a(View r1) {
            return r1.getScrollX();
        }

        public void b(View r1, float r2) {
            r1.setScrollX((int) r2);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ float getValue(View r1) {
            return a(r1);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ void setValue(View r1, float r2) {
            b(r1, r2);
        }
    }

    static class e extends r {
        e(String r2) {
            super(r2, null);
        }

        public float a(View r1) {
            return r1.getScrollY();
        }

        public void b(View r1, float r2) {
            r1.setScrollY((int) r2);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ float getValue(View r1) {
            return a(r1);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ void setValue(View r1, float r2) {
            b(r1, r2);
        }
    }

    static class f extends r {
        f(String r2) {
            super(r2, null);
        }

        public float a(View r1) {
            return r1.getTranslationX();
        }

        public void b(View r1, float r2) {
            r1.setTranslationX(r2);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ float getValue(View r1) {
            return a(r1);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ void setValue(View r1, float r2) {
            b(r1, r2);
        }
    }

    static class g extends r {
        g(String r2) {
            super(r2, null);
        }

        public float a(View r1) {
            return r1.getTranslationY();
        }

        public void b(View r1, float r2) {
            r1.setTranslationY(r2);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ float getValue(View r1) {
            return a(r1);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ void setValue(View r1, float r2) {
            b(r1, r2);
        }
    }

    static class h extends r {
        h(String r2) {
            super(r2, null);
        }

        public float a(View r1) {
            return ViewCompat.T(r1);
        }

        public void b(View r1, float r2) {
            ViewCompat.c1(r1, r2);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ float getValue(View r1) {
            return a(r1);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ void setValue(View r1, float r2) {
            b(r1, r2);
        }
    }

    static class i extends r {
        i(String r2) {
            super(r2, null);
        }

        public float a(View r1) {
            return r1.getScaleX();
        }

        public void b(View r1, float r2) {
            r1.setScaleX(r2);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ float getValue(View r1) {
            return a(r1);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ void setValue(View r1, float r2) {
            b(r1, r2);
        }
    }

    static class j extends r {
        j(String r2) {
            super(r2, null);
        }

        public float a(View r1) {
            return r1.getScaleY();
        }

        public void b(View r1, float r2) {
            r1.setScaleY(r2);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ float getValue(View r1) {
            return a(r1);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ void setValue(View r1, float r2) {
            b(r1, r2);
        }
    }

    static class k extends r {
        k(String r2) {
            super(r2, null);
        }

        public float a(View r1) {
            return r1.getRotation();
        }

        public void b(View r1, float r2) {
            r1.setRotation(r2);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ float getValue(View r1) {
            return a(r1);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ void setValue(View r1, float r2) {
            b(r1, r2);
        }
    }

    static class l extends r {
        l(String r2) {
            super(r2, null);
        }

        public float a(View r1) {
            return r1.getRotationX();
        }

        public void b(View r1, float r2) {
            r1.setRotationX(r2);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ float getValue(View r1) {
            return a(r1);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ void setValue(View r1, float r2) {
            b(r1, r2);
        }
    }

    static class m extends r {
        m(String r2) {
            super(r2, null);
        }

        public float a(View r1) {
            return r1.getRotationY();
        }

        public void b(View r1, float r2) {
            r1.setRotationY(r2);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ float getValue(View r1) {
            return a(r1);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ void setValue(View r1, float r2) {
            b(r1, r2);
        }
    }

    static class n extends r {
        n(String r2) {
            super(r2, null);
        }

        public float a(View r1) {
            return r1.getX();
        }

        public void b(View r1, float r2) {
            r1.setX(r2);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ float getValue(View r1) {
            return a(r1);
        }

        @Override // androidx.dynamicanimation.animation.f
        public /* bridge */ /* synthetic */ void setValue(View r1, float r2) {
            b(r1, r2);
        }
    }

    static class o {
        float a;
        float b;

        o() {
        }
    }

    public interface p {
        void a(b r1, boolean r2, float r3, float r4);
    }

    public interface q {
        void a(b r1, float r2, float r3);
    }

    public static abstract class r extends androidx.dynamicanimation.animation.f<View> {
        private r(String r1) {
            super(r1);
        }

        /* synthetic */ r(String r1, f r2) {
            this(r1);
        }
    }

    static {
        m = new f("translationX");
        n = new g("translationY");
        o = new h("translationZ");
        p = new i("scaleX");
        q = new j("scaleY");
        r = new k("rotation");
        s = new l("rotationX");
        t = new m("rotationY");
        u = new n("x");
        v = new a("y");
        w = new C0058b("z");
        x = new c("alpha");
        y = new d("scrollX");
        z = new e("scrollY");
    }

    <K> b(K r2, androidx.dynamicanimation.animation.f<K> r3) {
        this.b = Float.MAX_VALUE;
        this.g = Float.MAX_VALUE;
        this.h = -Float.MAX_VALUE;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.d = r2;
        this.e = r3;
        if (r3 != r) goto L5;
    L18:
        float r4 = 0.1f;
    L19:
        this.j = r4;
        return;
    L5:
        if (r3 == s) goto L18;
        if (r3 == t) goto L18;
        if (r3 != x) goto L13;
    L11:
        this.j = 0.00390625f;
        return;
    L13:
        if (r3 == p) goto L11;
        if (r3 == q) goto L11;
        r4 = 1.0f;
        goto L19
    }

    private void c(boolean r5) {
        int r0 = 0;
        this.f = false;
        androidx.dynamicanimation.animation.a.d().g(this);
        this.i = 0;
        this.c = false;
    L4:
        if (r0 >= this.k.size()) goto L9;
        if (this.k.get(r0) == null) goto L8;
        this.k.get(r0).a(this, r5, this.b, this.a);
    L8:
        r0 = r0 + 1;
        goto L4
    L9:
        g(this.k);
    }

    private float d() {
        return this.e.getValue(this.d);
    }

    private static <T> void g(ArrayList<T> r2) {
        int r0 = r2.size() - 1;
    L3:
        if (r0 < 0) goto L8;
        if (r2.get(r0) != null) goto L7;
        r2.remove(r0);
    L7:
        r0 = r0 - 1;
        goto L3
    }

    private void k() {
        if (this.f == true) goto L14;
        this.f = true;
        if (this.c == true) goto L7;
        this.b = d();
    L7:
        float r0 = this.b;
        if (r0 > this.g) goto L13;
        if (r0 < this.h) goto L13;
        androidx.dynamicanimation.animation.a.d().a(this, 0);
        return;
    L13:
        throw new IllegalArgumentException("Starting value need to be in between min value and max value");
    }

    @Override // androidx.dynamicanimation.animation.a.b
    @RestrictTo
    public boolean a(long r7) {
        long r0 = this.i;
        if (r0 != 0) goto L6;
        this.i = r7;
        h(this.b);
        return false;
    L6:
        this.i = r7;
        boolean r8 = l(r7 - r0);
        float r9 = Math.min(this.b, this.g);
        this.b = r9;
        float r10 = Math.max(r9, this.h);
        this.b = r10;
        h(r10);
        if (r8 == false) goto L9;
        c(false);
    L9:
        return r8;
    }

    public void b() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L9;
        if (this.f == false) goto L10;
        c(true);
        return;
    L10:
        return;
    L9:
        throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
    }

    float e() {
        return this.j * 0.75f;
    }

    public boolean f() {
        return this.f;
    }

    void h(float r4) {
        this.e.setValue(this.d, r4);
        int r5 = 0;
    L4:
        if (r5 >= this.l.size()) goto L9;
        if (this.l.get(r5) == null) goto L8;
        this.l.get(r5).a(this, this.b, this.a);
    L8:
        r5 = r5 + 1;
        goto L4
    L9:
        g(this.l);
    }

    public T i(float r1) {
        this.b = r1;
        this.c = true;
        return this;
    }

    public void j() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L9;
        if (this.f == true) goto L10;
        k();
        return;
    L10:
        return;
    L9:
        throw new AndroidRuntimeException("Animations may only be started on the main thread");
    }

    abstract boolean l(long r1);
}
