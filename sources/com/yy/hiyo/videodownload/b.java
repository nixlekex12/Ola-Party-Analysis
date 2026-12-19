package com.yy.hiyo.videodownload;

import com.yy.base.utils.t1;
import com.yy.transvod.net.NetRequest;
import com.yy.transvod.net.NetRequestClient;
import com.yy.transvod.net.NetRequestHandler;

/* JADX INFO: loaded from: classes9.dex */
public class b implements NetRequestClient {
    private d a;

    public b() {
        this.a = new d();
    }

    private boolean a(String r2) {
        if (t1.g(r2) == false) goto L5;
    L8:
        return true;
    L5:
        if (t1.f(r2) == true) goto L8;
        return false;
    }

    @Override // com.yy.transvod.net.NetRequestClient
    public void onSendRequest(long r2, NetRequest r4) {
        if (r4 != null) goto L4;
    L6:
        NetRequestHandler.onNetError(r2, 35);
        return;
    L4:
        if (a(r4.url) == false) goto L6;
        this.a.b(r2, r4);
    }

    @Override // com.yy.transvod.net.NetRequestClient
    public void onStopRequest(long r2) {
        this.a.c(r2);
    }
}
