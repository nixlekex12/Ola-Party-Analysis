package com.yy.hiyo.mixmodule.auto;

import android.os.Message;
import com.yy.framework.core.m;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.mixmodule.a0;

/* JADX INFO: loaded from: classes8.dex */
public class a extends com.yy.framework.core.b {
    public a(m r2) {
        super(r2);
        z.i().p(com.yy.framework.core.e.b, this);
    }

    public static boolean tO() {
        return d.mP();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r2) {
        if (a0.A != r2.what) goto L6;
        b.d().e(getEnvironment());
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r2) {
        super.notify(r2);
        if (r2.a != com.yy.framework.core.e.b) goto L6;
        b.d().c();
        return;
    }
}
