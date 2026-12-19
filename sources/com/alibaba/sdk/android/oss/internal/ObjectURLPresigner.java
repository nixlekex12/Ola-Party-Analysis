package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.ClientConfiguration;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.common.HttpMethod;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSCustomSignerCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSFederationCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSFederationToken;
import com.alibaba.sdk.android.oss.common.auth.OSSPlainTextAKSKCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSStsTokenCredentialProvider;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import com.alibaba.sdk.android.oss.common.utils.HttpUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.model.GeneratePresignedUrlRequest;
import java.net.URI;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ObjectURLPresigner {
    private ClientConfiguration conf;
    private OSSCredentialProvider credentialProvider;
    private URI endpoint;

    public ObjectURLPresigner(URI r1, OSSCredentialProvider r2, ClientConfiguration r3) {
        this.endpoint = r1;
        this.credentialProvider = r2;
        this.conf = r3;
    }

    public String presignConstrainedURL(GeneratePresignedUrlRequest r10) throws ClientException {
        String r0 = r10.getBucketName();
        String r1 = r10.getKey();
        String r2 = String.valueOf((DateUtil.getFixedSkewedTimeMillis() / 1000) + r10.getExpiration());
        if (r10.getMethod() == null) goto L5;
        HttpMethod r3 = r10.getMethod();
    L6:
        RequestMessage r4 = new RequestMessage();
        r4.setEndpoint(this.endpoint);
        r4.setMethod(r3);
        r4.setBucketName(r0);
        r4.setObjectKey(r1);
        r4.getHeaders().put("Date", r2);
        if (r10.getContentType() == null) goto L12;
        if (r10.getContentType().trim().equals("") == true) goto L12;
        r4.getHeaders().put("Content-Type", r10.getContentType());
    L12:
        if (r10.getContentMD5() == null) goto L17;
        if (r10.getContentMD5().trim().equals("") == true) goto L17;
        r4.getHeaders().put("Content-MD5", r10.getContentMD5());
    L17:
        if (r10.getQueryParameter() == null) goto L25;
        if (r10.getQueryParameter().size() <= 0) goto L25;
        Iterator<Map.Entry<String, String>> r5 = r10.getQueryParameter().entrySet().iterator();
    L22:
        if (r5.hasNext() == false) goto L25;
        Map.Entry<String, String> r6 = r5.next();
        r4.getParameters().put(r6.getKey(), r6.getValue());
    L25:
        if (r10.getProcess() != null) goto L27;
    L29:
        OSSFederationToken r11 = null;
        OSSCredentialProvider r7 = this.credentialProvider;
        if ((r7 instanceof OSSFederationCredentialProvider) == false) goto L33;
        r11 = ((OSSFederationCredentialProvider) r7).getValidFederationToken();
    L35:
        r4.getParameters().put("security-token", r11.getSecurityToken());
    L36:
        String r8 = OSSUtils.buildCanonicalString(r4);
        OSSCredentialProvider r9 = this.credentialProvider;
        if ((r9 instanceof OSSFederationCredentialProvider) == false) goto L39;
    L49:
        String r12 = OSSUtils.sign(r11.getTempAK(), r11.getTempSK(), r8);
    L50:
        String r13 = r12.split(":")[0].substring(4);
        String r14 = r12.split(":")[1];
        String r15 = this.endpoint.getHost();
        if (OSSUtils.isCname(r15) == true) goto L53;
    L54:
        r15 = r0 + "." + r15;
    L55:
        LinkedHashMap r16 = new LinkedHashMap();
        r16.put("Expires", r2);
        r16.put("OSSAccessKeyId", r13);
        r16.put("Signature", r14);
        r16.putAll(r4.getParameters());
        return this.endpoint.getScheme() + "://" + r15 + "/" + HttpUtil.urlEncode(r1, "utf-8") + "?" + HttpUtil.paramToQueryString(r16, "utf-8");
    L53:
        if (OSSUtils.isInCustomCnameExcludeList(r15, this.conf.getCustomCnameExcludeList()) == false) goto L55;
    L39:
        if ((r9 instanceof OSSStsTokenCredentialProvider) == true) goto L49;
        if ((r9 instanceof OSSPlainTextAKSKCredentialProvider) == false) goto L45;
        r12 = OSSUtils.sign(((OSSPlainTextAKSKCredentialProvider) r9).getAccessKeyId(), ((OSSPlainTextAKSKCredentialProvider) this.credentialProvider).getAccessKeySecret(), r8);
        goto L50
    L45:
        if ((r9 instanceof OSSCustomSignerCredentialProvider) == false) goto L48;
        r12 = ((OSSCustomSignerCredentialProvider) r9).signContent(r8);
        goto L50
    L48:
        throw new ClientException("Unknown credentialProvider!");
    L33:
        if ((r7 instanceof OSSStsTokenCredentialProvider) == false) goto L36;
        r11 = ((OSSStsTokenCredentialProvider) r7).getFederationToken();
        goto L35
    L27:
        if (r10.getProcess().trim().equals("") == true) goto L29;
        r4.getParameters().put("x-oss-process", r10.getProcess());
        goto L29
    L5:
        r3 = HttpMethod.GET;
        goto L6
    }

    public String presignConstrainedURL(String r2, String r3, long r4) throws ClientException {
        GeneratePresignedUrlRequest r0 = new GeneratePresignedUrlRequest(r2, r3);
        r0.setExpiration(r4);
        return presignConstrainedURL(r0);
    }

    public String presignPublicURL(String r3, String r4) {
        String r0 = this.endpoint.getHost();
        if (OSSUtils.isCname(r0) == true) goto L5;
    L6:
        r0 = r3 + "." + r0;
    L8:
        return this.endpoint.getScheme() + "://" + r0 + "/" + HttpUtil.urlEncode(r4, "utf-8");
    L5:
        if (OSSUtils.isInCustomCnameExcludeList(r0, this.conf.getCustomCnameExcludeList()) == false) goto L8;
        goto L6
    }
}
