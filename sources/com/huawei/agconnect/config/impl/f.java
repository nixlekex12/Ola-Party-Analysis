package com.huawei.agconnect.config.impl;

import com.inmobi.commons.core.configs.AdConfig;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes4.dex */
class f implements g {
    private SecretKey a;

    f(String r2, String r3, String r4, String r5) throws InvalidKeySpecException, NoSuchAlgorithmException, IllegalArgumentException {
        if (r2 == null) goto L9;
        if (r3 == null) goto L10;
        if (r4 == null) goto L11;
        if (r5 == null) goto L12;
        this.a = i.a(Hex.decodeHexString(r2), Hex.decodeHexString(r3), Hex.decodeHexString(r4), Hex.decodeHexString(r5), AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        return;
    L12:
        return;
    L11:
        return;
    L10:
        return;
    }

    @Override // com.huawei.agconnect.config.impl.g
    public String a(String r3, String r4) {
        SecretKey r0 = this.a;
        if (r0 != null) goto L8;
        return r3;
    L8:
        return new String(i.a(r0, Hex.decodeHexString(r3)), "UTF-8");
    L7:
        return r4;
    }
}
