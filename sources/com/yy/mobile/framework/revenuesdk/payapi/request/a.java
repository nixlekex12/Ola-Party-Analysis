package com.yy.mobile.framework.revenuesdk.payapi.request;

import com.yy.mobile.framework.revenuesdk.payapi.PayType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a extends l {

    @NotNull
    public static final C2668a F = null;
    private int A;

    @Nullable
    private String B;
    private int C;

    @Nullable
    private String D;
    private int E;
    private int s;

    @Nullable
    private String t;

    @Nullable
    private String u;
    private double v;
    private int w;
    private int x;

    @Nullable
    private PayType y;

    @Nullable
    private String z;

    /* JADX INFO: renamed from: com.yy.mobile.framework.revenuesdk.payapi.request.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2668a {
        private C2668a() {
        }

        public /* synthetic */ C2668a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final a a(@NotNull a r2) {
            Intrinsics.checkNotNullParameter(r2, "other");
            a r0 = new a();
            r0.a(r2);
            return r0;
        }
    }

    static {
        F = new C2668a(null);
    }

    public a() {
        this.D = "";
    }

    public final int I() {
        return this.w;
    }

    public final int J() {
        return this.s;
    }

    public final int K() {
        return this.A;
    }

    @Nullable
    public final String L() {
        return this.D;
    }

    @Nullable
    public final String M() {
        return this.t;
    }

    @Nullable
    public final String N() {
        return this.u;
    }

    @Nullable
    public final PayType O() {
        return this.y;
    }

    @Nullable
    public final String P() {
        return this.z;
    }

    public final int Q() {
        return this.E;
    }

    @Nullable
    public final String R() {
        return this.B;
    }

    public final int S() {
        return this.x;
    }

    public final double T() {
        return this.v;
    }

    public final int U() {
        return this.C;
    }

    public final void V(int r1) {
        this.w = r1;
    }

    public final void W(int r1) {
        this.s = r1;
    }

    public final void X(int r1) {
        this.A = r1;
    }

    public final void Y(@Nullable String r1) {
        this.D = r1;
    }

    public final void Z(@Nullable String r1) {
        this.t = r1;
    }

    public final void a0(@Nullable String r1) {
        this.u = r1;
    }

    public final void b0(@Nullable PayType r1) {
        this.y = r1;
    }

    public final void c0(@Nullable String r1) {
        this.z = r1;
    }

    public final void d0(int r1) {
        this.E = r1;
    }

    public final void e0(@Nullable String r1) {
        this.B = r1;
    }

    public final void f0(double r1) {
        this.v = r1;
    }

    public final void g0(int r1) {
        this.C = r1;
    }

    @NotNull
    public String toString() {
        return "ChargeCurrencyReqParams{cmd=" + e() + ", uid=" + q() + ", appId=" + b() + ", clientVersion =" + d() + ",requestTime = " + i() + ", clientVersion =" + d() + ", retryCount =" + j() + ", intervalMs =" + h() + ", retryType =" + k() + ", timeOutMs =" + m() + ", cid=" + this.w + ", sid=" + this.x + ",payType = " + this.y + ", productId =" + this.z + ",subscriptionType = " + this.C + ",oldProductId = " + this.D + ",prorationMode = " + this.E + '}';
    }
}
