package com.yy.mobile.framework.revenuesdk.gift.requestparam;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c {

    @NotNull
    public static final b e = null;
    private final long a;
    private final int b;
    private final int c;

    @NotNull
    private final List<Integer> d;

    @Metadata
    public static final class a {
        private final long a;
        private final int b;
        private final int c;

        @NotNull
        private List<Integer> d;

        public a(long r1, int r3, int r4) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
            this.d = r.m();
        }

        @NotNull
        public final c a() {
            return new c(this.a, this.b, this.c, this.d);
        }

        @NotNull
        public final a b(@NotNull List<Integer> r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.d = r.U0(r2);
            return this;
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final a a(long r2, int r4, int r5) {
            return new a(r2, r4, r5);
        }
    }

    static {
        e = new b(null);
    }

    public c(long r2, int r4, int r5, @NotNull List<Integer> r6) {
        Intrinsics.checkNotNullParameter(r6, "partTypeList");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
    }

    @JvmStatic
    @NotNull
    public static final a e(long r1, int r3, int r4) {
        return e.a(r1, r3, r4);
    }

    @NotNull
    public final List<Integer> a() {
        return this.d;
    }

    public final int b() {
        return this.c;
    }

    public final long c() {
        return this.a;
    }

    public final int d() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof c) == true) goto L8;
        return false;
    L8:
        c r9 = (c) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b) * 31) + this.c) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetPropsPartsParam(uid=" + this.a + ", usedChannel=" + this.b + ", propId=" + this.c + ", partTypeList=" + this.d + ')';
    }
}
