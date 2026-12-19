package com.alibaba.sdk.android.oss.common.auth;

/* JADX INFO: loaded from: classes.dex */
public class OSSStsTokenCredentialProvider implements OSSCredentialProvider {
    private String accessKeyId;
    private String secretKeyId;
    private String securityToken;

    public OSSStsTokenCredentialProvider(OSSFederationToken r2) {
        setAccessKeyId(r2.getTempAK().trim());
        setSecretKeyId(r2.getTempSK().trim());
        setSecurityToken(r2.getSecurityToken().trim());
    }

    public OSSStsTokenCredentialProvider(String r1, String r2, String r3) {
        setAccessKeyId(r1.trim());
        setSecretKeyId(r2.trim());
        setSecurityToken(r3.trim());
    }

    public String getAccessKeyId() {
        return this.accessKeyId;
    }

    @Override // com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider
    public OSSFederationToken getFederationToken() {
        return new OSSFederationToken(this.accessKeyId, this.secretKeyId, this.securityToken, Long.MAX_VALUE);
    }

    public String getSecretKeyId() {
        return this.secretKeyId;
    }

    public String getSecurityToken() {
        return this.securityToken;
    }

    public void setAccessKeyId(String r1) {
        this.accessKeyId = r1;
    }

    public void setSecretKeyId(String r1) {
        this.secretKeyId = r1;
    }

    public void setSecurityToken(String r1) {
        this.securityToken = r1;
    }
}
