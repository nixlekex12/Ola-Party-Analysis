package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class j {

    static /* synthetic */ class a {
    }

    public static final class b {
        private final String a;
        private final C0363b b;
        private C0363b c;
        private boolean d;
        private boolean e;

        private static final class a extends C0363b {
            private a() {
                super(null);
            }

            /* synthetic */ a(a r1) {
                this();
            }
        }

        /* JADX INFO: renamed from: com.google.common.base.j$b$b, reason: collision with other inner class name */
        private static class C0363b {

            @CheckForNull
            String a;

            @CheckForNull
            Object b;

            @CheckForNull
            C0363b c;

            private C0363b() {
            }

            /* synthetic */ C0363b(a r1) {
                this();
            }
        }

        private b(String r3) {
            C0363b r0 = new C0363b(null);
            this.b = r0;
            this.c = r0;
            this.d = false;
            this.e = false;
            this.a = (String) o.p(r3);
        }

        /* synthetic */ b(String r1, a r2) {
            this(r1);
        }

        private C0363b e() {
            C0363b r0 = new C0363b(null);
            this.c.c = r0;
            this.c = r0;
            return r0;
        }

        private b f(@CheckForNull Object r2) {
            e().b = r2;
            return this;
        }

        private b g(String r2, @CheckForNull Object r3) {
            C0363b r0 = e();
            r0.b = r3;
            r0.a = (String) o.p(r2);
            return this;
        }

        private a h() {
            a r0 = new a(null);
            this.c.c = r0;
            this.c = r0;
            return r0;
        }

        private b i(String r2, Object r3) {
            a r0 = h();
            r0.b = r3;
            r0.a = (String) o.p(r2);
            return this;
        }

        private static boolean k(Object r3) {
            if ((r3 instanceof CharSequence) == false) goto L10;
            if (((CharSequence) r3).length() == 0) goto L29;
            return false;
        L29:
            return true;
        L10:
            if ((r3 instanceof Collection) == false) goto L14;
            return ((Collection) r3).isEmpty();
        L14:
            if ((r3 instanceof Map) == false) goto L18;
            return ((Map) r3).isEmpty();
        L18:
            if ((r3 instanceof Optional) == false) goto L22;
            return !((Optional) r3).isPresent();
        L22:
            if (r3.getClass().isArray() == true) goto L24;
            return false;
        L24:
            if (Array.getLength(r3) == 0) goto L30;
            return false;
        L30:
            return true;
        }

        @CanIgnoreReturnValue
        public b a(String r1, double r2) {
            return i(r1, String.valueOf(r2));
        }

        @CanIgnoreReturnValue
        public b b(String r1, int r2) {
            return i(r1, String.valueOf(r2));
        }

        @CanIgnoreReturnValue
        public b c(String r1, long r2) {
            return i(r1, String.valueOf(r2));
        }

        @CanIgnoreReturnValue
        public b d(String r1, @CheckForNull Object r2) {
            return g(r1, r2);
        }

        @CanIgnoreReturnValue
        public b j(@CheckForNull Object r1) {
            return f(r1);
        }

        public String toString() {
            boolean r0 = this.d;
            boolean r1 = this.e;
            StringBuilder r2 = new StringBuilder(32);
            r2.append(this.a);
            r2.append('{');
            C0363b r3 = this.b.c;
            String r4 = "";
        L3:
            if (r3 == null) goto L22;
            Object r5 = r3.b;
            if ((r3 instanceof a) == true) goto L12;
            if (r5 != null) goto L9;
            if (r0 == false) goto L12;
        L21:
            r3 = r3.c;
            goto L3
        L9:
            if (r1 == false) goto L12;
            if (k(r5) == true) goto L21;
        L12:
            r2.append(r4);
            String r6 = r3.a;
            if (r6 == null) goto L15;
            r2.append(r6);
            r2.append('=');
        L15:
            if (r5 != null) goto L17;
        L19:
            r2.append(r5);
        L20:
            r4 = ", ";
            goto L21
        L17:
            if (r5.getClass().isArray() == false) goto L19;
            String r7 = Arrays.deepToString(new Object[]{r5});
            r2.append(r7, 1, r7.length() - 1);
            goto L20
        L22:
            r2.append('}');
            return r2.toString();
        }
    }

    public static <T> T a(@CheckForNull T r0, T r1) {
        if (r0 == null) goto L4;
        return r0;
    L4:
        if (r1 == null) goto L7;
        return r1;
    L7:
        throw new NullPointerException("Both parameters are null");
    }

    public static b b(Object r2) {
        return new b(r2.getClass().getSimpleName(), null);
    }
}
