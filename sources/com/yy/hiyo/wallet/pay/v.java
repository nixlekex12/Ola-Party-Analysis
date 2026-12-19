package com.yy.hiyo.wallet.pay;

import android.os.Message;
import com.yy.appbase.risk.RiskSdk;
import com.yy.hiyo.wallet.base.w;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class v extends com.yy.framework.core.k {
    public v(@Nullable com.yy.framework.core.m r1) {
        super(r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r2) {
        super.handleMessage(r2);
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.what != w.d) goto L9;
        RiskSdk.a.d();
        return;
    }
}
