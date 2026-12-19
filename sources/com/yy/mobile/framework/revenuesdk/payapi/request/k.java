package com.yy.mobile.framework.revenuesdk.payapi.request;

import com.yy.mobile.framework.revenuesdk.payapi.PayType;
import com.yy.mobile.framework.revenuesdk.payapi.bean.PurchaseInfo;
import com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class k extends l {

    @Nullable
    private PurchaseInfo A;

    @Nullable
    private PayType B;
    private int C;

    @Nullable
    private String s;

    @Nullable
    private String t;

    @Nullable
    private String u;
    private int v;
    private int w;

    @Nullable
    private IPayMethod x;
    private int y;

    @Nullable
    private String z;

    public k() {
        this.u = "";
    }

    public final int I() {
        return this.w;
    }

    @Nullable
    public final String J() {
        return this.s;
    }

    public final int K() {
        return this.y;
    }

    @Nullable
    public final String L() {
        return this.u;
    }

    @Nullable
    public final IPayMethod M() {
        return this.x;
    }

    @Nullable
    public final PayType N() {
        return this.B;
    }

    @Nullable
    public final String O() {
        return this.z;
    }

    @Nullable
    public final PurchaseInfo P() {
        return this.A;
    }

    public final int Q() {
        return this.v;
    }

    @Nullable
    public final String R() {
        return this.t;
    }

    public final int S() {
        return this.C;
    }

    public final void T(int r1) {
        this.w = r1;
    }

    public final void U(@Nullable String r1) {
        this.s = r1;
    }

    public final void V(int r1) {
        this.y = r1;
    }

    public final void W(@Nullable String r1) {
        this.u = r1;
    }

    public final void X(@Nullable IPayMethod r1) {
        this.x = r1;
    }

    public final void Y(@Nullable PayType r1) {
        this.B = r1;
    }

    public final void Z(@Nullable String r1) {
        this.z = r1;
    }

    public final void a0(@Nullable PurchaseInfo r1) {
        this.A = r1;
    }

    public final void b0(int r1) {
        this.v = r1;
    }

    public final void c0(@Nullable String r1) {
        this.t = r1;
    }

    public final void d0(int r1) {
        this.C = r1;
    }

    @NotNull
    public String toString() {
        return "ReportPurchaseReqParams{cmd=" + e() + ", uid=" + q() + ", appId=" + b() + ", clientVersion =" + d() + ",requestTime = " + i() + ", clientVersion =" + d() + ", productid =" + this.z + ", retryCount =" + j() + ", intervalMs =" + h() + ", retryType =" + k() + ", timeOutMs =" + m() + ", data=" + this.s + ", sign=" + this.t + ",orderId = " + this.u + ",payType = " + this.B + ",subscriptionType = " + this.C + '}';
    }
}
