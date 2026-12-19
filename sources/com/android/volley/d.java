package com.android.volley;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class d implements j {
    private final Executor a;

    class a implements Executor {
        final /* synthetic */ Handler a;
        final /* synthetic */ d b;

        a(d r1, Handler r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable r2) {
            this.a.post(r2);
        }
    }

    private static class b implements Runnable {
        private final Request a;
        private final i b;
        private final Runnable c;

        public b(Request r1, i r2, Runnable r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.isCanceled() == false) goto L7;
            this.a.finish("canceled-at-delivery");
            return;
        L7:
            if (this.b.b() == false) goto L9;
            this.a.deliverResponse(this.b.a);
        L11:
            if (this.b.d == false) goto L13;
            this.a.addMarker("intermediate-response");
        L14:
            Runnable r0 = this.c;
            if (r0 == null) goto L18;
            r0.run();
            return;
        L18:
            return;
        L13:
            this.a.finish("done");
            goto L14
        L9:
            this.a.deliverError(this.b.c);
            goto L11
        }
    }

    public d(Handler r2) {
        this.a = new a(this, r2);
    }

    @Override // com.android.volley.j
    public void a(Request<?> r2, i<?> r3) {
        b(r2, r3, null);
    }

    @Override // com.android.volley.j
    public void b(Request<?> r3, i<?> r4, Runnable r5) {
        r3.markDelivered();
        r3.addMarker("post-response");
        this.a.execute(new b(r3, r4, r5));
    }

    @Override // com.android.volley.j
    public void c(Request<?> r4, VolleyError r5) {
        r4.addMarker("post-error");
        i r6 = i.a(r5);
        this.a.execute(new b(r4, r6, null));
    }
}
