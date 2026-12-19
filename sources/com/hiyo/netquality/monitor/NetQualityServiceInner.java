package com.hiyo.netquality.monitor;

import com.hiyo.grace.a0;
import com.hiyo.grace.i0;
import com.hiyo.grace.n0;
import com.hiyo.netquality.detect.NetworkType;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class NetQualityServiceInner implements com.hiyo.netquality.api.a {

    @NotNull
    public static final a f = null;

    @Nullable
    private a0 a;

    @Nullable
    private com.hiyo.netquality.api.b b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j e;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public NetQualityServiceInner() {
        this.c = k.b(new NetQualityServiceInner$mQualityContext$2(this));
        this.d = k.b(new NetQualityServiceInner$requestMonitor$2(this));
        this.e = k.b(new NetQualityServiceInner$sQualityStrategy$2(this));
    }

    public static final /* synthetic */ a0 b(NetQualityServiceInner r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.hiyo.netquality.api.b c(NetQualityServiceInner r0) {
        return r0.b;
    }

    public static final /* synthetic */ NetQualityServiceInner$mQualityContext$2.a m(NetQualityServiceInner r0) {
        return r0.o();
    }

    private final NetQualityServiceInner$mQualityContext$2.a o() {
        return (NetQualityServiceInner$mQualityContext$2.a) this.c.getValue();
    }

    private final com.hiyo.netquality.monitor.a p() {
        return (com.hiyo.netquality.monitor.a) this.d.getValue();
    }

    private final NetworkQualityStrategy q() {
        return (NetworkQualityStrategy) this.e.getValue();
    }

    @Override // com.hiyo.grace.b0
    public void a(@NotNull a0 r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        if (Intrinsics.c(this.a, r4) == true) goto L19;
        this.a = r4;
        Iterator<T> r0 = q().g().iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        n0.a r1 = (n0.a) r0.next();
        n0 r2 = r4.q();
        if (r2 == null) goto L6;
        r2.f(r4, r1);
        goto L6
    L10:
        n0 r3 = r4.q();
        if (r3 == null) goto L20;
        r3.f(r4, p());
        return;
    L20:
        return;
    }

    @Override // com.hiyo.netquality.api.a
    public void d(@NotNull com.hiyo.netquality.api.b r2) {
        Intrinsics.checkNotNullParameter(r2, "configProvider");
        this.b = r2;
    }

    @Override // com.hiyo.netquality.api.a
    public void f(@Nullable i r2) {
        q().n(r2);
    }

    @Override // com.hiyo.netquality.api.a
    @NotNull
    public NetworkType g() {
        return q().f();
    }

    @Override // com.hiyo.netquality.api.a
    @NotNull
    public com.hiyo.netquality.api.c getContext() {
        return o();
    }

    @Override // com.hiyo.netquality.api.a
    @Nullable
    public i0 j() {
        return q().h();
    }

    @Override // com.hiyo.netquality.api.a
    @NotNull
    public c l() {
        return p();
    }

    @Override // com.hiyo.netquality.api.a
    public void n(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        q().m(r2);
    }
}
