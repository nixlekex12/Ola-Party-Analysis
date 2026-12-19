package com.pgl.ssdk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class Q extends Handler {
    protected WeakReference<a> a;

    public interface a {
        void a(Message r1);
    }

    public Q(Looper r1, a r2) {
        super(r1);
        if (r2 == null) goto L6;
        this.a = new WeakReference(r2);
        return;
    }

    @Override // android.os.Handler
    public void handleMessage(Message r2) {
        WeakReference<a> r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        a r1 = r0.get();
        if (r1 == null) goto L10;
        if (r2 == null) goto L11;
        r1.a(r2);
        return;
    L11:
        return;
    }
}
