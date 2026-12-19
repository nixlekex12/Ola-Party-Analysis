package com.yy.hiyo.emotion.base;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    private final boolean a;

    @NotNull
    private final com.yy.hiyo.emotion.base.container.page.d b;

    @SourceDebugExtension
    public static final class a {
        private boolean a;
        private com.yy.hiyo.emotion.base.container.page.d b;

        public a() {
            this.a = true;
        }

        @NotNull
        public final b a() {
            boolean r1 = this.a;
            com.yy.hiyo.emotion.base.container.page.d r2 = this.b;
            if (r2 != null) goto L6;
            Intrinsics.x("pageEntityAdapter");
            r2 = null;
        L6:
            return new b(r1, r2);
        }

        @NotNull
        public final a b(boolean r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final a c(@NotNull com.yy.hiyo.emotion.base.container.page.d r2) {
            Intrinsics.checkNotNullParameter(r2, "pageEntityAdapter");
            this.b = r2;
            return this;
        }
    }

    public b(boolean r2, @NotNull com.yy.hiyo.emotion.base.container.page.d r3) {
        Intrinsics.checkNotNullParameter(r3, "pageEntityAdapter");
        this.a = r2;
        this.b = r3;
    }

    public final boolean a() {
        return this.a;
    }

    @NotNull
    public final com.yy.hiyo.emotion.base.container.page.d b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = r0;
        if (r0 == false) goto L6;
        r1 = 1;
    L6:
        return (r1 * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "EmoticonConfig(needBottomBar=" + this.a + ", pageEntityAdapter=" + this.b + ')';
    }
}
