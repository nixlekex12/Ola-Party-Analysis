package com.yy.hiyo.mixmodule.oss.google;

import com.yy.base.utils.d1;
import net.ihago.oss.api.upload.GoogleTokenInfo;

/* JADX INFO: loaded from: classes8.dex */
class t {
    static void a(com.yy.hiyo.mixmodule.oss.c<GoogleTokenInfo> r2, String r3) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (d1.g("IS_USE_STS_V2", true) == false) goto L7;
        com.yy.hiyo.mixmodule.oss.a r0 = new GoogleStsProviderV2();
    L8:
        r0.a(r2, r3);
        return;
    L7:
        r0 = new GoogleStsProviderV1();
        goto L8
    }
}
