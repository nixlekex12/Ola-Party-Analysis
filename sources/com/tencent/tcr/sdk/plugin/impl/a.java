package com.tencent.tcr.sdk.plugin.impl;

import com.tencent.tcr.sdk.plugin.bean.ConnectResponse;

/* JADX INFO: loaded from: classes4.dex */
public class a implements c.e<Object> {
    public final /* synthetic */ b a;

    public a(b r1) {
        this.a = r1;
    }

    @Override // com.tencent.tcr.sdk.plugin.impl.c.e
    public void a() {
        com.tencent.component.utils.d.g("CustomDataChannelImpl", "connect CustomDataChannel " + this.a.a + " timeout!");
        b r0 = this.a;
        r0.c.onError(r0.a, 102001, "create CustomDataChannel timeout.");
    }

    @Override // com.tencent.tcr.sdk.plugin.impl.c.e
    public void a(Object r5, String r6) {
        ConnectResponse r7 = (ConnectResponse) com.tencent.tcr.sdk.plugin.utils.b.a(r6, ConnectResponse.class, true);
        if (r7 != null) goto L7;
        com.tencent.component.utils.d.b("CustomDataChannelImpl", "requestWebRTCToCloudAppConnection() onResponse() fromJson fail.");
        b r8 = this.a;
        r8.c.onError(r8.a, 102001, "parse rsp fail");
        return;
    L7:
        if (r7.code == 0) goto L10;
        com.tencent.component.utils.d.b("CustomDataChannelImpl", "requestWebRTCToCloudAppConnection() onResponse() resp.code=" + r7.code);
        b r0 = this.a;
        r0.c.onError(r0.a, 102001, "rsp.code=" + r7.code);
        return;
    L10:
        com.tencent.component.utils.d.g("CustomDataChannelImpl", "requestWebRTCToCloudAppConnection() onResponse() success. mPort=" + this.a.a);
        b r9 = this.a;
        r9.c.onConnected(r9.a);
    }
}
