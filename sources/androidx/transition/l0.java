package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
class l0 {
    private static final y0 a = null;
    static final Property<View, Float> b = null;
    static final Property<View, Rect> c = null;

    static class a extends Property<View, Float> {
        a(Class r1, String r2) {
            super(r1, r2);
        }

        public Float a(View r1) {
            return Float.valueOf(l0.c(r1));
        }

        public void b(View r1, Float r2) {
            l0.h(r1, r2.floatValue());
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ Float get(View r1) {
            return a(r1);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ void set(View r1, Float r2) {
            b(r1, r2);
        }
    }

    static class b extends Property<View, Rect> {
        b(Class r1, String r2) {
            super(r1, r2);
        }

        public Rect a(View r1) {
            return ViewCompat.y(r1);
        }

        public void b(View r1, Rect r2) {
            ViewCompat.F0(r1, r2);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ Rect get(View r1) {
            return a(r1);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ void set(View r1, Rect r2) {
            b(r1, r2);
        }
    }

    static {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 < 29) goto L7;
        y0 r1 = new x0();
    L5:
        a = r1;
        b = new a(Float.class, "translationAlpha");
        c = new b(Rect.class, "clipBounds");
        return;
    L7:
        if (r0 < 23) goto L10;
        r1 = new w0();
        goto L5
    L10:
        if (r0 < 22) goto L12;
        r1 = new u0();
        goto L5
    L12:
        r1 = new s0();
        goto L5
    }

    static void a(@NonNull View r1) {
        a.a(r1);
    }

    static k0 b(@NonNull View r1) {
        return new j0(r1);
    }

    static float c(@NonNull View r1) {
        return a.c(r1);
    }

    static b1 d(@NonNull View r1) {
        return new a1(r1);
    }

    static void e(@NonNull View r1) {
        a.d(r1);
    }

    static void f(@NonNull View r1, @Nullable Matrix r2) {
        a.e(r1, r2);
    }

    static void g(@NonNull View r6, int r7, int r8, int r9, int r10) {
        a.f(r6, r7, r8, r9, r10);
    }

    static void h(@NonNull View r1, float r2) {
        a.g(r1, r2);
    }

    static void i(@NonNull View r1, int r2) {
        a.h(r1, r2);
    }

    static void j(@NonNull View r1, @NonNull Matrix r2) {
        a.i(r1, r2);
    }

    static void k(@NonNull View r1, @NonNull Matrix r2) {
        a.j(r1, r2);
    }
}
