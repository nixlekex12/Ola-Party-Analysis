package com.yy.hiyo.record.common.mtv.musiclib.search.model;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes9.dex */
class a extends Handler {
    private WeakReference<InterfaceC2264a> a;

    /* JADX INFO: renamed from: com.yy.hiyo.record.common.mtv.musiclib.search.model.a$a, reason: collision with other inner class name */
    public interface InterfaceC2264a {
        void handleMessage(Message r1);
    }

    public a(Looper r1, InterfaceC2264a r2) {
        super(r1);
        this.a = new WeakReference(r2);
    }

    @Override // android.os.Handler
    public void handleMessage(Message r2) {
        InterfaceC2264a r0 = this.a.get();
        if (r0 == null) goto L6;
        r0.handleMessage(r2);
        return;
    }
}
