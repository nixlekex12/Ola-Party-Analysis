package com.tencent.tcr.sdk.plugin.impl;

import android.text.TextUtils;
import com.tencent.tcr.sdk.plugin.bean.ReconnectResp;
import com.tencent.tcr.sdk.plugin.bean.ServerSession;
import org.twebrtc.SessionDescription;

/* JADX INFO: loaded from: classes4.dex */
public class p implements com.android.volley.i.b<String> {
    public final /* synthetic */ m a;

    public p(m r1) {
        this.a = r1;
    }

    @Override // com.android.volley.i.b
    public void onResponse(String r5) {
        String r6 = r5;
        if (this.a.a("requestReconnect() onResponse()") == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r6) == false) goto L9;
        com.tencent.component.utils.d.b("TcrSessionImpl", "requestReconnect() onResponse() response is empty.");
        m r7 = this.a;
        String r0 = "requestReconnect() response empty.";
    L8:
        r7.b(r0);
        return;
    L9:
        String r1 = "requestReconnect() onResponse() response=" + r6;
        com.tencent.component.utils.d.g("TcrSessionImpl", r1);
        com.tencent.tcr.sdk.plugin.manager.g r2 = com.tencent.tcr.sdk.plugin.manager.g.e.a;
        r2.a(r1);
        ReconnectResp r8 = (ReconnectResp) com.tencent.tcr.sdk.plugin.utils.b.a(r6, ReconnectResp.class, true);
        if (r8 != null) goto L13;
        com.tencent.component.utils.d.l("TcrSessionImpl", "requestReconnect() onResponse() ReconnectResp fromJson fail.");
        r7 = this.a;
        r0 = "requestReconnect() resp=null.";
        goto L8
    L13:
        if (r8.code == 0) goto L15;
        com.tencent.component.utils.d.l("TcrSessionImpl", "requestReconnect() onResponse() resp.code=" + r8.code);
        this.a.b("requestReconnect() resp.code=" + r8.code);
        return;
    L15:
        ServerSession r9 = ServerSession.parse(r8.serverSession);
        if (r9 != null) goto L18;
        com.tencent.component.utils.d.l("TcrSessionImpl", "requestReconnect() onResponse() serverSession parse fail");
        r7 = this.a;
        r0 = "requestReconnect() serverSessionObj=null";
        goto L8
    L18:
        r2.a("reconnect set remote answer:" + com.tencent.tcr.sdk.plugin.utils.e.a(r9.sdp));
        this.a.h.a(new SessionDescription(SessionDescription.Type.ANSWER, r9.sdp));
    }
}
