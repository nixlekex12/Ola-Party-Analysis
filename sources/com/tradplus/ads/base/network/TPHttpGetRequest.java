package com.tradplus.ads.base.network;

import android.text.TextUtils;
import com.tradplus.ads.common.util.LogUtil;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPHttpGetRequest extends TPHttpBuilder {
    public TPHttpGetRequest(String r1, String r2, String r3, boolean r4) {
        super(r1, r2, r3, r4);
    }

    public TPHttpGetRequest(String r2, String r3, boolean r4) {
        super(r2, "", r3, r4);
    }

    @Override // com.tradplus.ads.base.network.BaseHttpRequest
    protected Map<String, String> addHeaders() {
        return null;
    }

    @Override // com.tradplus.ads.base.network.BaseHttpRequest
    protected String generateURL() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.url);
        if (TextUtils.isEmpty(this.body) == true) goto L5;
        String r1 = "?" + this.body;
    L6:
        r0.append(r1);
        String r2 = r0.toString();
        LogUtil.ownShow("TPHttp TPHttpGetRequest url = " + r2);
        return r2;
    L5:
        r1 = "";
        goto L6
    }

    @Override // com.tradplus.ads.base.network.BaseHttpRequest
    protected Object parseResult(String r1) {
        return parse(r1);
    }

    @Override // com.tradplus.ads.base.network.BaseHttpRequest
    protected byte[] postContent() {
        return new byte[0];
    }

    @Override // com.tradplus.ads.base.network.BaseHttpRequest
    protected int requestType() {
        return 2;
    }
}
