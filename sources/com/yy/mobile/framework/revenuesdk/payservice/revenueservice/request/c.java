package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request;

import com.yy.mobile.framework.revenuesdk.payapi.request.g;
import com.yy.mobile.framework.revenuesdk.payapi.request.h;
import com.yy.mobile.framework.revenuesdk.payapi.request.i;
import com.yy.mobile.framework.revenuesdk.payapi.request.k;
import com.yy.mobile.framework.revenuesdk.payapi.request.l;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.j;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.n;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.p;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.r;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.t;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.v;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.x;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c {

    @Metadata
    public static final class a extends com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a {
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ b f;

        a(int r1, int r2, String r3, String r4, b r5) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
            this.e = r4;
            this.f = r5;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a
        public void a() {
            this.a = new com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.b(this.b, this.c, 0, this.d, this.e, this.f.getProtocol());
        }
    }

    public c() {
    }

    private final com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a b(int r8, int r9, String r10, String r11, b r12) {
        return new a(r8, r9, r10, r11, r12);
    }

    @Nullable
    public final <T extends l> com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a a(int r22, int r23, @NotNull T r24) {
        Intrinsics.checkNotNullParameter(r24, "params");
        if (r22 != 1005) goto L5;
        r r8 = new r("", r24.q(), r24.b(), r24.r());
        return b(r22, r23, r24.n(), r24.p(), r8);
    L5:
        if (r22 != 1052) goto L7;
        com.yy.mobile.framework.revenuesdk.payapi.request.c r0 = (com.yy.mobile.framework.revenuesdk.payapi.request.c) r24;
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.f r13 = new com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.f(r0.l(), r0.n(), r0.q(), r0.b(), r0.J(), r0.r(), r0.L(), r0.K(), r0.I());
        return b(r22, r23, r0.n(), r0.p(), r13);
    L7:
        if (r22 != 1054) goto L9;
        v r5 = new v((i) r24);
        return b(r22, r23, r24.n(), r24.p(), r5);
    L9:
        if (r22 != 1021) goto L11;
        h r1 = (h) r24;
        j r11 = new j(r1.q(), r1.b(), r1.r(), r1.I(), r1.l(), r1.n(), r1.g());
        return b(r22, r23, r1.n(), r1.p(), r11);
    L11:
        if (r22 != 1022) goto L13;
        com.yy.mobile.framework.revenuesdk.payapi.request.a r2 = (com.yy.mobile.framework.revenuesdk.payapi.request.a) r24;
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.a r20 = new com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.a(r2.q(), r2.S(), r2.b(), r2.r(), r2.J(), r2.l(), r2.M(), r2.N(), r2.T(), r2.I(), true, r2.R(), r2.g(), r2.d(), r2.n());
        return b(r22, r23, r2.n(), r2.p(), r20);
    L13:
        if (r22 != 1025) goto L15;
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.d r6 = new com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.d((com.yy.mobile.framework.revenuesdk.payapi.request.b) r24);
        return b(r22, r23, r24.n(), r24.p(), r6);
    L15:
        if (r22 != 1026) goto L17;
        com.yy.mobile.framework.revenuesdk.payapi.request.e r3 = (com.yy.mobile.framework.revenuesdk.payapi.request.e) r24;
        n r12 = new n(r3.l(), r3.q(), r3.b(), r3.r(), r3.J(), r3.I(), r3.n());
        return b(r22, r23, r3.n(), r3.p(), r12);
    L17:
        if (r22 != 1060) goto L19;
        g r4 = (g) r24;
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.h r14 = new com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.h(r4.q(), r4.b(), r4.J(), r4.I(), r4.l(), r4.n(), r4.g());
        return b(r22, r23, r4.n(), r4.p(), r14);
    L19:
        if (r22 == 1061) goto L29;
        switch(r22) {
            case 1045: goto L27;
            case 1046: goto L25;
            case 1047: goto L23;
            default: goto L22;
        };
    L23:
        com.yy.mobile.framework.revenuesdk.payapi.request.f r7 = (com.yy.mobile.framework.revenuesdk.payapi.request.f) r24;
        t r15 = new t(r7.l(), r7.q(), r7.b(), r7.n(), r7.I(), r7.J(), r7.L(), r7.M(), r7.K());
        return b(r22, r23, r7.n(), r7.p(), r15);
    L25:
        com.yy.mobile.framework.revenuesdk.payapi.request.j r9 = (com.yy.mobile.framework.revenuesdk.payapi.request.j) r24;
        p r16 = new p(r9.q(), r23, r9.r(), r9.I(), r9.l(), r9.n(), r9.J());
        return b(r22, r23, r9.n(), r24.p(), r16);
    L27:
        k r10 = (k) r24;
        x r17 = new x(r10.q(), r10.Q(), r10.b(), r10.r(), r10.I(), r10.l(), r10.n(), r10.J(), r10.R(), r24.g());
        return b(r22, r23, r10.n(), r24.p(), r17);
    L22:
        return new com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a();
    L29:
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.l r18 = new com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.l((com.yy.mobile.framework.revenuesdk.payapi.request.d) r24);
        return b(r22, r23, r24.n(), r24.p(), r18);
    }
}
