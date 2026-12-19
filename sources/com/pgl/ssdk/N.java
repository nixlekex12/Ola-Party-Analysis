package com.pgl.ssdk;

import android.os.HandlerThread;

/* JADX INFO: loaded from: classes4.dex */
public class N extends Q implements O {
    private final HandlerThread b;

    N(HandlerThread r2, Q.a r3) {
        super(r2.getLooper(), r3);
        this.b = r2;
    }

    public void a(String r3) {
        HandlerThread r0 = this.b;
        if (r0 == null) goto L6;
        r0.setName(com.yy.base.taskexecutor.hook.f.f(r3, "\u200bcom.pgl.ssdk.N"));
        return;
    }
}
