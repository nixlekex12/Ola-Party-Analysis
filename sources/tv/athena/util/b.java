package tv.athena.util;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public abstract class b<L, R> {

    @Metadata
    public static final class a<R> extends b {
        private final R a;

        public a(R r2) {
            super(null);
            this.a = r2;
        }

        public boolean equals(@Nullable Object r2) {
            if (this != r2) goto L4;
            return true;
        L4:
            if ((r2 instanceof a) == true) goto L6;
            return false;
        L6:
            if (Intrinsics.c(this.a, ((a) r2).a) == true) goto L13;
            return false;
        L13:
            return true;
        }

        public int hashCode() {
            R r0 = this.a;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.hashCode();
        }

        @NotNull
        public String toString() {
            return "Right(b=" + this.a + ")";
        }
    }

    private b() {
    }

    public /* synthetic */ b(DefaultConstructorMarker r1) {
        this();
    }

    @NotNull
    public final <R> a<R> a(R r2) {
        return new a(r2);
    }
}
