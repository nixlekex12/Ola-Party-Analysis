package com.yy.mobile.framework.revenuesdk.payapi.callbackresult;

import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class f {
    private final int a;
    private final List<com.yy.mobile.framework.revenuesdk.payapi.bean.h> b;

    public f(int r1, List<com.yy.mobile.framework.revenuesdk.payapi.bean.h> r2) {
        this.a = r1;
        this.b = r2;
    }

    public List<com.yy.mobile.framework.revenuesdk.payapi.bean.h> a() {
        return this.b;
    }

    public String toString() {
        return "ProductListResult{currencyType=" + this.a + ", productInfoList=" + this.b + '}';
    }
}
