package com.hiyo.networkcronet.ext;

import com.hiyo.grace.Grace;
import com.hiyo.grace.c0;
import com.hiyo.grace.i0;
import com.hiyo.grace.p0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b extends o {

    @NotNull
    public static final a d = null;

    @NotNull
    private final p0 b;

    @NotNull
    private final i0 c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.hiyo.networkcronet.ext.b$b, reason: collision with other inner class name */
    @Metadata
    private static final class RunnableC0513b implements Runnable {

        @NotNull
        private final Runnable a;

        public RunnableC0513b(@NotNull Runnable r2) {
            Intrinsics.checkNotNullParameter(r2, "r");
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Grace.n.c() == false) goto L8;
            this.a.run();
            return;
        L8:
            this.a.run();     // Catch: Throwable -> L7
            return;
        }
    }

    static {
        d = new a(null);
    }

    public b(@NotNull final p0 r2, @NotNull i0 r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(new com.hiyo.networkcronet.ext.a(r2));
        this.b = r2;
        this.c = r3;
    }

    public static /* synthetic */ void c(p0 r0, Runnable r1) {
        d(r0, r1);
    }

    private static final void d(p0 r2, Runnable r3) {
        Intrinsics.checkNotNullParameter(r2, "$context");
        c0 r4 = r2.queue();
        if (r4 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r4.execute(new RunnableC0513b(r3));
        return;
    }

    @Override // org.chromium.net.o
    public void b(int r1, long r2, int r4) {
        if (r4 == 0) goto L9;
        if (r4 != 1) goto L6;
        this.c.a(r1, 0);
        return;
    L6:
        if (r4 == 2) goto L9;
        return;
    L9:
        this.c.a(r1, 1);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 == null) goto L8;
        Class<?> r2 = r4.getClass();
    L10:
        if (Intrinsics.c(b.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r4, "null cannot be cast to non-null type com.hiyo.networkcronet.ext.CronetRttWatcher");
        if (Intrinsics.c(this.c, ((b) r4).c) == true) goto L15;
        return false;
    L15:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public int hashCode() {
        return this.c.hashCode();
    }
}
