package com.ycloud.adapteriath;

import android.os.Handler;
import com.ycloud.gpuimagefilter.filter.h0;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class e implements h0 {
    private WeakReference<tv.athena.live.vsprotocol.e> a;
    private WeakReference<tv.athena.live.vsprotocol.e> b;
    private Handler c;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ e b;

        a(e r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            tv.athena.live.vsprotocol.e r0 = (tv.athena.live.vsprotocol.e) e.b(this.b).get();
            if (r0 == null) goto L5;
            r0.a(this.a);
        L5:
            tv.athena.live.vsprotocol.e r1 = (tv.athena.live.vsprotocol.e) e.c(this.b).get();
            if (r1 == null) goto L8;
            r1.a(this.a);
            return;
        L8:
            com.ycloud.toolbox.log.c.u("ATHPlayARGiftEffectListenerWrap", "onOFEffectAnimationStop called, but IATHPlayARGiftEffectListener is null.");
        }
    }

    public e(Handler r1, tv.athena.live.vsprotocol.e r2, tv.athena.live.vsprotocol.e r3) {
        this.c = r1;
        this.a = new WeakReference(r2);
        this.b = new WeakReference(r3);
    }

    static /* synthetic */ WeakReference b(e r0) {
        return r0.b;
    }

    static /* synthetic */ WeakReference c(e r0) {
        return r0.a;
    }

    @Override // com.ycloud.gpuimagefilter.filter.h0
    public void a(String r3) {
        this.c.post(new a(this, r3));
    }
}
