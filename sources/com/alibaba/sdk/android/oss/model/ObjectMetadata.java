package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.common.utils.CaseInsensitiveHashMap;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import java.text.ParseException;
import java.util.Collections;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ObjectMetadata {
    private Map<String, Object> metadata;
    private Map<String, String> userMetadata;

    public ObjectMetadata() {
        this.userMetadata = new CaseInsensitiveHashMap();
        this.metadata = new CaseInsensitiveHashMap();
    }

    public void addUserMetadata(String r2, String r3) {
        this.userMetadata.put(r2, r3);
    }

    public String getCacheControl() {
        return (String) this.metadata.get("Cache-Control");
    }

    public String getContentDisposition() {
        return (String) this.metadata.get("Content-Disposition");
    }

    public String getContentEncoding() {
        return (String) this.metadata.get("Content-Encoding");
    }

    public long getContentLength() {
        Long r0 = (Long) this.metadata.get("Content-Length");
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.longValue();
    }

    public String getContentMD5() {
        return (String) this.metadata.get("Content-MD5");
    }

    public String getContentType() {
        return (String) this.metadata.get("Content-Type");
    }

    public String getETag() {
        return (String) this.metadata.get("ETag");
    }

    public Date getExpirationTime() throws ParseException {
        return DateUtil.parseRfc822Date((String) this.metadata.get("Expires"));
    }

    public Date getLastModified() {
        return (Date) this.metadata.get("Last-Modified");
    }

    public String getObjectType() {
        return (String) this.metadata.get("x-oss-object-type");
    }

    public String getRawExpiresValue() {
        return (String) this.metadata.get("Expires");
    }

    public Map<String, Object> getRawMetadata() {
        return Collections.unmodifiableMap(this.metadata);
    }

    public String getSHA1() {
        return (String) this.metadata.get("x-oss-hash-sha1");
    }

    public String getServerSideEncryption() {
        return (String) this.metadata.get("x-oss-server-side-encryption");
    }

    public Map<String, String> getUserMetadata() {
        return this.userMetadata;
    }

    public void setCacheControl(String r3) {
        this.metadata.put("Cache-Control", r3);
    }

    public void setContentDisposition(String r3) {
        this.metadata.put("Content-Disposition", r3);
    }

    public void setContentEncoding(String r3) {
        this.metadata.put("Content-Encoding", r3);
    }

    public void setContentLength(long r4) {
        if (r4 > 5368709120L) goto L7;
        this.metadata.put("Content-Length", Long.valueOf(r4));
        return;
    L7:
        throw new IllegalArgumentException("The content length could not be more than 5GB.");
    }

    public void setContentMD5(String r3) {
        this.metadata.put("Content-MD5", r3);
    }

    public void setContentType(String r3) {
        this.metadata.put("Content-Type", r3);
    }

    public void setExpirationTime(Date r3) {
        this.metadata.put("Expires", DateUtil.formatRfc822Date(r3));
    }

    public void setHeader(String r2, Object r3) {
        this.metadata.put(r2, r3);
    }

    public void setLastModified(Date r3) {
        this.metadata.put("Last-Modified", r3);
    }

    public void setSHA1(String r3) {
        this.metadata.put("x-oss-hash-sha1", r3);
    }

    public void setServerSideEncryption(String r3) {
        this.metadata.put("x-oss-server-side-encryption", r3);
    }

    public void setUserMetadata(Map<String, String> r2) {
        this.userMetadata.clear();
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.isEmpty() == true) goto L9;
        this.userMetadata.putAll(r2);
        return;
    }

    public String toString() {
        String r0 = getExpirationTime().toString();     // Catch: Exception -> L4
    L6:
        return "Last-Modified:" + getLastModified() + "\nExpires:" + r0 + "\nrawExpires:" + getRawExpiresValue() + "\nContent-MD5:" + getContentMD5() + "\nx-oss-object-type:" + getObjectType() + "\nx-oss-server-side-encryption:" + getServerSideEncryption() + "\nContent-Disposition:" + getContentDisposition() + "\nContent-Encoding:" + getContentEncoding() + "\nCache-Control:" + getCacheControl() + "\nETag:" + getETag() + "\n";
    L4:
        r0 = "";
        goto L6
    }
}
