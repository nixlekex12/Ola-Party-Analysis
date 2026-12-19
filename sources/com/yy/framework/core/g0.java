package com.yy.framework.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;

/* JADX INFO: loaded from: classes5.dex */
public class g0 {
    LayoutInflater a;
    Handler b;
    d c;
    c d;
    private Handler.Callback e;

    class a implements Handler.Callback {
        final /* synthetic */ g0 a;

        a(g0 r1) {
            this.a = r1;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r6) {
            c r7 = (c) r6.obj;
            if (r7.d != null) goto L10;
            int r0 = r7.c;
            if (r0 != 0) goto L9;
            Log.w("AsyncLayoutInflater", "request 被手动释放了，应该是退出了当前页面 ");
        L7:
            this.a.c.b(r7);
            return true;
        L9:
            r7.d = this.a.a.inflate(r0, r7.b, false);
        L10:
            r7.e.a(r7.d, r7.c, r7.b);
            goto L7
        }
    }

    private static class b extends LayoutInflater {
        private static final String[] a = null;

        static {
            a = new String[]{"android.widget.", "android.webkit.", "android.app."};
        }

        b(Context r1) {
            super(r1);
        }

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context r2) {
            return new b(r2);
        }

        @Override // android.view.LayoutInflater
        @SuppressLint({"LoopUsage"})
        protected View onCreateView(String r5, AttributeSet r6) throws ClassNotFoundException {
            String[] r0 = a;
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L10;
            View r3 = createView(r5, r0[r2], r6);     // Catch: ClassNotFoundException -> L11
            if (r3 == null) goto L8;
            return r3;
        L8:
            r2 = r2 + 1;
            goto L3
        L10:
            return super.onCreateView(r5, r6);
        }
    }

    private static class c {
        g0 a;
        ViewGroup b;
        int c;
        View d;
        e e;

        c() {
        }
    }

    @SuppressLint({"ThreadUsage"})
    private static class d extends Thread {
        private c a;

        private d() {
            super("\u200bcom.yy.framework.core.YYAsyncLayoutInflater$InflateThread");
        }

        /* synthetic */ d(h0 r1) {
            this();
        }

        public void a(c r3) {
            this.a = r3;     // Catch: Exception -> L4
            com.yy.base.taskexecutor.hook.f.h(this, "\u200bcom.yy.framework.core.YYAsyncLayoutInflater$InflateThread").start();     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            Log.e("AsyncLayoutInflater", "Failed to enqueue ", e);
        }

        @SuppressLint({"LogUsage"})
        public void b(c r3) {
            r3.e = null;     // Catch: Throwable -> L5
            r3.a = null;     // Catch: Throwable -> L5
            r3.b = null;     // Catch: Throwable -> L5
            r3.c = 0;     // Catch: Throwable -> L5
            r3.d = null;     // Catch: Throwable -> L5
            return;
        L5:
            th = move-exception;
            Log.e("AsyncLayoutInflater", "Failed to release ", th);
        }

        @SuppressLint({"LogUsage"})
        public void c() {
            c r1 = this.a;     // Catch: RuntimeException -> L9
            if (r1 == null) goto L11;
            g0 r2 = r1.a;     // Catch: RuntimeException -> L9
            if (r2 == null) goto L11;
            r1.d = r2.a.inflate(r1.c, r1.b, false);     // Catch: RuntimeException -> L9
        L11:
            c r3 = this.a;
            if (r3 == null) goto L21;
            g0 r4 = r3.a;
            if (r4 == null) goto L22;
            Handler r5 = r4.b;
            if (r5 == null) goto L23;
            Message.obtain(r5, 0, r3).sendToTarget();
            return;
        L23:
            return;
        L22:
            return;
        L21:
            return;
        L9:
            e = move-exception;
            Log.w("AsyncLayoutInflater", "Failed to inflate resource in the background! Retrying on the UI thread", e);
            goto L11
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            c();
        }
    }

    public interface e {
        void a(@NonNull View r1, @LayoutRes int r2, @Nullable ViewGroup r3);
    }

    public g0(@NonNull Context r2) {
        this.e = new a(this);
        this.a = new b(r2);
        this.b = new Handler(this.e);
        this.c = new d(null);
    }

    @UiThread
    public void a(@LayoutRes int r2, @Nullable ViewGroup r3, @NonNull e r4) {
        if (r4 == null) goto L6;
        c r0 = new c();
        this.d = r0;
        r0.a = this;
        r0.c = r2;
        r0.b = r3;
        r0.e = r4;
        this.c.a(r0);
        return;
    L6:
        throw new NullPointerException("callback argument may not be null!");
    }

    @SuppressLint({"LogUsage"})
    public void b() {
        this.c.b(this.d);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Log.w("AsyncLayoutInflater", "Failed to release ", th);
    }
}
