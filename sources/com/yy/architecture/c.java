package com.yy.architecture;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c<R> {

    public static final class a extends c {

        @NotNull
        private final Exception a;

        public a(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "exception");
            super(null);
            this.a = r2;
        }

        @NotNull
        public final Exception a() {
            return this.a;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof a) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.a, ((a) r4).a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @Override // com.yy.architecture.c
        @NotNull
        public String toString() {
            return "Error(exception=" + this.a + ')';
        }
    }

    public static final class b extends c {

        @NotNull
        public static final b a = null;

        static {
            a = new b();
        }

        private b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.yy.architecture.c$c, reason: collision with other inner class name */
    public static final class C0796c<T> extends c<T> {
        private final T a;

        public C0796c(T r2) {
            super(null);
            this.a = r2;
        }

        public final T a() {
            return this.a;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof C0796c) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.a, ((C0796c) r4).a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            T r0 = this.a;
            if (r0 != null) goto L6;
            return 0;
        L6:
            return r0.hashCode();
        }

        @Override // com.yy.architecture.c
        @NotNull
        public String toString() {
            return "Success(data=" + this.a + ')';
        }
    }

    private c() {
    }

    public /* synthetic */ c(DefaultConstructorMarker r1) {
        this();
    }

    @NotNull
    public String toString() {
        if ((this instanceof C0796c) == false) goto L7;
        StringBuilder r0 = new StringBuilder();
        r0.append("Success[data=");
        Object r2 = ((C0796c) this).a();
    L5:
        r0.append(r2);
        r0.append(']');
        return r0.toString();
    L7:
        if ((this instanceof a) == false) goto L10;
        r0 = new StringBuilder();
        r0.append("Error[exception=");
        r2 = ((a) this).a();
        goto L5
    L10:
        if (Intrinsics.c(this, b.a) == false) goto L14;
        return "Loading";
    L14:
        throw new NoWhenBranchMatchedException();
    }
}
