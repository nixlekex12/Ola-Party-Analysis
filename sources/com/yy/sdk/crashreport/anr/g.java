package com.yy.sdk.crashreport.anr;

import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class g {
    private final m a;
    private final AtomicBoolean b;
    private h c;

    class a implements h {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // com.yy.sdk.crashreport.anr.h
        public void e(String r1, String r2) {
            Log.e(r1, r2);
        }

        @Override // com.yy.sdk.crashreport.anr.h
        public void e(String r1, String r2, Throwable r3) {
            Log.e(r1, r2, r3);
        }

        @Override // com.yy.sdk.crashreport.anr.h
        public void i(String r1, String r2) {
            Log.i(r1, r2);
        }
    }

    private static final class b {
        private static final g a = null;

        static {
            a = new g();
        }

        static /* synthetic */ g a() {
            return a;
        }
    }

    g() {
        this.b = new AtomicBoolean(false);
        this.c = new a(this);
        this.a = new m(Looper.getMainLooper().getThread());
    }

    public static g a() {
        return b.a();
    }

    public h b() {
        return this.c;
    }

    public ArrayList<String> c(long r4, long r6) {
        this.c.i("CrashReport.Checker", "Call getThreadStackEntries: realStartTime = " + r4 + ", realTimeEnd = " + r6);
        ArrayList<String> r5 = this.a.p(r4, r6);
        r5.add(this.a.o());
        return r5;
    }

    public void d(h r1) {
        this.c = r1;
    }

    public void e(long r4, boolean r6) {
        if (this.b.compareAndSet(false, true) == false) goto L6;
        this.c.i("CrashReport.Checker", "Call start: dumpStackIntervalMillis = " + r4 + ", enableLooperTrace = " + r6);
        this.a.m(r4, r6);
        return;
    }

    public void f() {
        if (this.b.compareAndSet(true, false) == false) goto L6;
        this.c.i("CrashReport.Checker", "Call stop");
        this.a.n();
        return;
    }
}
