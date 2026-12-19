package com.alibaba.sdk.android.oss.common.auth;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.common.utils.IOUtils;
import com.huawei.hms.android.HwBuildEx;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class OSSAuthCredentialsProvider extends OSSFederationCredentialProvider {
    private String mAuthServerUrl;
    private AuthDecoder mDecoder;

    public interface AuthDecoder {
        String decode(String r1);
    }

    public OSSAuthCredentialsProvider(String r1) {
        this.mAuthServerUrl = r1;
    }

    @Override // com.alibaba.sdk.android.oss.common.auth.OSSFederationCredentialProvider, com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider
    public OSSFederationToken getFederationToken() throws ClientException {
        HttpURLConnection r0 = (HttpURLConnection) new URL(this.mAuthServerUrl).openConnection();     // Catch: Exception -> L11
        r0.setConnectTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: Exception -> L11
        String r1 = IOUtils.readStreamAsString(r0.getInputStream(), "utf-8");     // Catch: Exception -> L11
        AuthDecoder r2 = this.mDecoder;     // Catch: Exception -> L11
        if (r2 == null) goto L5;
        r1 = r2.decode(r1);     // Catch: Exception -> L11
    L5:
        JSONObject r3 = new JSONObject(r1);     // Catch: Exception -> L11
        if (r3.getInt("StatusCode") != 200) goto L10;
        return new OSSFederationToken(r3.getString("AccessKeyId"), r3.getString("AccessKeySecret"), r3.getString("SecurityToken"), r3.getString("Expiration"));
    L10:
        throw new ClientException("ErrorCode: " + r3.getString("ErrorCode") + "| ErrorMessage: " + r3.getString("ErrorMessage"));     // Catch: Exception -> L11
    L11:
        e = move-exception;
        throw new ClientException(e);
    }

    public void setAuthServerUrl(String r1) {
        this.mAuthServerUrl = r1;
    }

    public void setDecoder(AuthDecoder r1) {
        this.mDecoder = r1;
    }
}
