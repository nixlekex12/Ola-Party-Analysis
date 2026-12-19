package com.alibaba.sdk.android.oss.model;

import android.util.Xml;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.internal.ResponseMessage;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class ListMultipartUploadsResult extends OSSResult {
    private String bucketName;
    private List<String> commonPrefixes;
    private String delimiter;
    private boolean isTruncated;
    private String keyMarker;
    private int maxUploads;
    private List<MultipartUpload> multipartUploads;
    private String nextKeyMarker;
    private String nextUploadIdMarker;
    private String prefix;
    private String uploadIdMarker;

    public ListMultipartUploadsResult() {
        this.multipartUploads = new ArrayList();
        this.commonPrefixes = new ArrayList();
    }

    public void addCommonPrefix(String r2) {
        this.commonPrefixes.add(r2);
    }

    public void addMultipartUpload(MultipartUpload r2) {
        this.multipartUploads.add(r2);
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public List<String> getCommonPrefixes() {
        return this.commonPrefixes;
    }

    public String getDelimiter() {
        return this.delimiter;
    }

    public String getKeyMarker() {
        return this.keyMarker;
    }

    public int getMaxUploads() {
        return this.maxUploads;
    }

    public List<MultipartUpload> getMultipartUploads() {
        return this.multipartUploads;
    }

    public String getNextKeyMarker() {
        return this.nextKeyMarker;
    }

    public String getNextUploadIdMarker() {
        return this.nextUploadIdMarker;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String getUploadIdMarker() {
        return this.uploadIdMarker;
    }

    public boolean isTruncated() {
        return this.isTruncated;
    }

    public ListMultipartUploadsResult parseData(ResponseMessage r10) throws Exception {
        ArrayList r0 = new ArrayList();
        XmlPullParser r1 = Xml.newPullParser();
        r1.setInput(r10.getContent(), "utf-8");
        int r11 = r1.getEventType();
        MultipartUpload r3 = null;
        boolean r4 = false;
    L4:
        if (r11 == 1) goto L74;
        if (r11 != 2) goto L8;
        String r12 = r1.getName();
        if ("Bucket".equals(r12) == false) goto L20;
        setBucketName(r1.nextText());
    L70:
        r11 = r1.next();
        if (r11 != 4) goto L4;
        r11 = r1.next();
        goto L4
    L20:
        if ("Delimiter".equals(r12) == false) goto L23;
        setDelimiter(r1.nextText());
        goto L70
    L23:
        if ("Prefix".equals(r12) == false) goto L31;
        String r13 = r1.nextText();
        if (r4 == true) goto L27;
        setPrefix(r13);
        goto L70
    L27:
        if (OSSUtils.isEmptyString(r13) == true) goto L70;
        addCommonPrefix(r13);
        goto L70
    L31:
        if ("MaxUploads".equals(r12) == false) goto L36;
        String r14 = r1.nextText();
        if (OSSUtils.isEmptyString(r14) == true) goto L70;
        setMaxUploads(Integer.valueOf(r14).intValue());
        goto L70
    L36:
        if ("IsTruncated".equals(r12) == false) goto L41;
        String r15 = r1.nextText();
        if (OSSUtils.isEmptyString(r15) == true) goto L70;
        setTruncated(Boolean.valueOf(r15).booleanValue());
        goto L70
    L41:
        if ("KeyMarker".equals(r12) == false) goto L44;
        setKeyMarker(r1.nextText());
        goto L70
    L44:
        if ("UploadIdMarker".equals(r12) == false) goto L47;
        setUploadIdMarker(r1.nextText());
        goto L70
    L47:
        if ("NextKeyMarker".equals(r12) == false) goto L50;
        setNextKeyMarker(r1.nextText());
        goto L70
    L50:
        if ("NextUploadIdMarker".equals(r12) == false) goto L53;
        setNextUploadIdMarker(r1.nextText());
        goto L70
    L53:
        if ("Upload".equals(r12) == false) goto L56;
        r3 = new MultipartUpload();
        goto L70
    L56:
        if ("Key".equals(r12) == false) goto L59;
        r3.setKey(r1.nextText());
        goto L70
    L59:
        if ("UploadId".equals(r12) == false) goto L62;
        r3.setUploadId(r1.nextText());
        goto L70
    L62:
        if ("Initiated".equals(r12) == false) goto L65;
        r3.setInitiated(DateUtil.parseIso8601Date(r1.nextText()));
        goto L70
    L65:
        if ("StorageClass".equals(r12) == false) goto L68;
        r3.setStorageClass(r1.nextText());
        goto L70
    L68:
        if ("CommonPrefixes".equals(r12) == false) goto L70;
        r4 = true;
        goto L70
    L8:
        if (r11 != 3) goto L70;
        if ("Upload".equals(r1.getName()) == false) goto L14;
        r0.add(r3);
        goto L70
    L14:
        if ("CommonPrefixes".equals(r1.getName()) == false) goto L70;
        r4 = false;
        goto L70
    L74:
        if (r0.size() <= 0) goto L76;
        setMultipartUploads(r0);
    L76:
        return this;
    }

    public void setBucketName(String r1) {
        this.bucketName = r1;
    }

    public void setCommonPrefixes(List<String> r2) {
        this.commonPrefixes.clear();
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.isEmpty() == true) goto L9;
        this.commonPrefixes.addAll(r2);
        return;
    }

    public void setDelimiter(String r1) {
        this.delimiter = r1;
    }

    public void setKeyMarker(String r1) {
        this.keyMarker = r1;
    }

    public void setMaxUploads(int r1) {
        this.maxUploads = r1;
    }

    public void setMultipartUploads(List<MultipartUpload> r2) {
        this.multipartUploads.clear();
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.isEmpty() == true) goto L9;
        this.multipartUploads.addAll(r2);
        return;
    }

    public void setNextKeyMarker(String r1) {
        this.nextKeyMarker = r1;
    }

    public void setNextUploadIdMarker(String r1) {
        this.nextUploadIdMarker = r1;
    }

    public void setPrefix(String r1) {
        this.prefix = r1;
    }

    public void setTruncated(boolean r1) {
        this.isTruncated = r1;
    }

    public void setUploadIdMarker(String r1) {
        this.uploadIdMarker = r1;
    }
}
