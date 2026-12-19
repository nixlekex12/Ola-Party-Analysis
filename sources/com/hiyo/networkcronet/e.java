package com.hiyo.networkcronet;

import com.hiyo.grace.Request;
import com.hiyo.grace.common.RedirectHostManager;
import com.hiyo.grace.f0;
import com.hiyo.grace.k0;
import com.hiyo.grace.l0;
import com.hiyo.grace.r0;
import com.hiyo.grace.w0;
import com.hiyo.grace.x;
import com.hiyo.grace.y;
import com.yy.hago.cronet.m;
import com.yy.hago.cronet.n;
import com.yy.hago.cronet.o;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class e {

    @NotNull
    public static final e a = null;

    @Metadata
    public static final class a extends o {
        final /* synthetic */ com.hiyo.grace.d a;

        a(com.hiyo.grace.d r1) {
            this.a = r1;
        }

        @Override // com.yy.hago.cronet.o
        @Nullable
        public com.yy.hago.cronet.k c() {
            com.hiyo.grace.d r0 = this.a;
            if (r0 == null) goto L5;
            k0 r1 = r0.b();
        L6:
            if (r1 != null) goto L9;
            return null;
        L9:
            return com.yy.hago.cronet.k.b(r1.toString());
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.yy.hago.cronet.o
        public void f(@NotNull BufferedSink r2) throws IOException {
            Intrinsics.checkNotNullParameter(r2, "sink");
            com.hiyo.grace.d r0 = this.a;
            if (r0 == null) goto L6;
            r0.d(r2);
            return;
        }
    }

    static {
        a = new e();
    }

    private e() {
    }

    public static /* synthetic */ void a(w0.a r0, int r1, long r2, long r4) {
        f(r0, r1, r2, r4);
    }

    private final o c(com.hiyo.grace.d r2) {
        if ((r2 instanceof y) == false) goto L6;
        y r3 = (y) r2;
        Intrinsics.e(r3);
        return new b(r3);
    L6:
        if ((r2 instanceof l0) == false) goto L9;
        l0 r4 = (l0) r2;
        Intrinsics.e(r4);
        return new c(r4);
    L9:
        if ((r2 instanceof x) == false) goto L12;
        return d((x) r2);
    L12:
        if ((r2 instanceof w0) == false) goto L15;
        return e((w0) r2);
    L15:
        return new a(r2);
    }

    private final com.yy.hago.cronet.h d(x r6) {
        k0 r0 = r6.b();
        File r2 = r6.e();
        long r3 = r6.f();
        if (r0 != null) goto L5;
        com.yy.hago.cronet.k r7 = null;
    L7:
        return new com.yy.hago.cronet.h(r2, r3, r7);
    L5:
        r7 = com.yy.hago.cronet.k.b(r0.toString());
        goto L7
    }

    private final m e(w0 r4) {
        com.hiyo.grace.d r0 = r4.g();
        final w0.a r5 = r4.f();
        return new m(c(r0), new d(r5));
    }

    private static final void f(w0.a r0, int r1, long r2, long r4) {
        if (r0 == null) goto L5;
        r0.a(r1, r2, r4);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final <T> n b(@NotNull r0.a r17, @NotNull Request<?> r18, @Nullable Object r19, @Nullable Function2<? super String, ? super Boolean, Unit> r20) {
        Intrinsics.checkNotNullParameter(r17, "context");
        Intrinsics.checkNotNullParameter(r18, "request");
        if (kotlin.text.h.z("GET", r18.G(), true) == true) goto L5;
        o r3 = c(r18.b());
    L6:
        String r7 = r18.M();
        String r8 = com.hiyo.grace.bridge.d.d(r7);
        if (r8 != null) goto L9;
        r8 = "";
    L9:
        String r9 = RedirectHostManager.b(r17, r8);
        String r10 = com.hiyo.grace.bridge.d.i(r7, r9);
        f0 r11 = r18.F();
        int r12 = r11.e();
        com.yy.hago.cronet.i.a r13 = new com.yy.hago.cronet.i.a();
        int r14 = 0;
    L10:
        if (r14 >= r12) goto L12;
        r13.a(r11.b(r14), r11.g(r14));
        r14 = r14 + 1;
        goto L10
    L12:
        if (r9 != null) goto L14;
    L17:
        boolean r6 = true;
    L18:
        if (r6 == true) goto L25;
        r13.d("Host");
        r13.a("Host", r8);
        com.hago.kmmbase.g r15 = r17.logger();
        if (r15 == null) goto L22;
        String r16 = String.format("request host: " + r8 + " use direct ip: " + r9, new Object[0]);
        Intrinsics.checkNotNullExpressionValue(r16, "format(\n                …ectIp\",\n                )");
        r15.i("CronetStack", r16);
    L22:
        r13.a("X-IP-Direct", "1");
        if (r20 == null) goto L28;
        Boolean r21 = Boolean.TRUE;
    L27:
        r20.invoke(r8, r21);
    L28:
        n.a r0 = new n.a().l(com.hiyo.netlibbase.e.a.a(r10)).c(r18.e()).f(r18.G(), r3).b((int) r18.d()).h((int) r18.I()).e(r13.c()).d(r17.b().w().f());
        if (r19 == null) goto L31;
        r0.k(r19);
    L31:
        Iterator<Map.Entry<Object, Object>> r1 = r18.x().entrySet().iterator();
    L33:
        if (r1.hasNext() == false) goto L35;
        Object r2 = r1.next().getValue();
        r0.j(r2.getClass(), r2);
        goto L33
    L35:
        n r4 = r0.a();
        Intrinsics.checkNotNullExpressionValue(r4, "builder.build()");
        return r4;
    L25:
        if (r20 == null) goto L28;
        r21 = Boolean.FALSE;
        goto L27
    L14:
        if (r9.length() == 0) goto L17;
        r6 = false;
        goto L18
    L5:
        r3 = null;
        goto L6
    }
}
