package com.yy.mobile.framework.revenuesdk;

import com.yy.mobile.framework.revenuesdk.gift.IGiftService;
import com.yy.mobile.framework.revenuesdk.payapi.IAppPayService;

/* JADX INFO: loaded from: classes10.dex */
public interface b {
    String a();

    IGiftService c();

    IAppPayService f();

    void g(com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.a r1);

    void onDeliverResult(boolean r1, int r2, com.yy.mobile.framework.revenuesdk.baseapi.deliver.a r3);
}
