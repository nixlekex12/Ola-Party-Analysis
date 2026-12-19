package com.yy.hiyo.emotion.base.gif;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    private final com.yy.hiyo.emotion.base.gif.provider.a a;
    private final int b;

    @Nullable
    private final GifEventHandler c;

    @Nullable
    private final d d;

    /* JADX INFO: renamed from: com.yy.hiyo.emotion.base.gif.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1809a {
        private com.yy.hiyo.emotion.base.gif.provider.a a;
        private int b;

        @Nullable
        private GifEventHandler c;

        @Nullable
        private d d;

        public C1809a() {
            this.b = 3;
        }

        @NotNull
        public final a a() {
            com.yy.hiyo.emotion.base.gif.provider.a r1 = this.a;
            if (r1 != null) goto L6;
            Intrinsics.x("gifProvider");
            r1 = null;
        L6:
            return new a(r1, this.b, this.c, this.d);
        }

        @NotNull
        public final C1809a b(@Nullable GifEventHandler r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final C1809a c(@NotNull com.yy.hiyo.emotion.base.gif.provider.a r2) {
            Intrinsics.checkNotNullParameter(r2, "gifProvider");
            this.a = r2;
            return this;
        }

        @NotNull
        public final C1809a d(@Nullable d r1) {
            this.d = r1;
            return this;
        }
    }

    public a(@NotNull com.yy.hiyo.emotion.base.gif.provider.a r2, int r3, @Nullable GifEventHandler r4, @Nullable d r5) {
        Intrinsics.checkNotNullParameter(r2, "gifProvider");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @Nullable
    public final GifEventHandler a() {
        return this.c;
    }

    @NotNull
    public final com.yy.hiyo.emotion.base.gif.provider.a b() {
        return this.a;
    }

    @Nullable
    public final d c() {
        return this.d;
    }

    public final int d() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        int r0 = ((this.a.hashCode() * 31) + this.b) * 31;
        GifEventHandler r1 = this.c;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        d r5 = this.d;
        if (r5 == null) goto L11;
        r2 = r5.hashCode();
    L11:
        return r4 + r2;
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "GIFConfig(gifProvider=" + this.a + ", numOfColumn=" + this.b + ", gifEventHandler=" + this.c + ", gifViewDelegate=" + this.d + ')';
    }
}
