package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.util.Locale;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class n {
    private static final Logger a = null;
    private static final m b = null;

    static /* synthetic */ class a {
    }

    private static final class b implements m {
        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        @Override // com.google.common.base.m
        public e a(String r2) {
            return new JdkPattern(Pattern.compile(r2));
        }

        @Override // com.google.common.base.m
        public boolean b() {
            return true;
        }
    }

    static {
        a = Logger.getLogger(n.class.getName());
        b = d();
    }

    private n() {
    }

    static e a(String r1) {
        o.p(r1);
        return b.a(r1);
    }

    @CheckForNull
    static String b(@CheckForNull String r1) {
        if (f(r1) == false) goto L6;
        return null;
    L6:
        return r1;
    }

    static String c(double r2) {
        return String.format(Locale.ROOT, "%.4g", new Object[]{Double.valueOf(r2)});
    }

    private static m d() {
        return new b(null);
    }

    static boolean e() {
        return b.b();
    }

    static boolean f(@CheckForNull String r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.isEmpty() == true) goto L7;
        return false;
    }

    static long g() {
        return System.nanoTime();
    }
}
