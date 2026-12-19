package com.yy.hiyo.ktvtool.list.searchsong;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes8.dex */
public class k implements com.yy.hiyo.ktvtool.list.searchsong.a.InterfaceC1993a {
    private String a;
    private b b;
    private c c;
    private com.yy.hiyo.ktvtool.list.searchsong.a d;

    static /* synthetic */ class a {
    }

    public interface b {
        void M(String r1);
    }

    private class c implements Runnable {
        final /* synthetic */ k a;

        private c(k r1) {
            this.a = r1;
        }

        /* synthetic */ c(k r1, a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            k.a(this.a).sendEmptyMessage(1);
        }
    }

    public k(Looper r3) {
        this.c = new c(this, null);
        this.d = new com.yy.hiyo.ktvtool.list.searchsong.a(r3, this);
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.list.searchsong.a a(k r0) {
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

    @Override // com.yy.hiyo.ktvtool.list.searchsong.a.InterfaceC1993a
    public void handleMessage(Message r2) {
        b r3 = this.b;
        if (r3 == null) goto L6;
        r3.M(this.a);
        return;
    }
}
