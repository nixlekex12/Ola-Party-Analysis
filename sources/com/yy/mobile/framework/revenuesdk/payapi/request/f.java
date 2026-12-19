package com.yy.mobile.framework.revenuesdk.payapi.request;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class f extends l {
    private int s;
    private boolean t;
    private int u;
    private int v;
    private boolean w;

    public f() {
    }

    public final int I() {
        return this.s;
    }

    public final boolean J() {
        return this.t;
    }

    public final boolean K() {
        return this.w;
    }

    public final int L() {
        return this.u;
    }

    public final int M() {
        return this.v;
    }

    @NotNull
    public String toString() {
        return "ChargeCurrencyReqParams{cmd=" + e() + "uid=" + q() + ", seq=" + l() + ", appId=" + b() + ", ticket =" + n() + ",goodsType = " + this.s + ", hasUsed =" + this.t + ", page =" + this.u + ", pageSize =" + this.v + ", includeExpire =" + this.w + '}';
    }
}
