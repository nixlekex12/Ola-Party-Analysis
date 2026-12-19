package com.tencent.tcr.sdk.plugin.impl;

import com.android.volley.VolleyError;

/* JADX INFO: loaded from: classes4.dex */
public class o implements com.android.volley.i.a {
    public final /* synthetic */ m a;

    public o(m r1) {
        this.a = r1;
    }

    @Override // com.android.volley.i.a
    public void onErrorResponse(VolleyError r3) {
        com.tencent.component.utils.d.l("TcrSessionImpl", "requestReconnectJetson() onErrorResponse() error=" + r3);
        this.a.t = m.j.d;
    }
}
