package com.yy.hiyo.record.common.mtv.musiclib.search.model;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes9.dex */
public class d implements com.yy.hiyo.record.common.mtv.musiclib.search.model.a.InterfaceC2264a {
    private String a;
    private b b;
    private c c;
    private com.yy.hiyo.record.common.mtv.musiclib.search.model.a d;

    static /* synthetic */ class a {
    }

    public interface b {
        void M(String r1);
    }

    private class c implements Runnable {
        final /* synthetic */ d a;

        private c(d r1) {
            this.a = r1;
        }

        /* synthetic */ c(d r1, a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            d.a(this.a).sendEmptyMessage(1);
        }
    }

    public d(Looper r3) {
        this.c = new c(this, null);
        this.d = new com.yy.hiyo.record.common.mtv.musiclib.search.model.a(r3, this);
    }

    static /* synthetic */ com.yy.hiyo.record.common.mtv.musiclib.search.model.a a(d r0) {
        return r0.d;
    }

    public void b(String r4) {
        this.a = r4;
        c r5 = this.c;
        if (r5 == null) goto L5;
        this.d.removeCallbacks(r5);
    L5:
        this.d.postDelayed(this.c, 500);
    }

    public void c(b r1) {
        this.b = r1;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.search.model.a.InterfaceC2264a
    public void handleMessage(Message r2) {
        b r3 = this.b;
        if (r3 == null) goto L6;
        r3.M(this.a);
        return;
    }
}
