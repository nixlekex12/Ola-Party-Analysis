package com.tencent.tcr.sdk.plugin.impl;

import com.tencent.tcr.sdk.plugin.bean.ReconnectRespJetson;
import com.tencent.tcr.sdk.plugin.bean.ServerSession;
import org.json.JSONObject;
import org.twebrtc.SessionDescription;

/* JADX INFO: loaded from: classes4.dex */
public class n implements com.android.volley.i.b<JSONObject> {
    public final /* synthetic */ ServerSession a;
    public final /* synthetic */ m b;

    public n(m r1, ServerSession r2) {
        this.b = r1;
        this.a = r2;
    }

    @Override // com.android.volley.i.b
    public void onResponse(JSONObject r5) {
        JSONObject r6 = r5;
        if (this.b.a("requestReconnectJetson() onResponse()") == false) goto L6;
        return;
    L6:
        if (r6 != null) goto L9;
        String r7 = "requestReconnectJetson() onResponse() response=null";
        com.tencent.component.utils.d.b("TcrSessionImpl", "requestReconnectJetson() onResponse() response=null");
        m r0 = this.b;
    L8:
        r0.b(r7);
        return;
    L9:
        com.tencent.component.utils.d.g("TcrSessionImpl", "requestReconnectJetson() onResponse() response=" + r6);
        ReconnectRespJetson r8 = (ReconnectRespJetson) com.tencent.tcr.sdk.plugin.utils.b.a(r6.toString(), ReconnectRespJetson.class, true);
        if (r8 != null) goto L13;
        com.tencent.component.utils.d.b("TcrSessionImpl", "requestReconnectJetson() onResponse() ReconnectRespJetson fromJson fail.");
        this.b.b("requestReconnectJetson() onResponse() resp=null");
        return;
    L13:
        if (r8.errCode == 0) goto L15;
        com.tencent.component.utils.d.l("TcrSessionImpl", "requestReconnectJetson() onResponse() resp.errCode=" + r8.errCode);
        r0 = this.b;
        r7 = "requestReconnectJetson() onResponse() resp.errCode=" + r8.errCode;
        goto L8
    L15:
        this.a.sdp = r8.remoteSdp.sdp;
        String r9 = "jetson reconnect set remote answer:" + com.tencent.tcr.sdk.plugin.utils.e.a(this.a.sdp);
        com.tencent.component.utils.d.a("TcrSessionImpl[SDP]", r9);
        com.tencent.tcr.sdk.plugin.manager.g.e.a.a(r9);
        this.b.h.a(new SessionDescription(SessionDescription.Type.ANSWER, this.a.sdp));
    }
}
