package com.hiyo.grace;

import com.hiyo.grace.exception.UnknownException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class x0<T> implements m0<T> {

    @NotNull
    private final u a;

    @NotNull
    private final m0<T> b;

    @NotNull
    private final String c;

    @Metadata
    public static final class a implements m0.a {
        final /* synthetic */ x0<T> a;
        final /* synthetic */ Request<T> b;
        final /* synthetic */ m0.a c;

        a(x0<T> r1, Request<T> r2, m0.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.hiyo.grace.m0.a
        public void a(@NotNull IOException r9) {
            Intrinsics.checkNotNullParameter(r9, "ex");
            long r5 = o0.a.c(r9);
            n0 r1 = x0.d(this.a).q();
            if (r1 == null) goto L5;
            r1.a(x0.d(this.a), x0.e(this.a), this.b, r5, r9);
        L5:
            m0.a r0 = this.c;
            if (r0 == null) goto L9;
            r0.a(r9);
            return;
        }

        @Override // com.hiyo.grace.m0.a
        public void b(@NotNull com.hiyo.grace.a r5) {
            Intrinsics.checkNotNullParameter(r5, "abstractResponse");
            n0 r0 = x0.d(this.a).q();
            if (r0 == null) goto L5;
            r0.c(x0.d(this.a), r5.j(), this.b);
        L5:
            m0.a r1 = this.c;
            if (r1 == null) goto L9;
            r1.b(r5);
            return;
        }
    }

    @Metadata
    public static final class b extends z1 {

        @NotNull
        private final kotlinx.atomicfu.a a;
        final /* synthetic */ x0<T> b;
        final /* synthetic */ Request<T> c;
        final /* synthetic */ z1 d;

        b(x0<T> r1, Request<T> r2, z1 r3) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
            this.a = kotlinx.atomicfu.b.a(false);
        }

        @Override // com.hiyo.grace.z1
        public void a(@Nullable y1 r10, int r11, @Nullable String r12) {
            n0 r1 = x0.d(this.b).q();
            if (r1 == null) goto L10;
            u r2 = x0.d(this.b);
            if (r10 == null) goto L8;
            String r0 = r10.a();
            if (r0 == null) goto L8;
        L9:
            r1.e(r2, r0, this.a.c(), this.c, r11, r12);
        L8:
            r0 = x0.e(this.b);
        L10:
            z1 r3 = this.d;
            if (r3 == null) goto L14;
            r3.a(r10, r11, r12);
            return;
        }

        @Override // com.hiyo.grace.z1
        public void b(@Nullable y1 r2, int r3, @Nullable String r4) {
            z1 r0 = this.d;
            if (r0 == null) goto L6;
            r0.b(r2, r3, r4);
            return;
        }

        @Override // com.hiyo.grace.z1
        public void c(@Nullable y1 r10, int r11, @Nullable Throwable r12) {
            if (r12 != null) goto L4;
            r12 = new UnknownException(r12);
        L4:
            n0 r1 = x0.d(this.b).q();
            if (r1 == null) goto L12;
            u r2 = x0.d(this.b);
            if (r10 == null) goto L10;
            String r0 = r10.a();
            if (r0 == null) goto L10;
        L11:
            r1.h(r2, r0, this.a.c(), this.c, r11, r12);
        L10:
            r0 = x0.e(this.b);
        L12:
            z1 r3 = this.d;
            if (r3 == null) goto L16;
            r3.c(r10, r11, r12);
            return;
        }

        @Override // com.hiyo.grace.z1
        public void d(@Nullable y1 r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "text");
            z1 r0 = this.d;
            if (r0 == null) goto L6;
            r0.d(r2, r3);
            return;
        }

        @Override // com.hiyo.grace.z1
        public void e(@Nullable y1 r2, @NotNull byte[] r3) {
            Intrinsics.checkNotNullParameter(r3, "bytes");
            z1 r0 = this.d;
            if (r0 == null) goto L6;
            r0.e(r2, r3);
            return;
        }

        @Override // com.hiyo.grace.z1
        public void f(@Nullable y1 r5, @Nullable r1<?> r6, @Nullable String r7) {
            if (this.a.a(false, true) == false) goto L12;
            n0 r0 = x0.d(this.b).q();
            if (r0 == null) goto L12;
            u r1 = x0.d(this.b);
            if (r5 == null) goto L10;
            String r2 = r5.a();
            if (r2 == null) goto L10;
        L11:
            r0.d(r1, r2, this.c);
        L10:
            r2 = x0.e(this.b);
        L12:
            z1 r3 = this.d;
            if (r3 == null) goto L16;
            r3.f(r5, r6, r7);
            return;
        }
    }

    public x0(@NotNull u r2, @NotNull m0<T> r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "netCall");
        Intrinsics.checkNotNullParameter(r4, "targetNetwork");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static final /* synthetic */ u d(x0 r0) {
        return r0.a;
    }

    public static final /* synthetic */ String e(x0 r0) {
        return r0.c;
    }

    @Override // com.hiyo.grace.m0
    @NotNull
    public y1 a(@NotNull Request<T> r3, @Nullable z1 r4) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return this.b.a(r3, new b(this, r3, r4));
    }

    @Override // com.hiyo.grace.m0
    @NotNull
    public com.hiyo.grace.a b(@NotNull Request<T> r9) throws IOException {
        Intrinsics.checkNotNullParameter(r9, "request");
        com.hiyo.grace.a r0 = this.b.b(r9);     // Catch: IOException -> L7
        n0 r1 = this.a.q();     // Catch: IOException -> L7
        if (r1 == null) goto L6;
        r1.c(this.a, r0.j(), r9);     // Catch: IOException -> L7
    L6:
        return r0;
    L7:
        e = move-exception;
        long r5 = o0.a.c(e);
        n0 r2 = this.a.q();
        if (r2 == null) goto L11;
        r2.a(this.a, this.c, r9, r5, e);
    L11:
        throw e;
    }

    @Override // com.hiyo.grace.m0
    public void c(@NotNull Request<T> r3, @Nullable m0.a r4) {
        Intrinsics.checkNotNullParameter(r3, "request");
        this.b.c(r3, new a(this, r3, r4));
    }

    @Override // com.hiyo.grace.m0
    public void cancel() {
        this.b.cancel();
    }

    @Override // com.hiyo.grace.m0
    public void disconnect() {
        this.b.disconnect();
    }
}
