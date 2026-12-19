package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
class s extends Handler {
    final /* synthetic */ r a;

    s(r r1, Looper r2) {
        this.a = r1;
        super(r2);
    }

    @Override // android.os.Handler
    public void handleMessage(Message r4) {
        r.b r0 = (r.b) r4.obj;
        int r1 = r4.what;
        if (r1 != 0) goto L6;
        r0.a();
    L8:
        super.handleMessage(r4);
        return;
    L6:
        if (r1 != 1) goto L8;
        r0.c();
        goto L8
    }
}
