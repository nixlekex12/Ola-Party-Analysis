package com.yy.hiyo.ktvtool.list.searchsong;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes8.dex */
class a extends Handler {
    private WeakReference<InterfaceC1993a> a;

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.list.searchsong.a$a, reason: collision with other inner class name */
    public interface InterfaceC1993a {
        void handleMessage(Message r1);
    }

    public a(Looper r1, InterfaceC1993a r2) {
        super(r1);
        this.a = new WeakReference(r2);
    }

    @Override // android.os.Handler
    public void handleMessage(Message r2) {
        InterfaceC1993a r0 = this.a.get();
        if (r0 == null) goto L6;
        r0.handleMessage(r2);
        return;
    }
}
