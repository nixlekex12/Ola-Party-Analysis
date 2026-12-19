package com.alibaba.sdk.android.oss.internal;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.HttpMethod;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.common.utils.HttpUtil;
import com.alibaba.sdk.android.oss.common.utils.HttpdnsMini;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.model.BucketLifecycleRule;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class RequestMessage extends HttpMessage {
    private String bucketName;
    private boolean checkCRC64;
    private OSSCredentialProvider credentialProvider;
    private URI endpoint;
    private boolean httpDnsEnable;
    private boolean isAuthorizationRequired;
    private boolean isInCustomCnameExcludeList;
    private HttpMethod method;
    private String objectKey;
    private Map<String, String> parameters;
    private URI service;
    private byte[] uploadData;
    private String uploadFilePath;

    public RequestMessage() {
        this.isAuthorizationRequired = true;
        this.parameters = new LinkedHashMap();
        this.httpDnsEnable = false;
        this.isInCustomCnameExcludeList = false;
    }

    @Override // com.alibaba.sdk.android.oss.internal.HttpMessage
    public /* bridge */ /* synthetic */ void addHeader(String r1, String r2) {
        super.addHeader(r1, r2);
    }

    public String buildCanonicalURL() throws Exception {
        if (this.endpoint == null) goto L5;
        boolean r0 = true;
    L6:
        OSSUtils.assertTrue(r0, "Endpoint haven't been set!");
        String r1 = this.endpoint.getScheme();
        String r2 = this.endpoint.getHost();
        int r3 = this.endpoint.getPort();
        String r4 = null;
        if (r3 == (-1)) goto L9;
        String r5 = String.valueOf(r3);
    L11:
        if (TextUtils.isEmpty(r2) == false) goto L13;
        OSSLog.logDebug("endpoint url : " + this.endpoint.toString());
    L13:
        OSSLog.logDebug(" scheme : " + r1);
        OSSLog.logDebug(" originHost : " + r2);
        OSSLog.logDebug(" port : " + r5);
        String r6 = r1 + "://" + r2;
        if (TextUtils.isEmpty(r5) == true) goto L17;
        r6 = r6 + ":" + r5;
    L17:
        if (TextUtils.isEmpty(this.bucketName) == true) goto L33;
        if (OSSUtils.isOssOriginHost(r2) == false) goto L30;
        String r7 = this.bucketName + "." + r2;
        if (isHttpDnsEnable() == false) goto L23;
        r4 = HttpdnsMini.getInstance().getIpByHostAsync(r7);
    L24:
        addHeader("Host", r7);
        if (TextUtils.isEmpty(r4) == true) goto L27;
        String r8 = r1 + "://" + r4;
    L28:
        r6 = r8;
        goto L33
    L27:
        r8 = r1 + "://" + r7;
        goto L28
    L23:
        OSSLog.logDebug("[buildCannonicalURL], disable httpdns");
        goto L24
    L30:
        if (OSSUtils.isValidateIP(r2) == false) goto L33;
        r6 = r6 + "/" + this.bucketName;
    L33:
        if (TextUtils.isEmpty(this.objectKey) == true) goto L35;
        r6 = r6 + "/" + HttpUtil.urlEncode(this.objectKey, "utf-8");
    L35:
        String r9 = OSSUtils.paramToQueryString(this.parameters, "utf-8");
        StringBuilder r10 = new StringBuilder();
        r10.append("request---------------------\n");
        r10.append("request url=" + r6 + "\n");
        r10.append("request params=" + r9 + "\n");
        Iterator r11 = getHeaders().keySet().iterator();
    L37:
        if (r11.hasNext() == false) goto L39;
        String r12 = (String) r11.next();
        r10.append("requestHeader [" + r12 + "]: ");
        StringBuilder r13 = new StringBuilder();
        r13.append((String) getHeaders().get(r12));
        r13.append("\n");
        r10.append(r13.toString());
        goto L37
    L39:
        OSSLog.logDebug(r10.toString());
        if (OSSUtils.isEmptyString(r9) == false) goto L43;
        return r6;
    L43:
        return r6 + "?" + r9;
    L9:
        r5 = null;
        goto L11
    L5:
        r0 = false;
        goto L6
    }

    public String buildOSSServiceURL() {
        if (this.service == null) goto L5;
        boolean r0 = true;
    L6:
        OSSUtils.assertTrue(r0, "Service haven't been set!");
        String r1 = this.service.getHost();
        String r2 = this.service.getScheme();
        String r3 = null;
        if (isHttpDnsEnable() == true) goto L9;
    L11:
        OSSLog.logDebug("[buildOSSServiceURL], disable httpdns or http is not need httpdns");
    L12:
        if (r3 != null) goto L14;
        r3 = r1;
    L14:
        getHeaders().put("Host", r1);
        String r4 = r2 + "://" + r3;
        String r5 = OSSUtils.paramToQueryString(this.parameters, "utf-8");
        if (OSSUtils.isEmptyString(r5) == false) goto L18;
        return r4;
    L18:
        return r4 + "?" + r5;
    L9:
        if (r2.equalsIgnoreCase("http") == false) goto L11;
        r3 = HttpdnsMini.getInstance().getIpByHostAsync(r1);
        goto L12
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.alibaba.sdk.android.oss.internal.HttpMessage
    public /* bridge */ /* synthetic */ void close() throws IOException {
        super.close();
    }

    public void createBucketRequestBodyMarshall(Map<String, String> r6) throws UnsupportedEncodingException {
        StringBuffer r0 = new StringBuffer();
        if (r6 == null) goto L11;
        r0.append("<CreateBucketConfiguration>");
        Iterator<Map.Entry<String, String>> r7 = r6.entrySet().iterator();
    L6:
        if (r7.hasNext() == false) goto L8;
        Map.Entry<String, String> r1 = r7.next();
        r0.append("<" + r1.getKey() + ">" + r1.getValue() + "</" + r1.getKey() + ">");
        goto L6
    L8:
        r0.append("</CreateBucketConfiguration>");
        byte[] r8 = r0.toString().getBytes("utf-8");
        long r2 = r8.length;
        setContent(new ByteArrayInputStream(r8));
        setContentLength(r2);
        return;
    }

    public byte[] deleteMultipleObjectRequestBodyMarshall(List<String> r3, boolean r4) throws UnsupportedEncodingException {
        StringBuffer r0 = new StringBuffer();
        r0.append("<Delete>");
        if (r4 == false) goto L5;
        String r5 = "<Quiet>true</Quiet>";
    L6:
        r0.append(r5);
        Iterator<String> r6 = r3.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        String r7 = r6.next();
        r0.append("<Object>");
        r0.append("<Key>");
        r0.append(r7);
        r0.append("</Key>");
        r0.append("</Object>");
        goto L8
    L10:
        r0.append("</Delete>");
        byte[] r8 = r0.toString().getBytes("utf-8");
        long r1 = r8.length;
        setContent(new ByteArrayInputStream(r8));
        setContentLength(r1);
        return r8;
    L5:
        r5 = "<Quiet>false</Quiet>";
        goto L6
    }

    public String getBucketName() {
        return this.bucketName;
    }

    @Override // com.alibaba.sdk.android.oss.internal.HttpMessage
    public /* bridge */ /* synthetic */ InputStream getContent() {
        return super.getContent();
    }

    @Override // com.alibaba.sdk.android.oss.internal.HttpMessage
    public /* bridge */ /* synthetic */ long getContentLength() {
        return super.getContentLength();
    }

    public OSSCredentialProvider getCredentialProvider() {
        return this.credentialProvider;
    }

    public URI getEndpoint() {
        return this.endpoint;
    }

    @Override // com.alibaba.sdk.android.oss.internal.HttpMessage
    public /* bridge */ /* synthetic */ Map getHeaders() {
        return super.getHeaders();
    }

    public HttpMethod getMethod() {
        return this.method;
    }

    public String getObjectKey() {
        return this.objectKey;
    }

    public Map<String, String> getParameters() {
        return this.parameters;
    }

    public URI getService() {
        return this.service;
    }

    @Override // com.alibaba.sdk.android.oss.internal.HttpMessage
    public /* bridge */ /* synthetic */ String getStringBody() {
        return super.getStringBody();
    }

    public byte[] getUploadData() {
        return this.uploadData;
    }

    public String getUploadFilePath() {
        return this.uploadFilePath;
    }

    public boolean isAuthorizationRequired() {
        return this.isAuthorizationRequired;
    }

    public boolean isCheckCRC64() {
        return this.checkCRC64;
    }

    public boolean isHttpDnsEnable() {
        return this.httpDnsEnable;
    }

    public boolean isInCustomCnameExcludeList() {
        return this.isInCustomCnameExcludeList;
    }

    public void putBucketLifecycleRequestBodyMarshall(ArrayList<BucketLifecycleRule> r6) throws UnsupportedEncodingException {
        StringBuffer r0 = new StringBuffer();
        r0.append("<LifecycleConfiguration>");
        Iterator<BucketLifecycleRule> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L43;
        BucketLifecycleRule r1 = r7.next();
        r0.append("<Rule>");
        if (r1.getIdentifier() == null) goto L9;
        r0.append("<ID>" + r1.getIdentifier() + "</ID>");
    L9:
        if (r1.getPrefix() == null) goto L11;
        r0.append("<Prefix>" + r1.getPrefix() + "</Prefix>");
    L11:
        StringBuilder r2 = new StringBuilder();
        r2.append("<Status>");
        if (r1.getStatus() == false) goto L14;
        String r3 = "Enabled";
    L15:
        r2.append(r3);
        r2.append("</Status>");
        r0.append(r2.toString());
        if (r1.getDays() == null) goto L20;
        StringBuilder r4 = new StringBuilder();
        r4.append("<Days>");
        r4.append(r1.getDays());
        String r5 = "</Days>";
    L18:
        r4.append(r5);
        r0.append(r4.toString());
    L23:
        if (r1.getMultipartDays() == null) goto L27;
        StringBuilder r8 = new StringBuilder();
        r8.append("<AbortMultipartUpload><Days>");
        r8.append(r1.getMultipartDays());
        String r9 = "</Days></AbortMultipartUpload>";
    L25:
        r8.append(r9);
        r0.append(r8.toString());
    L30:
        if (r1.getIADays() == null) goto L34;
        StringBuilder r10 = new StringBuilder();
        r10.append("<Transition><Days>");
        r10.append(r1.getIADays());
        String r11 = "</Days><StorageClass>IA</StorageClass></Transition>";
    L32:
        r10.append(r11);
        r0.append(r10.toString());
    L42:
        r0.append("</Rule>");
        goto L4
    L34:
        if (r1.getIAExpireDate() == null) goto L37;
        r10 = new StringBuilder();
        r10.append("<Transition><Date>");
        r10.append(r1.getIAExpireDate());
        r11 = "</Date><StorageClass>IA</StorageClass></Transition>";
        goto L32
    L37:
        if (r1.getArchiveDays() == null) goto L40;
        r10 = new StringBuilder();
        r10.append("<Transition><Days>");
        r10.append(r1.getArchiveDays());
        r11 = "</Days><StorageClass>Archive</StorageClass></Transition>";
        goto L32
    L40:
        if (r1.getArchiveExpireDate() == null) goto L42;
        r10 = new StringBuilder();
        r10.append("<Transition><Date>");
        r10.append(r1.getArchiveExpireDate());
        r11 = "</Date><StorageClass>Archive</StorageClass></Transition>";
        goto L32
    L27:
        if (r1.getMultipartExpireDate() == null) goto L30;
        r8 = new StringBuilder();
        r8.append("<AbortMultipartUpload><Date>");
        r8.append(r1.getMultipartDays());
        r9 = "</Date></AbortMultipartUpload>";
        goto L25
    L20:
        if (r1.getExpireDate() == null) goto L23;
        r4 = new StringBuilder();
        r4.append("<Date>");
        r4.append(r1.getExpireDate());
        r5 = "</Date>";
        goto L18
    L14:
        r3 = "Disabled";
        goto L15
    L43:
        r0.append("</LifecycleConfiguration>");
        byte[] r12 = r0.toString().getBytes("utf-8");
        long r13 = r12.length;
        setContent(new ByteArrayInputStream(r12));
        setContentLength(r13);
    }

    public void putBucketLoggingRequestBodyMarshall(String r4, String r5) throws UnsupportedEncodingException {
        StringBuffer r0 = new StringBuffer();
        r0.append("<BucketLoggingStatus>");
        if (r4 == null) goto L8;
        r0.append("<LoggingEnabled><TargetBucket>" + r4 + "</TargetBucket>");
        if (r5 == null) goto L7;
        r0.append("<TargetPrefix>" + r5 + "</TargetPrefix>");
    L7:
        r0.append("</LoggingEnabled>");
    L8:
        r0.append("</BucketLoggingStatus>");
        byte[] r6 = r0.toString().getBytes("utf-8");
        long r1 = r6.length;
        setContent(new ByteArrayInputStream(r6));
        setContentLength(r1);
    }

    public void putBucketRefererRequestBodyMarshall(ArrayList<String> r4, boolean r5) throws UnsupportedEncodingException {
        StringBuffer r0 = new StringBuffer();
        r0.append("<RefererConfiguration>");
        StringBuilder r1 = new StringBuilder();
        r1.append("<AllowEmptyReferer>");
        if (r5 == false) goto L5;
        String r6 = "true";
    L6:
        r1.append(r6);
        r1.append("</AllowEmptyReferer>");
        r0.append(r1.toString());
        if (r4 != null) goto L9;
    L15:
        r0.append("</RefererConfiguration>");
        byte[] r7 = r0.toString().getBytes("utf-8");
        long r2 = r7.length;
        setContent(new ByteArrayInputStream(r7));
        setContentLength(r2);
        return;
    L9:
        if (r4.size() <= 0) goto L15;
        r0.append("<RefererList>");
        Iterator<String> r8 = r4.iterator();
    L12:
        if (r8.hasNext() == false) goto L14;
        r0.append("<Referer>" + r8.next() + "</Referer>");
        goto L12
    L14:
        r0.append("</RefererList>");
        goto L15
    L5:
        r6 = "false";
        goto L6
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }

    public void setCheckCRC64(boolean r1) {
        this.checkCRC64 = r1;
    }

    @Override // com.alibaba.sdk.android.oss.internal.HttpMessage
    public /* bridge */ /* synthetic */ void setContent(InputStream r1) {
        super.setContent(r1);
    }

    @Override // com.alibaba.sdk.android.oss.internal.HttpMessage
    public /* bridge */ /* synthetic */ void setContentLength(long r1) {
        super.setContentLength(r1);
    }

    public void setCredentialProvider(OSSCredentialProvider r1) {
        this.credentialProvider = r1;
    }

    public void setEndpoint(URI r1) {
        this.endpoint = r1;
    }

    @Override // com.alibaba.sdk.android.oss.internal.HttpMessage
    public /* bridge */ /* synthetic */ void setHeaders(Map r1) {
        super.setHeaders(r1);
    }

    public void setHttpDnsEnable(boolean r1) {
        this.httpDnsEnable = r1;
    }

    public void setIsAuthorizationRequired(boolean r1) {
        this.isAuthorizationRequired = r1;
    }

    public void setIsInCustomCnameExcludeList(boolean r1) {
        this.isInCustomCnameExcludeList = r1;
    }

    public void setMethod(HttpMethod r1) {
        this.method = r1;
    }

    public void setObjectKey(String r1) {
        this.objectKey = r1;
    }

    public void setParameters(Map<String, String> r1) {
        this.parameters = r1;
    }

    public void setService(URI r1) {
        this.service = r1;
    }

    @Override // com.alibaba.sdk.android.oss.internal.HttpMessage
    public /* bridge */ /* synthetic */ void setStringBody(String r1) {
        super.setStringBody(r1);
    }

    public void setUploadData(byte[] r1) {
        this.uploadData = r1;
    }

    public void setUploadFilePath(String r1) {
        this.uploadFilePath = r1;
    }
}
