package org.chromium.base.task;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes10.dex */
final class c implements k {
    private final Choreographer a;

    class a implements Choreographer.FrameCallback {
        final /* synthetic */ Runnable a;
        final /* synthetic */ c b;

        a(c r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long r1) {
            this.a.run();
        }
    }

    c(Choreographer r1) {
        this.a = r1;
    }

    @Override // org.chromium.base.task.k
    public void a(Runnable r3, long r4) {
        this.a.postFrameCallbackDelayed(new a(this, r3), r4);
    }
}
