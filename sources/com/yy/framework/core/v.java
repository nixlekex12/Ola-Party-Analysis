package com.yy.framework.core;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class v extends c {
    private WeakReference<s> b;
    private WeakReference<o> c;

    private static class a {
        private static v a;

        static {
            a = new v(null);
        }

        static /* bridge */ /* synthetic */ v a() {
            return a;
        }
    }

    private static class b extends Handler {
        private WeakReference<v> a;

        public b(v r2) {
            super(Looper.getMainLooper());
            this.a = new WeakReference(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            if (r3.what == 1) goto L6;
            return;
        L6:
            if (this.a.get() == null) goto L15;
            Message r4 = (Message) r3.obj;
            if (com.hgrouter.utils.b.c() == false) goto L16;
            com.yy.base.a.n(this.a.get());
            if (this.a.get() == null) goto L17;
            s r0 = v.o(this.a.get());
            if (r0 == null) goto L18;
            r0.a(r4, false);
            return;
        L18:
            return;
        L17:
            return;
        L16:
            return;
        }
    }

    private v() {
        this.a = new b(this);
    }

    /* synthetic */ v(w r1) {
        this();
    }

    static /* bridge */ /* synthetic */ s o(v r0) {
        return r0.s();
    }

    private Message p(int r2, int r3, int r4, Object r5) {
        if ((r5 instanceof Message) == false) goto L5;
        Message r6 = (Message) r5;
    L6:
        Message r7 = Message.obtain();
        r7.what = 1;
        r7.obj = r6;
        return r7;
    L5:
        Message r0 = Message.obtain();
        r0.what = r2;
        r0.arg1 = r3;
        r0.arg2 = r4;
        r0.obj = r5;
        r6 = r0;
        goto L6
    }

    private void q(int r3) {
        if (com.yy.base.a.b == false) goto L10;
        s r0 = s();
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.d(r3) == true) goto L12;
        r0.b(r3);
        com.yy.base.a.d("MsgDispatcher", new RuntimeException(r3 + " not find handler!"));
        return;
    L12:
        return;
    }

    public static v r() {
        com.yy.base.a.o(a.a().s(), "msg handler is null");
        return a.a();
    }

    private s s() {
        WeakReference<s> r0 = this.b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    public static void t(s r1, o r2) {
        a.a().x(r1, r2);
    }

    private void x(s r2, o r3) {
        this.b = new WeakReference(r2);
        this.c = new WeakReference(r3);
    }

    @Override // com.yy.framework.core.c
    public void d(int r2, int r3, int r4, Object r5) {
        q(r2);
        this.a.sendMessage(p(r2, r3, r4, r5));
    }

    @Override // com.yy.framework.core.c
    public void f(int r2, int r3, int r4, Object r5, long r6) {
        q(r2);
        this.a.sendMessageDelayed(p(r2, r3, r4, r5), r6);
    }

    @Override // com.yy.framework.core.c
    public Object n(Message r4) {
        if (com.hgrouter.utils.b.c() == true) goto L5;
        com.yy.base.a.q("sendMessageSync", "non-ui thread, 注意线程安全", new Object[0]);
    L5:
        com.yy.base.a.n(this.b);
        WeakReference<s> r0 = this.b;
        if (r0 == null) goto L9;
        com.yy.base.a.n(r0.get());
    L9:
        if (s() != null) goto L11;
        return null;
    L11:
        return s().a(r4, true);
    }

    protected void u(int r2, com.yy.framework.core.b r3) {
        WeakReference<o> r0 = this.c;
        if (r0 == null) goto L8;
        o r1 = r0.get();
        if (r1 == null) goto L9;
        r1.f(r2, r3);
        return;
    L9:
        return;
    }

    public void v(Message r4) {
        if (r4 == null) goto L5;
        d(r4.what, r4.arg1, r4.arg2, r4);
        return;
    }

    public void w(Message r8, long r9) {
        if (r8 == null) goto L5;
        f(r8.what, r8.arg1, r8.arg2, r8, r9);
        return;
    }

    protected void y(int r2, com.yy.framework.core.b r3) {
        WeakReference<o> r0 = this.c;
        if (r0 == null) goto L8;
        o r1 = r0.get();
        if (r1 == null) goto L9;
        r1.e(r2, r3);
        return;
    L9:
        return;
    }
}
