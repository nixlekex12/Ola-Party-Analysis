package com.yy.hiyo.videodownload;

import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.transvod.net.NetRequest;
import com.yy.transvod.net.NetRequestClient;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
class d {
    private final ConcurrentHashMap<Long, NetRequestClient> a;

    d() {
        this.a = new ConcurrentHashMap();
    }

    public static /* synthetic */ void a(d r0, long r1) {
        r0.d(r1);
    }

    private void d(long r3) {
        if (this.a.containsKey(Long.valueOf(r3)) == false) goto L9;
        NetRequestClient r0 = this.a.get(Long.valueOf(r3));
        if (r0 == null) goto L7;
        r0.onStopRequest(r3);
    L7:
        this.a.remove(Long.valueOf(r3));
        return;
    }

    void b(long r4, NetRequest r6) {
        m.l("videodownload", "onSendRequest reqId = " + r4, new Object[0]);
        d(r4);
        if (d1.g("KEY_VIDEO_REQUEST_VERSION", true) == false) goto L5;
        NetRequestClient r0 = new h(new c(this));
    L6:
        r0.onSendRequest(r4, r6);
        this.a.put(Long.valueOf(r4), r0);
        return;
    L5:
        r0 = new f(new c(this));
        goto L6
    }

    void c(long r4) {
        m.l("videodownload", "onStopRequest reqId = " + r4, new Object[0]);
        d(r4);
    }
}
