package com.hiyo.networkcronet;

import com.hiyo.grace.Request;
import com.hiyo.grace.common.RedirectHostManager;
import com.hiyo.grace.exception.GraceCodeException;
import com.hiyo.grace.m0;
import com.hiyo.grace.o0;
import com.hiyo.grace.y1;
import com.hiyo.grace.z1;
import com.hiyo.networkcronet.impl.CronetWebSocketFactory;
import com.yy.hago.cronet.r;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class CronetStack<T> implements m0<T> {

    @NotNull
    public static final a e = null;

    @NotNull
    private final k a;

    @Nullable
    private final Object b;

    @Nullable
    private com.yy.hago.cronet.a c;

    @NotNull
    private final kotlin.j d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b implements com.yy.hago.cronet.b {
        final /* synthetic */ CronetStack<T> a;
        final /* synthetic */ Request<T> b;
        final /* synthetic */ m0.a c;

        b(CronetStack<T> r1, Request<T> r2, m0.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hago.cronet.b
        public void a(@NotNull com.yy.hago.cronet.a r2, @NotNull r r3) {
            Intrinsics.checkNotNullParameter(r2, "call");
            Intrinsics.checkNotNullParameter(r3, "response");
            CronetStack.e(this.a, this.b, r3);
            m0.a r4 = this.c;
            if (r4 == null) goto L6;
            r4.b(new f(r3));
            return;
        }

        @Override // com.yy.hago.cronet.b
        public void b(@NotNull com.yy.hago.cronet.a r2, @NotNull IOException r3) {
            Intrinsics.checkNotNullParameter(r2, "call");
            Intrinsics.checkNotNullParameter(r3, "e");
            m0.a r4 = this.c;
            if (r4 == null) goto L6;
            r4.a(CronetStack.f(this.a, r3));
            return;
        }
    }

    static {
        e = new a(null);
    }

    public CronetStack(@NotNull k r2, @Nullable Object r3) {
        Intrinsics.checkNotNullParameter(r2, "mNetwork");
        this.a = r2;
        this.b = r3;
        this.d = kotlin.k.b(new CronetStack$mWsFactory$2(this));
    }

    public static final /* synthetic */ k d(CronetStack r0) {
        return r0.a;
    }

    public static final /* synthetic */ void e(CronetStack r0, Request r1, r r2) {
        r0.i(r1, r2);
    }

    public static final /* synthetic */ GraceCodeException f(CronetStack r0, IOException r1) {
        return r0.j(r1);
    }

    private final void g(Request<T> r6) {
        this.c = this.a.c().D(e.a.b(this.a.b(), r6, this.b, null));
    }

    private final CronetWebSocketFactory h() {
        return (CronetWebSocketFactory) this.d.getValue();
    }

    private final void i(Request<?> r4, r r5) {
        if (r5 == null) goto L16;
        if (r4 == null) goto L17;
        String r0 = r5.d("X-Redirect-Ip");
        if (r0 != null) goto L7;
    L10:
        boolean r2 = true;
    L11:
        if (r2 == true) goto L18;
        String r6 = com.hiyo.grace.bridge.d.d(r4.A());
        if (r6 == null) goto L19;
        RedirectHostManager.e(this.a.b(), r6, r5.g(), r0, false);
        this.a.d().c(r6, "receive redirect ip");
        this.a.b().i("CronetStack", "receive " + r0 + " from header, close connection of host: " + r6);
        return;
    L19:
        return;
    L18:
        return;
    L7:
        if (r0.length() == 0) goto L10;
        r2 = false;
        goto L11
    L17:
        return;
    }

    private final GraceCodeException j(IOException r5) {
        return new GraceCodeException(o0.a.c(r5), r5.getMessage(), r5);
    }

    @Override // com.hiyo.grace.m0
    @NotNull
    public y1 a(@NotNull Request<T> r3, @Nullable z1 r4) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return h().b(r3, r4, this.b);
    }

    @Override // com.hiyo.grace.m0
    @NotNull
    public com.hiyo.grace.a b(@NotNull Request<T> r3) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "request");
        g(r3);
        com.yy.hago.cronet.a r0 = this.c;     // Catch: IOException -> L5
        Intrinsics.e(r0);     // Catch: IOException -> L5
        r r1 = r0.execute();     // Catch: IOException -> L5
        i(r3, r1);     // Catch: IOException -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "response");     // Catch: IOException -> L5
        return new f(r1);
    L5:
        e = move-exception;
        throw j(e);
    }

    @Override // com.hiyo.grace.m0
    public void c(@NotNull Request<T> r3, @Nullable m0.a r4) {
        Intrinsics.checkNotNullParameter(r3, "request");
        g(r3);
        com.yy.hago.cronet.a r0 = this.c;
        if (r0 == null) goto L6;
        r0.d(new b(this, r3, r4));
        return;
    }

    @Override // com.hiyo.grace.m0
    public void cancel() {
        com.yy.hago.cronet.a r0 = this.c;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    @Override // com.hiyo.grace.m0
    public void disconnect() {
        com.yy.hago.cronet.a r0 = this.c;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }
}
