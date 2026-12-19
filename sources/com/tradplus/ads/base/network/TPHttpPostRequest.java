package com.tradplus.ads.base.network;

import com.tradplus.ads.common.util.LogUtil;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPHttpPostRequest extends TPHttpBuilder {
    public TPHttpPostRequest(String r1, String r2, String r3, boolean r4) {
        super(r1, r2, r3, r4);
    }

    @Override // com.tradplus.ads.base.network.BaseHttpRequest
    protected Map<String, String> addHeaders() {
        if (this.isEncrypt == true) goto L5;
        return null;
    L5:
        return this.headerMap;
    }

    @Override // com.tradplus.ads.base.network.BaseHttpRequest
    protected String generateURL() {
        LogUtil.ownShow("TPHttp TPHttpPostRequest url = " + this.url);
        return this.url;
    }

    @Override // com.tradplus.ads.base.network.BaseHttpRequest
    protected Object parseResult(String r1) {
        return parse(r1);
    }

    @Override // com.tradplus.ads.base.network.BaseHttpRequest
    protected byte[] postContent() {
        return this.body.getBytes("UTF-8");
    L4:
        th = move-exception;
        th.printStackTrace();
        return null;
    }

    @Override // com.tradplus.ads.base.network.BaseHttpRequest
    protected int requestType() {
        return 1;
    }
}
