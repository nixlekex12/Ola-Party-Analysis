package com.yy.mobile.framework.revenuesdk.payapi.callbackresult;

import com.yy.mobile.framework.revenuesdk.payapi.bean.m;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class j {
    private final long a;
    private final List<m> b;

    public j(long r1, List<m> r3) {
        this.a = r1;
        this.b = r3;
    }

    public String toString() {
        return "UserCouponStoreResult{serverCurrentTime=" + this.a + ", userCouponStoreList=" + this.b + '}';
    }
}
