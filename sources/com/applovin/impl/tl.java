package com.applovin.impl;

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class tl implements ha {
    private static final List b = null;
    private final Handler a;

    static /* synthetic */ class a {
    }

    private static final class b implements ha.a {
        private Message a;
        private tl b;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        private void b() {
            this.a = null;
            this.b = null;
            tl.a(this);
        }

        public b a(Message r1, tl r2) {
            this.a = r1;
            this.b = r2;
            return this;
        }

        @Override // com.applovin.impl.ha.a
        public void a() {
            ((Message) a1.a(this.a)).sendToTarget();
            b();
        }

        public boolean a(Handler r2) {
            boolean r3 = r2.sendMessageAtFrontOfQueue((Message) a1.a(this.a));
            b();
            return r3;
        }
    }

    static {
        b = new ArrayList(50);
    }

    public tl(Handler r1) {
        this.a = r1;
    }

    private static b a() {
        List r0 = b;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (r0.isEmpty() == false) goto L7;
        b r1 = new b(null);     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = (b) r0.remove(r0.size() - 1);     // Catch: Throwable -> L10
        goto L8
    }

    static /* synthetic */ void a(b r0) {
        b(r0);
    }

    private static void b(b r3) {
        List r0 = b;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (r0.size() >= 50) goto L7;
        r0.add(r3);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    @Override // com.applovin.impl.ha
    public ha.a a(int r3, int r4, int r5) {
        return a().a(this.a.obtainMessage(r3, r4, r5), this);
    }

    @Override // com.applovin.impl.ha
    public ha.a a(int r3, int r4, int r5, Object r6) {
        return a().a(this.a.obtainMessage(r3, r4, r5, r6), this);
    }

    @Override // com.applovin.impl.ha
    public ha.a a(int r3, Object r4) {
        return a().a(this.a.obtainMessage(r3, r4), this);
    }

    @Override // com.applovin.impl.ha
    public void a(Object r2) {
        this.a.removeCallbacksAndMessages(r2);
    }

    @Override // com.applovin.impl.ha
    public boolean a(int r2) {
        return this.a.hasMessages(r2);
    }

    @Override // com.applovin.impl.ha
    public boolean a(int r2, long r3) {
        return this.a.sendEmptyMessageAtTime(r2, r3);
    }

    @Override // com.applovin.impl.ha
    public boolean a(ha.a r2) {
        return ((b) r2).a(this.a);
    }

    @Override // com.applovin.impl.ha
    public boolean a(Runnable r2) {
        return this.a.post(r2);
    }

    @Override // com.applovin.impl.ha
    public void b(int r2) {
        this.a.removeMessages(r2);
    }

    @Override // com.applovin.impl.ha
    public boolean c(int r2) {
        return this.a.sendEmptyMessage(r2);
    }

    @Override // com.applovin.impl.ha
    public ha.a d(int r3) {
        return a().a(this.a.obtainMessage(r3), this);
    }
}
