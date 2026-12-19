package com.alibaba.sdk.android.oss.common.auth;

/* JADX INFO: loaded from: classes.dex */
public abstract class OSSCustomSignerCredentialProvider implements OSSCredentialProvider {
    public OSSCustomSignerCredentialProvider() {
    }

    @Override // com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider
    public OSSFederationToken getFederationToken() {
        return null;
    }

    public abstract String signContent(String r1);
}
