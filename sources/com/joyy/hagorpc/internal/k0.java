package com.joyy.hagorpc.internal;

import com.joyy.hagorpc.INetworkClient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class k0 implements INetworkClient.b {

    @NotNull
    private final k a;

    @NotNull
    private final a b;

    @NotNull
    private final kotlinx.atomicfu.e<String> c;

    @NotNull
    private kotlinx.atomicfu.d d;
    private long e;
    private boolean f;
    private int g;
    private int h;
    private long i;
    private long j;
    private boolean k;

    @Metadata
    public interface a {
        void a(@NotNull String r1, long r2, int r4, @NotNull String r5);

        void b(@NotNull String r1, long r2, @NotNull byte[] r4);

        void c(@NotNull String r1, long r2);

        void d(@NotNull String r1, long r2, int r4, @NotNull String r5);
    }

    public k0(@NotNull k r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "webSocketCallback");
        this.a = r2;
        this.b = r3;
        this.c = kotlinx.atomicfu.b.g("");
        this.d = kotlinx.atomicfu.b.e(0);
    }

    private final int e(String r3) {
        if (kotlin.text.h.S(r3, "net::ERR_CONNECTION_TIMED_OUT", true) == false) goto L5;
    L68:
        return 4904;
    L5:
        if (kotlin.text.h.S(r3, "handshake timed out", true) == true) goto L68;
        if (kotlin.text.h.S(r3, "net::ERR_ADDRESS_UNREACHABLE", true) == true) goto L68;
        if (kotlin.text.h.S(r3, "net::ERR_NAME_NOT_RESOLVED", true) == true) goto L68;
        if (kotlin.text.h.S(r3, "net::ERR_INTERNET_DISCONNECTED", true) == true) goto L68;
        if (kotlin.text.h.S(r3, "net::ERR_TIMED_OUT", true) == true) goto L68;
        if (kotlin.text.h.S(r3, "net::ERR_CONNECTION_ABORTED", true) == true) goto L68;
        if (kotlin.text.h.S(r3, "UnknownHostException", true) == true) goto L68;
        if (kotlin.text.h.S(r3, "NoRouteToHostException", true) == true) goto L68;
        if (kotlin.text.h.S(r3, "ConnectException", true) == true) goto L68;
        if (kotlin.text.h.S(r3, "SocketTimeoutException", true) == true) goto L68;
        if (kotlin.text.h.S(r3, "Timeout Connecting to Server", true) == true) goto L68;
        if (kotlin.text.h.S(r3, "Code=-1001;", true) == true) goto L68;
        if (kotlin.text.h.S(r3, "Code=-1003;", true) == true) goto L68;
        if (kotlin.text.h.S(r3, "Code=-1004;", true) == true) goto L68;
        if (kotlin.text.h.S(r3, "Code=-1005;", true) == true) goto L68;
        if (kotlin.text.h.S(r3, "Code=-1006;", true) == true) goto L68;
        if (kotlin.text.h.S(r3, "Code=-1009;", true) == true) goto L68;
        if (kotlin.text.h.S(r3, "net::ERR_CERT_AUTHORITY_INVALID", true) == false) goto L42;
    L67:
        return 4903;
    L42:
        if (kotlin.text.h.S(r3, "net::ERR_CERT_DATE_INVALID", true) == true) goto L67;
        if (kotlin.text.h.S(r3, "net::ERR_CERT_COMMON_NAME_INVALID", true) == true) goto L67;
        if (kotlin.text.h.S(r3, "net::ERR_SSL_KEY_USAGE_INCOMPATIBLE", true) == true) goto L67;
        if (kotlin.text.h.S(r3, "net::ERR_CERT_INVALID", true) == true) goto L67;
        if (kotlin.text.h.S(r3, "SSLHandshakeException", true) == true) goto L67;
        if (kotlin.text.h.S(r3, "CertificateException", true) == true) goto L67;
        if (kotlin.text.h.S(r3, "SSLPeerUnverifiedException", true) == true) goto L67;
        if (kotlin.text.h.S(r3, "SSLProtocolException", true) == true) goto L67;
        if (kotlin.text.h.S(r3, "SSLKeyException", true) == true) goto L67;
        if (kotlin.text.h.S(r3, "SSLException", true) == true) goto L67;
        if (kotlin.text.h.S(r3, "Code=-1013;", true) == true) goto L67;
        if (kotlin.text.h.S(r3, "Code=-1012;", true) == true) goto L67;
        return 4900;
    }

    private final boolean h() {
        if (this.g <= 1) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // com.joyy.hagorpc.INetworkClient.b
    public void a(@NotNull String r24, @Nullable Integer r25) {
        Intrinsics.checkNotNullParameter(r24, "reason");
        boolean r1 = this.f;
        this.f = false;
        String r9 = g();
        if (r25 == null) goto L5;
        int r2 = r25.intValue();
    L6:
        int r10 = r2;
        this.b.a(r9, f(), r10, r24);
        com.joyy.hagorpc.j r15 = this.a.o();
        boolean r7 = h();
        int r11 = this.h;
        com.hago.kmmbase.c r3 = com.hago.kmmbase.c.a;
        r15.h(new com.joyy.hagorpc.j.a(r9, r10, r24, r1, r7, r11, r3.a() - this.e, this.i, r3.a() - this.j, null));
        return;
    L5:
        r2 = e(r24);
        goto L6
    }

    @Override // com.joyy.hagorpc.INetworkClient.b
    public void b(int r22, @NotNull String r23) {
        Intrinsics.checkNotNullParameter(r23, "reason");
        boolean r1 = this.f;
        this.f = false;
        String r9 = g();
        this.b.d(r9, f(), r22, r23);
        com.joyy.hagorpc.j r15 = this.a.o();
        boolean r7 = h();
        int r10 = this.h;
        com.hago.kmmbase.c r2 = com.hago.kmmbase.c.a;
        r15.h(new com.joyy.hagorpc.j.a(r9, r22, r23, r1, r7, r10, r2.a() - this.e, this.i, r2.a() - this.j, null));
    }

    @Override // com.joyy.hagorpc.INetworkClient.b
    public void c() {
        this.k = true;
        this.g++;
        this.f = true;
        int r9 = this.h;
        this.h = 0;
        String r4 = g();
        this.b.c(r4, f());
        com.joyy.hagorpc.j r1 = this.a.o();
        boolean r8 = h();
        com.hago.kmmbase.c r3 = com.hago.kmmbase.c.a;
        r1.c(new com.joyy.hagorpc.j.a(r4, 0, null, false, r8, r9, r3.a() - this.e, this.i, r3.a() - this.j, null));
    }

    @Override // com.joyy.hagorpc.INetworkClient.b
    public void d(@NotNull byte[] r5) {
        Intrinsics.checkNotNullParameter(r5, "bytes");
        this.b.b(g(), f(), r5);
    }

    public final long f() {
        return this.d.b();
    }

    @NotNull
    public final String g() {
        return this.c.b();
    }

    public final void i() {
        if (this.i > 0) goto L5;
    L6:
        this.i = com.hago.kmmbase.c.a.a();
    L8:
        if (this.j > 0) goto L10;
    L11:
        this.j = com.hago.kmmbase.c.a.a();
    L12:
        this.k = false;
        this.e = com.hago.kmmbase.c.a.a();
        this.h++;
        return;
    L10:
        if (this.k == false) goto L12;
    L5:
        if (this.k == false) goto L8;
        goto L6
    }

    public final void j() {
        this.c.c("");
        this.d.d(0);
        this.i = 0;
        this.j = 0;
        this.g = 0;
        this.h = 0;
        this.e = 0;
        this.f = false;
        this.k = false;
    }

    public final void k(long r2) {
        this.d.d(r2);
    }

    public final void l(@Nullable String r2) {
        kotlinx.atomicfu.e<String> r0 = this.c;
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r0.c(r2);
    }
}
