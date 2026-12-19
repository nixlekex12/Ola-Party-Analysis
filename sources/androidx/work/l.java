package androidx.work;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public interface l {

    @SuppressLint({"SyntheticAccessor"})
    @RestrictTo
    public static final b.c a = null;

    @SuppressLint({"SyntheticAccessor"})
    @RestrictTo
    public static final b.C0102b b = null;

    static /* synthetic */ class a {
    }

    public static abstract class b {

        public static final class a extends b {
            private final Throwable a;

            public a(@NonNull Throwable r1) {
                this.a = r1;
            }

            @NonNull
            public Throwable a() {
                return this.a;
            }

            @NonNull
            public String toString() {
                return String.format("FAILURE (%s)", new Object[]{this.a.getMessage()});
            }
        }

        /* JADX INFO: renamed from: androidx.work.l$b$b, reason: collision with other inner class name */
        public static final class C0102b extends b {
            private C0102b() {
            }

            /* synthetic */ C0102b(a r1) {
                this();
            }

            @NonNull
            public String toString() {
                return "IN_PROGRESS";
            }
        }

        public static final class c extends b {
            private c() {
            }

            /* synthetic */ c(a r1) {
                this();
            }

            @NonNull
            public String toString() {
                return "SUCCESS";
            }
        }

        @RestrictTo
        b() {
        }
    }

    static {
        a r1 = null;
        a = new b.c(r1);
        b = new b.C0102b(r1);
    }
}
