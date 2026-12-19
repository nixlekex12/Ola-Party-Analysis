package com.yy.hiyo.module.preconnect;

import android.os.Message;
import com.yy.framework.core.d;
import com.yy.framework.core.k;
import com.yy.framework.core.m;

/* JADX INFO: loaded from: classes8.dex */
public class a extends k {
    private b a;

    public a(m r1) {
        super(r1);
        this.a = b.a();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r2) {
        super.handleMessage(r2);
        int r0 = d.MSG_ENTER_LOGIN;
        int r3 = r2.what;
        if (r0 != r3) goto L6;
        this.a.d();
        return;
    L6:
        if (d.MSG_ENTER_CHANNEL != r3) goto L9;
        this.a.c();
        return;
    L9:
        if (d.MSG_ENTER_RECHARGE != r3) goto L14;
        this.a.e();
        return;
    }
}
