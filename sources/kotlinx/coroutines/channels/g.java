package kotlinx.coroutines.channels;

import kotlin.PublishedApi;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InternalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@JvmInline
public final class g<T> {

    @NotNull
    public static final b b = null;

    @NotNull
    private static final c c = null;

    @Nullable
    private final Object a;

    public static final class a extends c {

        @JvmField
        @Nullable
        public final Throwable a;

        public a(@Nullable Throwable r1) {
            this.a = r1;
        }

        public boolean equals(@Nullable Object r2) {
            if ((r2 instanceof a) == true) goto L5;
        L7:
            return false;
        L5:
            if (Intrinsics.c(this.a, ((a) r2).a) == false) goto L7;
            return true;
        }

        public int hashCode() {
            Throwable r0 = this.a;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.hashCode();
        }

        @Override // kotlinx.coroutines.channels.g.c
        @NotNull
        public String toString() {
            return "Closed(" + this.a + ')';
        }
    }

    @InternalCoroutinesApi
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @InternalCoroutinesApi
        @NotNull
        public final <E> Object a(@Nullable Throwable r2) {
            return g.c(new a(r2));
        }

        @InternalCoroutinesApi
        @NotNull
        public final <E> Object b() {
            return g.c(g.a());
        }

        @InternalCoroutinesApi
        @NotNull
        public final <E> Object c(E r1) {
            return g.c(r1);
        }
    }

    public static class c {
        public c() {
        }

        @NotNull
        public String toString() {
            return "Failed";
        }
    }

    static {
        b = new b(null);
        c = new c();
    }

    @PublishedApi
    private /* synthetic */ g(Object r1) {
        this.a = r1;
    }

    public static final /* synthetic */ c a() {
        return c;
    }

    public static final /* synthetic */ g b(Object r1) {
        return new g(r1);
    }

    @PublishedApi
    @NotNull
    public static <T> Object c(@Nullable Object r0) {
        return r0;
    }

    public static boolean d(Object r2, Object r3) {
        if ((r3 instanceof g) == true) goto L6;
        return false;
    L6:
        if (Intrinsics.c(r2, ((g) r3).k()) == true) goto L8;
        return false;
    L8:
        return true;
    }

    @Nullable
    public static final Throwable e(Object r2) {
        if ((r2 instanceof a) == false) goto L5;
        a r3 = (a) r2;
    L6:
        if (r3 != null) goto L8;
        return null;
    L8:
        return r3.a;
    L5:
        r3 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final T f(Object r1) {
        if ((r1 instanceof c) == false) goto L7;
        return null;
    L7:
        return r1;
    }

    public static int g(Object r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.hashCode();
    }

    public static final boolean h(Object r0) {
        return r0 instanceof a;
    }

    public static final boolean i(Object r0) {
        return !(r0 instanceof c);
    }

    @NotNull
    public static String j(Object r2) {
        if ((r2 instanceof a) == false) goto L6;
        return ((a) r2).toString();
    L6:
        return "Value(" + r2 + ')';
    }

    public boolean equals(Object r2) {
        return d(this.a, r2);
    }

    public int hashCode() {
        return g(this.a);
    }

    public final /* synthetic */ Object k() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return j(this.a);
    }
}
