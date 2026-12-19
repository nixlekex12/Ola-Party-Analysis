package com.huawei.hms.framework.network.grs;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class GrsClient {
    private static final String EMPTY_STRING = "";
    private final c grsClientGlobal;

    public GrsClient(Context r1, GrsBaseInfo r2) {
        if (r1 == null) goto L8;
        if (r2 == null) goto L8;
        this.grsClientGlobal = d.a(r2, r1);
        return;
    L8:
        throw new NullPointerException("invalid init params for context is null or GrsBaseInfo instance is null Object.");
    }

    public void ayncGetGrsUrl(String r2, String r3, IQueryUrlCallBack r4) {
        c r0 = this.grsClientGlobal;
        if (r0 != null) goto L6;
        r4.onCallBackFail(-8);
        return;
    L6:
        r0.a(r2, r3, r4);
    }

    public void ayncGetGrsUrls(String r2, IQueryUrlsCallBack r3) {
        c r0 = this.grsClientGlobal;
        if (r0 != null) goto L6;
        r3.onCallBackFail(-8);
        return;
    L6:
        r0.a(r2, r3);
    }

    public void clearSp() {
        c r0 = this.grsClientGlobal;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.a();
    }

    public boolean forceExpire() {
        c r0 = this.grsClientGlobal;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.b();
    }

    public String synGetGrsUrl(String r2, String r3) {
        c r0 = this.grsClientGlobal;
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.a(r2, r3);
    }

    public Map<String, String> synGetGrsUrls(String r2) {
        c r0 = this.grsClientGlobal;
        if (r0 != null) goto L7;
        return new HashMap();
    L7:
        return r0.a(r2);
    }
}
