package com.tencent.tcr.sdk.plugin.impl;

import com.android.volley.RequestQueue;

/* JADX INFO: loaded from: classes4.dex */
public class k extends com.tencent.tcr.sdk.plugin.network.a {
    public final /* synthetic */ String a;

    public k(m r7, RequestQueue r8, int r9, String r10, com.android.volley.i.b r11, com.android.volley.i.a r12, String r13) {
        this.a = r13;
        super(r8, r9, r10, r11, r12);
    }

    @Override // com.android.volley.Request
    public byte[] getBody() {
        return this.a.getBytes(com.tencent.tcr.sdk.plugin.utils.f.a);
    }
}
