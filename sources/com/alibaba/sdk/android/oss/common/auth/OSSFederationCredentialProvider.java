package com.alibaba.sdk.android.oss.common.auth;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;

/* JADX INFO: loaded from: classes.dex */
public abstract class OSSFederationCredentialProvider implements OSSCredentialProvider {
    private volatile OSSFederationToken cachedToken;

    public OSSFederationCredentialProvider() {
    }

    public OSSFederationToken getCachedToken() {
        return this.cachedToken;
    }

    @Override // com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider
    public abstract OSSFederationToken getFederationToken() throws ClientException;

    public synchronized OSSFederationToken getValidFederationToken() throws ClientException {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.cachedToken == null) goto L8;
        if ((DateUtil.getFixedSkewedTimeMillis() / 1000) > (this.cachedToken.getExpiration() - 300)) goto L8;
    L11:
        OSSFederationToken r0 = this.cachedToken;     // Catch: Throwable -> L14
        monitor-exit(this);
        return r0;
    L8:
        if (this.cachedToken == null) goto L10;
        OSSLog.logDebug("token expired! current time: " + (DateUtil.getFixedSkewedTimeMillis() / 1000) + " token expired: " + this.cachedToken.getExpiration());     // Catch: Throwable -> L14
    L10:
        this.cachedToken = getFederationToken();     // Catch: Throwable -> L14
        goto L11
    }
}
