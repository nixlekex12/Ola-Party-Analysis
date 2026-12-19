package com.hiyo.grace;

import com.hiyo.grace.exception.GraceCodeException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class r1<T> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.hiyo.grace.a a;

    @Nullable
    private final T b;

    @Nullable
    private final s1 c;

    @Nullable
    private Request<T> d;
    private int e;

    @Nullable
    private IOException f;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final <T> r1<T> a(@Nullable s1 r10, @NotNull com.hiyo.grace.a r11) {
            Intrinsics.checkNotNullParameter(r11, "rawResponse");
            String r1 = null;
            r1<T> r0 = new r1(r11, 0 == true ? 1 : 0, r10, 0 == true ? 1 : 0);
            String r12 = r11.i();
            s1 r2 = r11.a();     // Catch: Exception -> L9
            if (r2 == null) goto L11;
            byte[] r3 = r2.b();     // Catch: Exception -> L9
            if (r3 == null) goto L8;
            r1 = com.hiyo.grace.bridge.d.k(r3, com.hiyo.grace.bridge.b.e());     // Catch: Exception -> L9
        L8:
            r12 = r1;
        L11:
            r1.a(r0, new GraceCodeException(r11.c(), "response is fail, detail=" + r12, null, 4, null));
            return r0;
        L9:
            e = move-exception;
            e.printStackTrace();
            goto L11
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final <T> r1<T> b(@Nullable T r18, @NotNull com.hiyo.grace.a r19) {
            Intrinsics.checkNotNullParameter(r19, "rawResponse");
            if (r19.h() == false) goto L13;
            r1<T> r2 = new r1(r19, r18, null, 0 == true ? 1 : 0);
            if (r18 == null) goto L7;
        L11:
            return r2;
        L7:
            if (r19.c() == 204) goto L11;
            if (r19.c() == 205) goto L11;
            r1.b(r2, 38);
            r1.a(r2, new GraceCodeException(r19.c(), "response body is null", null, 4, null));
            goto L11
        L13:
            throw new GraceCodeException(37, "rawResponse must be successful response", null, 4, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final <T> r1<T> c(T r3, @NotNull com.hiyo.grace.a r4) {
            Intrinsics.checkNotNullParameter(r4, "rawResponse");
            return new r1(r4, r3, null, 0 == true ? 1 : 0);
        }
    }

    static {
        g = new a(null);
    }

    private r1(com.hiyo.grace.a r1, T r2, s1 r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public /* synthetic */ r1(com.hiyo.grace.a r1, Object r2, s1 r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void a(r1 r0, IOException r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void b(r1 r0, int r1) {
        r0.e = r1;
    }

    @Nullable
    public final T c() {
        return this.b;
    }

    @Nullable
    public final IOException d() {
        return this.f;
    }

    public final int e() {
        int r0 = this.e;
        if (r0 == 0) goto L6;
        return r0;
    L6:
        return this.a.c();
    }

    @Nullable
    public final k0 f() {
        s1 r0 = this.a.a();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.e();
    }

    @Nullable
    public final Request<T> g() {
        return this.d;
    }

    public final boolean h() {
        if (this.e == 0) goto L6;
        return false;
    L6:
        return this.a.h();
    }

    @Nullable
    public final String i() {
        return this.a.i();
    }

    @NotNull
    public final com.hiyo.grace.a j() {
        return this.a;
    }

    @Nullable
    public final Request<T> k() {
        return this.d;
    }

    public final void l(@Nullable Request<T> r1) {
        this.d = r1;
    }

    @NotNull
    public String toString() {
        return this.a.toString();
    }
}
