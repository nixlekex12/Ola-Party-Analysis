package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CopyObjectRequest extends OSSRequest {
    private String destinationBucketName;
    private String destinationKey;
    private List<String> matchingETagConstraints;
    private Date modifiedSinceConstraint;
    private ObjectMetadata newObjectMetadata;
    private List<String> nonmatchingEtagConstraints;
    private String serverSideEncryption;
    private String sourceBucketName;
    private String sourceKey;
    private Date unmodifiedSinceConstraint;

    public CopyObjectRequest(String r2, String r3, String r4, String r5) {
        this.matchingETagConstraints = new ArrayList();
        this.nonmatchingEtagConstraints = new ArrayList();
        setSourceBucketName(r2);
        setSourceKey(r3);
        setDestinationBucketName(r4);
        setDestinationKey(r5);
    }

    public void clearMatchingETagConstraints() {
        this.matchingETagConstraints.clear();
    }

    public void clearNonmatchingETagConstraints() {
        this.nonmatchingEtagConstraints.clear();
    }

    public String getDestinationBucketName() {
        return this.destinationBucketName;
    }

    public String getDestinationKey() {
        return this.destinationKey;
    }

    public List<String> getMatchingETagConstraints() {
        return this.matchingETagConstraints;
    }

    public Date getModifiedSinceConstraint() {
        return this.modifiedSinceConstraint;
    }

    public ObjectMetadata getNewObjectMetadata() {
        return this.newObjectMetadata;
    }

    public List<String> getNonmatchingEtagConstraints() {
        return this.nonmatchingEtagConstraints;
    }

    public String getServerSideEncryption() {
        return this.serverSideEncryption;
    }

    public String getSourceBucketName() {
        return this.sourceBucketName;
    }

    public String getSourceKey() {
        return this.sourceKey;
    }

    public Date getUnmodifiedSinceConstraint() {
        return this.unmodifiedSinceConstraint;
    }

    public void setDestinationBucketName(String r1) {
        this.destinationBucketName = r1;
    }

    public void setDestinationKey(String r1) {
        this.destinationKey = r1;
    }

    public void setMatchingETagConstraints(List<String> r2) {
        this.matchingETagConstraints.clear();
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.isEmpty() == true) goto L9;
        this.matchingETagConstraints.addAll(r2);
        return;
    }

    public void setModifiedSinceConstraint(Date r1) {
        this.modifiedSinceConstraint = r1;
    }

    public void setNewObjectMetadata(ObjectMetadata r1) {
        this.newObjectMetadata = r1;
    }

    public void setNonmatchingETagConstraints(List<String> r2) {
        this.nonmatchingEtagConstraints.clear();
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.isEmpty() == true) goto L9;
        this.nonmatchingEtagConstraints.addAll(r2);
        return;
    }

    public void setServerSideEncryption(String r1) {
        this.serverSideEncryption = r1;
    }

    public void setSourceBucketName(String r1) {
        this.sourceBucketName = r1;
    }

    public void setSourceKey(String r1) {
        this.sourceKey = r1;
    }

    public void setUnmodifiedSinceConstraint(Date r1) {
        this.unmodifiedSinceConstraint = r1;
    }
}
