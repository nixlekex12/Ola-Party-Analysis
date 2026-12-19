package com.ycloud.adapteriath;

import android.os.Handler;
import com.ycloud.api.videorecord.h;

/* JADX INFO: loaded from: classes4.dex */
public class c implements h {
    private tv.athena.live.vsprotocol.d a;
    private Handler b;

    class a implements Runnable {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.a(this.a) == null) goto L5;
            c.a(this.a).a();
            return;
        L5:
            com.ycloud.toolbox.log.c.u("ATHCustomVideoListenerWrap", "onStart IATHCustomVideoListener is null.");
        }
    }

    public c(Handler r1, tv.athena.live.vsprotocol.d r2) {
        this.b = r1;
        this.a = r2;
    }

    static /* synthetic */ tv.athena.live.vsprotocol.d a(c r0) {
        return r0.a;
    }

    @Override // com.ycloud.api.videorecord.h
    public void onStart() {
        this.b.post(new a(this));
    }
}
