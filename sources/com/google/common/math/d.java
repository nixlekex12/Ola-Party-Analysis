package com.google.common.math;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.o;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@Beta
@GwtIncompatible
public abstract class d {

    static /* synthetic */ class a {
    }

    public static final class b {
        private final double a;
        private final double b;

        private b(double r1, double r3) {
            this.a = r1;
            this.b = r3;
        }

        /* synthetic */ b(double r1, double r3, a r5) {
            this(r1, r3);
        }

        public d a(double r5) {
            o.d(!Double.isNaN(r5));
            if (com.google.common.math.b.c(r5) == false) goto L7;
            return new C0376d(r5, this.b - (this.a * r5));
        L7:
            return new e(this.a);
        }
    }

    private static final class c extends d {
        static final c a = null;

        static {
            a = new c();
        }

        private c() {
        }

        public String toString() {
            return "NaN";
        }
    }

    /* JADX INFO: renamed from: com.google.common.math.d$d, reason: collision with other inner class name */
    private static final class C0376d extends d {
        final double a;
        final double b;

        C0376d(double r1, double r3) {
            this.a = r1;
            this.b = r3;
        }

        public String toString() {
            return String.format("y = %g * x + %g", new Object[]{Double.valueOf(this.a), Double.valueOf(this.b)});
        }
    }

    private static final class e extends d {
        final double a;

        e(double r1) {
            this.a = r1;
        }

        public String toString() {
            return String.format("x = %g", new Object[]{Double.valueOf(this.a)});
        }
    }

    public d() {
    }

    public static d a() {
        return c.a;
    }

    public static d b(double r3) {
        o.d(com.google.common.math.b.c(r3));
        return new C0376d(0.0d, r3);
    }

    public static b c(double r7, double r9) {
        if (com.google.common.math.b.c(r7) == true) goto L5;
    L7:
        boolean r0 = false;
    L8:
        o.d(r0);
        return new b(r7, r9, null);
    L5:
        if (com.google.common.math.b.c(r9) == false) goto L7;
        r0 = true;
        goto L8
    }

    public static d d(double r1) {
        o.d(com.google.common.math.b.c(r1));
        return new e(r1);
    }
}
