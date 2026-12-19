package com.alibaba.sdk.android.oss.common.auth;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class OSSPlainTextAKSKCredentialProvider implements OSSCredentialProvider {
    private String accessKeyId;
    private String accessKeySecret;

    public OSSPlainTextAKSKCredentialProvider(String r1, String r2) {
        setAccessKeyId(r1.trim());
        setAccessKeySecret(r2.trim());
    }

    public String getAccessKeyId() {
        return this.accessKeyId;
    }

    public String getAccessKeySecret() {
        return this.accessKeySecret;
    }

    @Override // com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider
    public OSSFederationToken getFederationToken() {
        return null;
    }

    public void setAccessKeyId(String r1) {
        this.accessKeyId = r1;
    }

    public void setAccessKeySecret(String r1) {
        this.accessKeySecret = r1;
    }
}
