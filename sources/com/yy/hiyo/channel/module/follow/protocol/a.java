package com.yy.hiyo.channel.module.follow.protocol;

import com.yy.base.taskexecutor.u;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.follow.protocol.a$a, reason: collision with other inner class name */
    class RunnableC1401a implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.follow.a a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;

        RunnableC1401a(com.yy.hiyo.channel.follow.a r1, int r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onFail(this.b, this.c);
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.follow.a a;
        final /* synthetic */ Object b;

        b(com.yy.hiyo.channel.follow.a r1, Object r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onSuccess(this.b);
        }
    }

    public static void a(com.yy.hiyo.channel.follow.a r0, int r1, String r2) {
        if (r0 != null) goto L4;
        return;
    L4:
        r0.onFail(r1, r2);
    }

    public static void b(com.yy.hiyo.channel.follow.a r1, int r2, String r3) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (u.O() == false) goto L7;
        r1.onFail(r2, r3);
        return;
    L7:
        u.W(new RunnableC1401a(r1, r2, r3));
    }

    public static <T> void c(com.yy.hiyo.channel.follow.a<T> r1, T r2) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (u.O() == false) goto L7;
        r1.onSuccess(r2);
        return;
    L7:
        u.W(new b(r1, r2));
    }
}
